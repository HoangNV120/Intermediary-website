/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controller;

import DAO.ProductDAO;
import DAO.UserDAO;
import Model.Order;
import Model.Product;
import Model.User;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import utils.UserTokenMap;

/**
 *
 * @author HP
 */
public class MySellOrderController extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try ( PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet MySellOrderController</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet MySellOrderController at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        ArrayList<Product> pdList;
        ProductDAO dao = new ProductDAO();
        HttpSession session = request.getSession();
        UserDAO userDao = new UserDAO();
        //lấy ra token của người đang đăng nhập
        String jwtLoggedInUser = (String) session.getAttribute("jwt");
        UserTokenMap mapToken = UserTokenMap.getInstance();

        String usernameBuyer = mapToken.getUsernameByToken(jwtLoggedInUser);
        //không dựa vào attribute "account" ở session mà dựa vào token của người dùng để kiểm tra đó là người dùng nào
        User userAccount = userDao.getUserByUsername(usernameBuyer);

//        User userAccount = (User) session.getAttribute("account");
        
        int recordsPerPage = 10;
        String currentPage = request.getParameter("currentPage");
        String currentPageString = null;
        try{
             currentPageString = currentPage;
        }catch(NumberFormatException e){
            System.out.println("lỗi NumberFormatException khi ép kiểu currentPage: "+e);
        }
        System.out.println("currentPage: " + currentPageString);
        pdList = dao.getAllSell(userAccount.getUserId(), currentPageString, recordsPerPage);

        StringBuilder htmlBuilder = new StringBuilder();

        for (Product p : pdList) {
            htmlBuilder.append("<tr>");
            if (!"".equals(p.getOrderId())) {
                htmlBuilder.append("<td>").append(p.getOrderId()).append("</td>");
            }
            if ("".equals(p.getOrderId())) {
                htmlBuilder.append("<td>Không</td>");
            }
            htmlBuilder.append("<td>").append(p.getName()).append("</td>");
            if (p.getStatus() == 1) {
                htmlBuilder.append("<td>Sẵn sàng giao dịch</td>");
            }
            if (p.getStatus() == 2) {
                htmlBuilder.append("<td>Đang chờ người mua xác nhận</td>");
            }
            if (p.getStatus() == 3) {
                htmlBuilder.append("<td>Hoàn tất</td>");
            }
            if(p.getStatus() == 4){
                htmlBuilder.append("<td>Bên mua khiếu nại sản phẩm không đúng mô tả</td>");
            }
            if(p.getStatus() == 5){
                htmlBuilder.append("<td>Bên bán xác nhận sản phẩm đúng mô tả</td>");
            }
            if(p.getStatus() == 6){
                htmlBuilder.append("<td>Huỷ đơn hàng - Bên bán xác nhận thông tin đơn hàng không chính xác</td>");
            }
            UserDAO userdao = new UserDAO();
            if (p.getOrderCreatedBy() == 0) {
                htmlBuilder.append("<td>Không</td>"); //người mua
            } else {
                User u = userdao.getUserbyId(p.getOrderCreatedBy());
                htmlBuilder.append("<td>").append(u.getUserName()).append("</td>"); //người mua

                System.out.println("p. (o.createdBy): " + p.getOrderCreatedBy());
                System.out.println("user by id (p.p. (o.createdBy)): " + u.getUserName());
            }

            htmlBuilder.append("<td>").append(p.getContact()).append("</td>");
            if (p.getIsPrivate() == 0) {
                htmlBuilder.append("<td>Công khai</td>");
            } else {
                htmlBuilder.append("<td>Riêng tư</td>");
            }

            htmlBuilder.append("<td>").append(p.getPrice()).append("</td>");

            if (p.isFeePayer() == false) {
                htmlBuilder.append("<td>Bên bán</td>");
            }
            if (p.isFeePayer() == true) {
                htmlBuilder.append("<td>Bên mua</td>");
            }

            htmlBuilder.append("<td>").append(p.getType()).append("</td>");

//            //Modal "Chi tiết"
            if (p.getStatus() != 1) { //Nếu không ở trạng thái sẵn sàng giao dịch thì sẽ không thể cập nhật sản phẩm của mình
                htmlBuilder.append("<td><button type=\"button\" id=\"btn-exampleModal").append(p.getId()).append("\" class=\"btn btn-outline-success\" data-bs-toggle=\"modal\" data-bs-target=\"#lexampleModan").append(p.getId()).append("\">Chi tiết</button>");

                htmlBuilder.append("<div id=\"lexampleModan").append(p.getId()).append("\" class=\"modal fade\" tabindex=\"-1\">\n"
                        + "            <div class=\"modal-dialog modal-dialog-scrollable modal-lg\">\n"
                        + "                <div class=\"modal-content\">\n"
                        + "                    <div class=\"modal-body\" id=\"lproductDetail").append(p.getId()).append("\">\n"
                        + "                        <div class=\"row\">\n"
                        + "                            <div class=\"col-md-12\">\n"
                        + "                                <div class=\"card-group\">\n"
                        + "                                    <div class=\"card\">\n"
                        + "                                        <div class=\"card-header\">\n"
                        + "                                            <h3 class=\"mb-0\">Thông tin mặt hàng trung gian</h3>\n"
                        + "                                        </div>\n"
                        + "                                        <div class=\"card-body\">\n");
                        if(p.getStatus() == 4){
                        htmlBuilder.append("<div class=\"d-flex justify-content-end\" ><button type=\"button\" onclick=\"(").append(p.getId()).append(")\" class=\"btn btn-danger mb-3\" id=\"reportAdmin").append(p.getId()).append("\">Yêu cầu Admin giải quyết</button></div>\n");
                        }        
                        htmlBuilder.append("                                            <div class=\"position-relative row form-group\">\n"
                        + "                                                <div class=\"form-label-horizontal col-md-3\">\n"
                        + "                                                    <label><b>Chủ đề trung gian</b></label>\n"
                        + "                                                </div>\n"
                        + "                                                <div class=\"col-md-9\">\n"
                        + "                                                    <input disabled value=\"").append(p.getName()).append("\" id=\"lname").append(p.getId()).append("\" rows=\"2\" class=\"form-control\"/>\n"
                        + "                                                </div>\n"
                        + "                                            </div>\n"
                        + "                                            <div class=\"position-relative row form-group\">\n"
                        + "                                                <div class=\"form-label-horizontal col-md-3\">\n"
                        + "                                                    <label><b>Giá tiền</b></label>\n"
                        + "                                                </div>\n"
                        + "                                                <div class=\"col-md-9\">\n"
                        + "                                                    <input disabled value=\"").append(p.getPrice()).append("\" id=\"lprice").append(p.getId()).append("\" type=\"text\" class=\"form-control\" value=\"\">\n"
                        + "                                                </div>\n"
                        + "                                            </div>\n"
                        + "                                            <div class=\"position-relative row form-group\">\n"
                        + "                                                <div class=\"form-label-horizontal col-md-3\">\n"
                        + "                                                    <label><b>Bên chịu phí trung gian</b></label>\n"
                        + "                                                </div>\n"
                        + "                                                <div class=\"col-md-9\">\n");
//
                if (p.isFeePayer() == false) {
                    htmlBuilder.append("<button value=\"0\" disabled id=\"lbenban").append(p.getId()).append("\" data-product-id=\"").append(p.getId()).append("\" type=\"button\" class=\"btn btn-success\">BÊN BÁN</button>\n");
                    htmlBuilder.append("<button value=\"1\" disabled id=\"lbenmua").append(p.getId()).append("\" data-product-id=\"").append(p.getId()).append("\" type=\"button\" class=\"btn btn-secondary\">BÊN MUA</button>\n");
                }
                if (p.isFeePayer() == true) {
                    htmlBuilder.append("<button value=\"0\" disabled id=\"lbenban").append(p.getId()).append("\" data-product-id=\"").append(p.getId()).append("\" type=\"button\" class=\"btn btn-secondary\">BÊN BÁN</button>\n");
                    htmlBuilder.append("<button value=\"1\" disabled id=\"lbenmua").append(p.getId()).append("\" data-product-id=\"").append(p.getId()).append("\" type=\"button\" class=\"btn btn-success\">BÊN MUA</button>\n");
                }
//
                htmlBuilder.append("</div>\n"
                        + "                                            </div>\n"
                        + "                                            <div class=\"position-relative row form-group\">\n"
                        + "                                                <div class=\"form-label-horizontal col-md-3\">\n"
                        + "                                                    <label><b>Loại sản phẩm</b></label>\n"
                        + "                                                </div>\n"
                        + "                                                <div class=\"col-md-9\">\n"
                        + "                                                    <select disabled class=\"form-select\" id=\"ltype").append(p.getId()).append("\">\n"
                        + "                                                        <option>Chọn loại sản phẩm muốn đăng</option>\n");
                if ("Tài liệu".equals(p.getType())) {
                    htmlBuilder.append("                                                        <option selected value=\"tailieu\">Tài liệu</option>\n");
                    htmlBuilder.append("                                                        <option value=\"taikhoan\">Tài khoản</option>\n");
                    htmlBuilder.append("                                                        <option value=\"phanmem\">Phần mềm</option>\n");
                    htmlBuilder.append("                                                        <option value=\"khac\">Khác</option>\n");
                } else if ("Tài khoản".equals(p.getType())) {
                    htmlBuilder.append("                                                        <option value=\"tailieu\">Tài liệu</option>\n");
                    htmlBuilder.append("                                                        <option selected value=\"taikhoan\">Tài khoản</option>\n");
                    htmlBuilder.append("                                                        <option value=\"phanmem\">Phần mềm</option>\n");
                    htmlBuilder.append("                                                        <option value=\"khac\">Khác</option>\n");
                } else if ("Phần mềm".equals(p.getType())) {
                    htmlBuilder.append("                                                        <option value=\"tailieu\">Tài liệu</option>\n");
                    htmlBuilder.append("                                                        <option value=\"taikhoan\">Tài khoản</option>\n");
                    htmlBuilder.append("                                                        <option selected value=\"phanmem\">Phần mềm</option>\n");
                    htmlBuilder.append("                                                        <option value=\"khac\">Khác</option>\n");
                } else if ("Khác".equals(p.getType())) {
                    htmlBuilder.append("                                                        <option value=\"tailieu\">Tài liệu</option>\n");
                    htmlBuilder.append("                                                        <option value=\"taikhoan\">Tài khoản</option>\n");
                    htmlBuilder.append("                                                        <option value=\"phanmem\">Phần mềm</option>\n");
                    htmlBuilder.append("                                                        <option selected value=\"khac\">Khác</option>\n");
                }
                htmlBuilder.append("                                                    </select>\n"
                        + "                                                </div>\n"
                        + "                                            </div>\n"
                        + "                                            <div class=\"position-relative row form-group\">\n"
                        + "                                                <div class=\"form-label-horizontal col-md-3\">\n"
                        + "                                                    <label><b>Mô tả</b></label>\n"
                        + "                                                </div>\n"
                        + "                                                <div class=\"col-md-9\">\n"
                        + "                                                    <textarea disabled id=\"ldescription").append(p.getId()).append("\" rows=\"2\"  class=\"form-control\"  >").append(p.getDescription()).append("</textarea>\n"
                        + "                                                </div>\n"
                        + "                                            </div>\n"
                        + "                                            <div class=\"position-relative row form-group\">\n"
                        + "                                                <div class=\"form-label-horizontal col-md-3\">\n"
                        + "                                                    <label><b>Nội dung ẩn (chỉ hiển thị khi khi đã có người mua sản phẩm)</b></label>\n"
                        + "                                                </div>\n"
                        + "                                                <div class=\"col-md-9\">\n"
                        + "                                                    <textarea disabled id=\"lhiddenField").append(p.getId()).append("\" rows=\"2\"  class=\"form-control\"  >").append(p.getHiddenField()).append("</textarea>\n"
                        + "                                                </div>\n"
                        + "                                            </div>\n"
                        + "                                            <div class=\"position-relative row form-group\">\n"
                        + "                                                <div class=\"form-label-horizontal col-md-3\">\n"
                        + "                                                    <label><b>Phương thức liên hệ</b></label>\n"
                        + "                                                </div>\n"
                        + "                                                <div class=\"col-md-9\">\n"
                        + "                                                    <input disabled value=\"").append(p.getContact()).append("\" id=\"lcontact").append(p.getId()).append("\" type=\"text\" class=\"form-control overflow-auto\" placeholder=\"Số điện thoại/Zalo/Facebook/Telegram/Discord...\" value=\"\" >\n"
                        + "                                                </div>\n"
                        + "                                            </div>\n"
                        + "                                            <div class=\"position-relative row form-group\">\n"
                        + "                                                <div class=\"form-label-horizontal col-md-3\">\n"
                        + "                                                    <label><b>Link chia sẻ</b></label>\n"
                        + "                                                </div>\n"
                        + "                                                <div class=\"col-md-9\">\n"
                        + "                                                    <input disabled value=\"").append(p.getShareLink()).append("\" id=\"lsharelink").append(p.getId()).append("\" type=\"text\" class=\"form-control overflow-auto\" >\n"
                        + "                                                </div>\n"
                        + "                                            </div>\n"
                        + "                                            <div class=\"position-relative row form-group\">\n"
                        + "                                                <div class=\"form-label-horizontal col-md-3\">\n"
                        + "                                                    <label><b>Hiện công khai</b></label>\n"
                        + "                                                </div>\n"
                        + "                                                <div class=\"col-md-9\">\n");
                if (p.getIsPrivate() == 1) {
                    htmlBuilder.append("<button disabled id=\"lbuttonPrivate").append(p.getId()).append("\" type=\"button\" value=\"1\"  class=\"btn btn-success\">Chỉ ai có link mới xem được</button>\n");
                    htmlBuilder.append("<button disabled id=\"lbuttonPublic").append(p.getId()).append("\" type=\"button\" value=\"0\"  class=\"btn btn-secondary\">Công khai</button>\n");
                } else {
                    htmlBuilder.append("<button disabled id=\"lbuttonPrivate").append(p.getId()).append("\" type=\"button\" value=\"1\"  class=\"btn btn-secondary\">Chỉ ai có link mới xem được</button>\n");
                    htmlBuilder.append("<button disabled id=\"lbuttonPublic").append(p.getId()).append("\" type=\"button\" value=\"0\"  class=\"btn btn-success\">Công khai</button>\n");
                }
                htmlBuilder.append("                                                </div>\n"
                        + "                                            </div>\n"
                        + "                                        </div>\n"
                        + "                                        <div class=\"modal-footer\">\n");
                if (p.getOrderCreatedBy() == 0) {
                    htmlBuilder.append("<button type=\"button\" class=\"btn btn-secondary\" data-bs-dismiss=\"modal\">Đóng</button>\n");
                    htmlBuilder.append("                                            <button type=\"button\" onclick=\"updateProduct(").append(p.getId()).append(")\" class=\"btn btn-success\" id=\"lupdateProduct").append(p.getId()).append("\">Cập nhật</button>\n");
                }
                if(p.getStatus() == 4){
                    htmlBuilder.append("          <button type=\"button\" class=\"btn btn-success\" id=\"informationFalse").append(p.getId()).append("\" >Thông tin sai, xác nhận hủy đơn</button>\n");
                    htmlBuilder.append("          <button type=\"button\" class=\"btn btn-warning\" id=\"informationTrue").append(p.getId()).append("\" >Thông tin đúng, yêu cầu bên mua kiểm tra lại</button>\n");
                }
                htmlBuilder.append("                                        </div>\n"
                        + "                                    </div>\n"
                        + "                                </div>\n"
                        + "                            </div>\n"
                        + "                        </div>\n"
                        + "                    </div>\n"
                        + "                </div>\n"
                        + "            </div>\n"
                        + "        </div>");
            } else {
                htmlBuilder.append("<td><button type=\"button\" id=\"btn-exampleModal").append(p.getId()).append("\" class=\"btn btn-outline-success\" data-bs-toggle=\"modal\" data-bs-target=\"#lexampleModan").append(p.getId()).append("\">Chi tiết</button>");

                htmlBuilder.append("<div id=\"lexampleModan").append(p.getId()).append("\" class=\"modal fade\" tabindex=\"-1\">\n"
                        + "            <div class=\"modal-dialog modal-dialog-scrollable modal-lg\">\n"
                        + "                <div class=\"modal-content\">\n"
                        + "                    <div class=\"modal-body\" id=\"lproductDetail").append(p.getId()).append("\">\n"
                        + "                        <div class=\"row\">\n"
                        + "                            <div class=\"col-md-12\">\n"
                        + "                                <div class=\"card-group\">\n"
                        + "                                    <div class=\"card\">\n"
                        + "                                        <div class=\"card-header\">\n"
                        + "                                            <h3 class=\"mb-0\">Thông tin mặt hàng trung gian</h3>\n"
                        + "                                        </div>\n"
                        + "                                        <div class=\"card-body\">\n"
                        + "                                            <div class=\"position-relative row form-group\">\n"
                        + "                                                <div class=\"form-label-horizontal col-md-3\">\n"
                        + "                                                    <label><b>Chủ đề trung gian</b></label>\n"
                        + "                                                </div>\n"
                        + "                                                <div class=\"col-md-9\">\n"
                        + "                                                    <input value=\"").append(p.getName()).append("\" id=\"lname").append(p.getId()).append("\" rows=\"2\" class=\"form-control\"/>\n"
                        + "                                                </div>\n"
                        + "                                            </div>\n"
                        + "                                            <div class=\"position-relative row form-group\">\n"
                        + "                                                <div class=\"form-label-horizontal col-md-3\">\n"
                        + "                                                    <label><b>Giá tiền</b></label>\n"
                        + "                                                </div>\n"
                        + "                                                <div class=\"col-md-9\">\n"
                        + "                                                    <input value=\"").append(p.getPrice()).append("\" id=\"lprice").append(p.getId()).append("\" type=\"text\" class=\"form-control\" value=\"\">\n"
                        + "                                                </div>\n"
                        + "                                            </div>\n"
                        + "                                            <div class=\"position-relative row form-group\">\n"
                        + "                                                <div class=\"form-label-horizontal col-md-3\">\n"
                        + "                                                    <label><b>Bên chịu phí trung gian</b></label>\n"
                        + "                                                </div>\n"
                        + "                                                <div class=\"col-md-9\">\n");
//
//                if (p.isFeePayer() == false) {
//                    htmlBuilder.append("<button id=\"lbenban").append(p.getId()).append("\" data-product-id=\"").append(p.getId()).append("\" type=\"button\" class=\"btn btn-success\">BÊN BÁN</button>\n");
//                    htmlBuilder.append("<button id=\"lbenmua").append(p.getId()).append("\" data-product-id=\"").append(p.getId()).append("\" type=\"button\" class=\"btn btn-secondary\">BÊN MUA</button>\n");
//                }
//                if (p.isFeePayer() == true) {
//                    htmlBuilder.append("<button id=\"lbenban").append(p.getId()).append("\" data-product-id=\"").append(p.getId()).append("\" type=\"button\" class=\"btn btn-secondary\">BÊN BÁN</button>\n");
//                    htmlBuilder.append("<button id=\"lbenmua").append(p.getId()).append("\" data-product-id=\"").append(p.getId()).append("\" type=\"button\" class=\"btn btn-success\">BÊN MUA</button>\n");
//                }
                
                if (p.isFeePayer() == false) {
                    htmlBuilder.append("<button value=\"0\" id=\"lbenban").append(p.getId()).append("\" data-product-id=\"").append(p.getId()).append("\" type=\"button\" class=\"btn btn-success\">BÊN BÁN</button>\n");
                    htmlBuilder.append("<button value=\"1\" id=\"lbenmua").append(p.getId()).append("\" data-product-id=\"").append(p.getId()).append("\" type=\"button\" class=\"btn btn-secondary\">BÊN MUA</button>\n");
                }
                if (p.isFeePayer() == true) {
                    htmlBuilder.append("<button value=\"0\" id=\"lbenban").append(p.getId()).append("\" data-product-id=\"").append(p.getId()).append("\" type=\"button\" class=\"btn btn-secondary\">BÊN BÁN</button>\n");
                    htmlBuilder.append("<button value=\"1\" id=\"lbenmua").append(p.getId()).append("\" data-product-id=\"").append(p.getId()).append("\" type=\"button\" class=\"btn btn-success\">BÊN MUA</button>\n");
                }
//
                htmlBuilder.append("</div>\n"
                        + "                                            </div>\n"
                        + "                                            <div class=\"position-relative row form-group\">\n"
                        + "                                                <div class=\"form-label-horizontal col-md-3\">\n"
                        + "                                                    <label><b>Loại sản phẩm</b></label>\n"
                        + "                                                </div>\n"
                        + "                                                <div class=\"col-md-9\">\n"
                        + "                                                    <select class=\"form-select\" id=\"ltype").append(p.getId()).append("\">\n"
                        + "                                                        <option>Chọn loại sản phẩm muốn đăng</option>\n");
                if ("Tài liệu".equals(p.getType())) {
                    htmlBuilder.append("                                                        <option selected value=\"tailieu\">Tài liệu</option>\n");
                    htmlBuilder.append("                                                        <option value=\"taikhoan\">Tài khoản</option>\n");
                    htmlBuilder.append("                                                        <option value=\"phanmem\">Phần mềm</option>\n");
                    htmlBuilder.append("                                                        <option value=\"khac\">Khác</option>\n");
                } else if ("Tài khoản".equals(p.getType())) {
                    htmlBuilder.append("                                                        <option value=\"tailieu\">Tài liệu</option>\n");
                    htmlBuilder.append("                                                        <option selected value=\"taikhoan\">Tài khoản</option>\n");
                    htmlBuilder.append("                                                        <option value=\"phanmem\">Phần mềm</option>\n");
                    htmlBuilder.append("                                                        <option value=\"khac\">Khác</option>\n");
                } else if ("Phần mềm".equals(p.getType())) {
                    htmlBuilder.append("                                                        <option value=\"tailieu\">Tài liệu</option>\n");
                    htmlBuilder.append("                                                        <option value=\"taikhoan\">Tài khoản</option>\n");
                    htmlBuilder.append("                                                        <option selected value=\"phanmem\">Phần mềm</option>\n");
                    htmlBuilder.append("                                                        <option value=\"khac\">Khác</option>\n");
                } else if ("Khác".equals(p.getType())) {
                    htmlBuilder.append("                                                        <option value=\"tailieu\">Tài liệu</option>\n");
                    htmlBuilder.append("                                                        <option value=\"taikhoan\">Tài khoản</option>\n");
                    htmlBuilder.append("                                                        <option value=\"phanmem\">Phần mềm</option>\n");
                    htmlBuilder.append("                                                        <option selected value=\"khac\">Khác</option>\n");
                }
                htmlBuilder.append("                                                    </select>\n"
                        + "                                                </div>\n"
                        + "                                            </div>\n"
                        + "                                            <div class=\"position-relative row form-group\">\n"
                        + "                                                <div class=\"form-label-horizontal col-md-3\">\n"
                        + "                                                    <label><b>Mô tả</b></label>\n"
                        + "                                                </div>\n"
                        + "                                                <div class=\"col-md-9\">\n"
                        + "                                                    <textarea id=\"ldescription").append(p.getId()).append("\" rows=\"2\"  class=\"form-control\"  >").append(p.getDescription()).append("</textarea>\n"
                        + "                                                </div>\n"
                        + "                                            </div>\n"
                        + "                                            <div class=\"position-relative row form-group\">\n"
                        + "                                                <div class=\"form-label-horizontal col-md-3\">\n"
                        + "                                                    <label><b>Nội dung ẩn (chỉ hiển thị khi khi đã có người mua sản phẩm)</b></label>\n"
                        + "                                                </div>\n"
                        + "                                                <div class=\"col-md-9\">\n"
                        + "                                                    <textarea id=\"lhiddenField").append(p.getId()).append("\" rows=\"2\"  class=\"form-control\"  >").append(p.getHiddenField()).append("</textarea>\n"
                        + "                                                </div>\n"
                        + "                                            </div>\n"
                        + "                                            <div class=\"position-relative row form-group\">\n"
                        + "                                                <div class=\"form-label-horizontal col-md-3\">\n"
                        + "                                                    <label><b>Phương thức liên hệ</b></label>\n"
                        + "                                                </div>\n"
                        + "                                                <div class=\"col-md-9\">\n"
                        + "                                                    <input value=\"").append(p.getContact()).append("\" id=\"lcontact").append(p.getId()).append("\" type=\"text\" class=\"form-control overflow-auto\" placeholder=\"Số điện thoại/Zalo/Facebook/Telegram/Discord...\" value=\"\" >\n"
                        + "                                                </div>\n"
                        + "                                            </div>\n"
                        + "                                                <div class=\"position-relative row form-group\">\n"
                        + "                                                <div class=\"form-label-horizontal col-md-3\">\n"
                        + "                                                    <label><b>Link chia sẻ</b></label>\n"
                        + "                                                </div>\n"
                        + "                                                <div class=\"col-md-9\">\n"
                        + "                                                    <input disabled value=\"").append(p.getShareLink()).append("\" id=\"lsharelink").append(p.getId()).append("\" type=\"text\" class=\"form-control overflow-auto\" >\n"
                        + "                                                </div>\n"
                        + "                                            </div>\n"
                        + "                                            <div class=\"position-relative row form-group\">\n"
                        + "                                                <div class=\"form-label-horizontal col-md-3\">\n"
                        + "                                                    <label><b>Hiện công khai</b></label>\n"
                        + "                                                </div>\n"
                        + "                                                <div class=\"col-md-9\">\n");
                if (p.getIsPrivate() == 1) {
                    htmlBuilder.append("                                                    <button id=\"lbuttonPrivate").append(p.getId()).append("\" type=\"button\" value=\"1\"  class=\"btn btn-success\">Chỉ ai có link mới xem được</button>\n");
                    htmlBuilder.append("                     <button id=\"lbuttonPublic").append(p.getId()).append("\" type=\"button\" value=\"0\"  class=\"btn btn-secondary\">Công khai</button>\n");
                } else {
                    htmlBuilder.append("                                                    <button id=\"lbuttonPrivate").append(p.getId()).append("\" type=\"button\" value=\"1\"  class=\"btn btn-secondary\">Chỉ ai có link mới xem được</button>\n");
                    htmlBuilder.append("                     <button id=\"lbuttonPublic").append(p.getId()).append("\" type=\"button\" value=\"0\"  class=\"btn btn-success\">Công khai</button>\n");
                }
                htmlBuilder.append("                                                </div>\n"
                        + "                                            </div>\n"
                        + "                                        </div>\n"
                        + "                                        <div class=\"modal-footer\">\n"
                        + "                                            <button type=\"button\" class=\"btn btn-secondary\" data-bs-dismiss=\"modal\">Đóng</button>\n");
                if (p.getOrderCreatedBy() == 0) {
                    htmlBuilder.append("                                            <button type=\"button\" onclick=\"updateProduct(").append(p.getId()).append(")\" class=\"btn btn-warning\" id=\"lupdateProduct").append(p.getId()).append("\" onclick=\"\">Cập nhật</button>\n");
                }
                htmlBuilder.append("                                        </div>\n"
                        + "                                    </div>\n"
                        + "                                </div>\n"
                        + "                            </div>\n"
                        + "                        </div>\n"
                        + "                    </div>\n"
                        + "                </div>\n"
                        + "            </div>\n"
                        + "        </div>");
            }

            htmlBuilder.append("</td>");

            htmlBuilder.append("</tr>");
        }
        out.println(htmlBuilder.toString());
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
