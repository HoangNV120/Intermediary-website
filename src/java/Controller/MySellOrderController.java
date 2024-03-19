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
import utils.GenerateUUID;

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
        User user = (User) session.getAttribute("account");
        int recordsPerPage = 10;
        String currentPage = request.getParameter("currentPage");
        System.out.println("currentPage: " + currentPage);
        pdList = dao.getAllSell(user.getUserId(), currentPage, recordsPerPage);
//        request.setAttribute("order", pdList);
//        request.getRequestDispatcher("MySellOrder.jsp").forward(request, response);

//        User userAccount = (User) session.getAttribute("account");
//
//        orderList = dao.getSellOrder(userAccount, currentPage, recordsPerPage);
        StringBuilder htmlBuilder = new StringBuilder();

        for (Product p : pdList) {
            htmlBuilder.append("<tr>");
            htmlBuilder.append("<td>").append(p.getId()).append("</td>");
            htmlBuilder.append("<td>").append(p.getName()).append("</td>");
//            System.out.println("p.Status: " + p.getStatus());
            if (p.getStatus() == 1) {
                htmlBuilder.append("<td>Sẵn sàng giao dịch</td>");
            }
            if (p.getStatus() == 2) {
                htmlBuilder.append("<td>Đang chờ người mua xác nhận</td>");
            }
            if (p.getStatus() == 3) {
                htmlBuilder.append("<td>Hoàn tất</td>");
            }
            UserDAO userdao = new UserDAO();
            if (p.getCreatedBy() == 0) {
                htmlBuilder.append("<td></td>"); //người mua
            } else {
                User u = userdao.getUserbyId(p.getCreatedBy());
                htmlBuilder.append("<td>").append(u.getUserName()).append("</td>"); //người mua

                System.out.println("p. (o.createdBy): " + p.getCreatedBy());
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

            GenerateUUID uuid = new GenerateUUID();
            String uuId = uuid.generateUUID();
            htmlBuilder.append("<td><button type=\"button\" id=\"btn-exampleModal1").append(uuId).append("\" class=\"btn btn-outline-success\" data-bs-toggle=\"modal\" data-bs-target=\"#lexampleModan").append(uuId).append("\">Chi tiết</button>");

            htmlBuilder.append("<div id=\"lexampleModan").append(uuId).append("\" class=\"modal fade\" tabindex=\"-1\">\n"
                    + "            <div class=\"modal-dialog modal-dialog-scrollable modal-lg\">\n"
                    + "                <div class=\"modal-content\">\n"
                    + "                    <div class=\"modal-body\" id=\"lproductDetail").append(uuId).append("\">\n"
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
                    + "                                                    <input value=\"").append(p.getName()).append("\" id=\"lname").append(uuId).append("\" rows=\"2\" class=\"form-control\"/>\n"
                    + "                                                </div>\n"
                    + "                                            </div>\n"
                    + "                                            <div class=\"position-relative row form-group\">\n"
                    + "                                                <div class=\"form-label-horizontal col-md-3\">\n"
                    + "                                                    <label><b>Giá tiền</b></label>\n"
                    + "                                                </div>\n"
                    + "                                                <div class=\"col-md-9\">\n"
                    + "                                                    <input value=\"").append(p.getPrice()).append("\" id=\"lprice").append(uuId).append("\" type=\"text\" class=\"form-control\" value=\"\">\n"
                    + "                                                </div>\n"
                    + "                                            </div>\n"
                    + "                                            <div class=\"position-relative row form-group\">\n"
                    + "                                                <div class=\"form-label-horizontal col-md-3\">\n"
                    + "                                                    <label><b>Bên chịu phí trung gian</b></label>\n"
                    + "                                                </div>\n"
                    + "                                                <div class=\"col-md-9\">\n");
//
            if (p.isFeePayer() == false) {
                htmlBuilder.append("<button id=\"lbenban").append(uuId).append("\" type=\"button\" class=\"btn btn-success\">BÊN BÁN</button>\n");
                htmlBuilder.append("<button id=\"lbenmua").append(uuId).append("\" type=\"button\"   class=\"btn btn-secondary\">BÊN MUA</button>\n");
            }
            if (p.isFeePayer() == true) {
                htmlBuilder.append("<button id=\"lbenban").append(uuId).append("\" type=\"button\" class=\"btn btn-secondary\">BÊN BÁN</button>\n");
                htmlBuilder.append("<button id=\"lbenmua").append(uuId).append("\" type=\"button\" class=\"btn btn-success\">BÊN MUA</button>\n");
            }
//
            htmlBuilder.append("</div>\n"
                    + "                                            </div>\n"
                    + "                                            <div class=\"position-relative row form-group\">\n"
                    + "                                                <div class=\"form-label-horizontal col-md-3\">\n"
                    + "                                                    <label><b>Loại sản phẩm</b></label>\n"
                    + "                                                </div>\n"
                    + "                                                <div class=\"col-md-9\">\n"
                    + "                                                    <select class=\"form-select\" id=\"ltype").append(uuId).append("\">\n"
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
                    + "                                                    <textarea id=\"ldescription").append(uuId).append("\" rows=\"2\"  class=\"form-control\"  >").append(p.getDescription()).append("</textarea>\n"
                    + "                                                </div>\n"
                    + "                                            </div>\n"
                    + "                                            <div class=\"position-relative row form-group\">\n"
                    + "                                                <div class=\"form-label-horizontal col-md-3\">\n"
                    + "                                                    <label><b>Nội dung ẩn (chỉ hiển thị khi khi đã có người mua sản phẩm)</b></label>\n"
                    + "                                                </div>\n"
                    + "                                                <div class=\"col-md-9\">\n"
                    + "                                                    <textarea id=\"lhiddenField").append(uuId).append("\" rows=\"2\"  class=\"form-control\"  >").append(p.getHiddenField()).append("</textarea>\n"
                    + "                                                </div>\n"
                    + "                                            </div>\n"
                    + "                                            <div class=\"position-relative row form-group\">\n"
                    + "                                                <div class=\"form-label-horizontal col-md-3\">\n"
                    + "                                                    <label><b>Phương thức liên hệ</b></label>\n"
                    + "                                                </div>\n"
                    + "                                                <div class=\"col-md-9\">\n"
                    + "                                                    <input value=\"").append(p.getContact()).append("\" id=\"lcontact").append(uuId).append("\" type=\"text\" class=\"form-control overflow-auto\" placeholder=\"Số điện thoại/Zalo/Facebook/Telegram/Discord...\" value=\"\" >\n"
                    + "                                                </div>\n"
                    + "                                            </div>\n"
                    + "                                            <div class=\"position-relative row form-group\">\n"
                    + "                                                <div class=\"form-label-horizontal col-md-3\">\n"
                    + "                                                    <label><b>Hiện công khai</b></label>\n"
                    + "                                                </div>\n"
                    + "                                                <div class=\"col-md-9\">\n");
            if (p.getIsPrivate() == 1) {
                htmlBuilder.append("                                                    <button id=\"lbuttonPrivate").append(uuId).append("\" type=\"button\" value=\"1\"  class=\"btn btn-success\">Chỉ ai có link mới xem được</button>\n");
                htmlBuilder.append("                     <button id=\"lbuttonPublic").append(uuId).append("\" type=\"button\" value=\"0\"  class=\"btn btn-secondary\">Công khai</button>\n");
            } else {
                htmlBuilder.append("                                                    <button id=\"lbuttonPrivate").append(uuId).append("\" type=\"button\" value=\"1\"  class=\"btn btn-secondary\">Chỉ ai có link mới xem được</button>\n");
                htmlBuilder.append("                     <button id=\"lbuttonPublic").append(uuId).append("\" type=\"button\" value=\"0\"  class=\"btn btn-success\">Công khai</button>\n");
            }
            htmlBuilder.append("                                                </div>\n"
                    + "                                            </div>\n"
                    + "                                        </div>\n"
                    + "                                        <div class=\"modal-footer\">\n"
                    + "                                            <button type=\"button\" class=\"btn btn-secondary\" data-bs-dismiss=\"modal\">Đóng</button>\n"
                    + "                                            <button type=\"button\" class=\"btn btn-success\" id=\"lupdateProduct").append(uuId).append("\" onclick=\"\">Cập nhật</button>\n"
                    + "                                        </div>\n"
                    + "                                    </div>\n"
                    + "                                </div>\n"
                    + "                            </div>\n"
                    + "                        </div>\n"
                    + "                    </div>\n"
                    + "                </div>\n"
                    + "            </div>\n"
                    + "        </div>");

//            htmlBuilder.append("<div class=\"modal fade\" id=\"exampleModal").append(p.getId()).append("\" tabindex=\"-1\" aria-labelledby=\"exampleModalLabel").append(p.getId()).append("\" aria-hidden=\"true\">\n")
//                    .append("    <div class=\"modal-dialog modal-lg\">\n")
//                    .append("        <div class=\"modal-content\">\n")
//                    .append("            <div class=\"modal-header\">\n")
//                    .append("                <h1 class=\"modal-title fs-5\" id=\"exampleModalLabel").append(p.getId()).append("\">Thông tin mặt hàng trung gian</h1>\n")
//                    .append("                <button type=\"button\" class=\"btn-close\" data-bs-dismiss=\"modal\" aria-label=\"Đóng\"></button>\n")
//                    .append("                <button type=\"button\" class=\"btn-close\" data-bs-dismiss=\"modal\" aria-label=\"Cập nhật\"></button>\n")
//                    .append("            </div>\n")
//                    .append("            <div class=\"modal-body\">\n")
//                    .append("<table class=\"table table-responsive table-bordered table-hover\">")
//                    .append("<tbody>")
//                    .append("<tr><td>Mã trung gian</td><td id=\"o").append(p.getId()).append("\">").append(p.getId()).append("</td></tr>")
//                    .append("<tr><td>Chủ đề trung gian</td><td>").append(p.getProductname()).append("</td></tr>")
//                    .append("<tr><td>Trạng thái</td><td>").append(p.getHiddenField()).append("</td></tr>")
//                    .append("<tr><td>Người mua</td><td>").append(p.getType()).append("</td></tr>");
//
//// Trạng thái
//            htmlBuilder.append("<tr><td>Trạng thái</td><td>");
//            if (order.getStatus() == 1) {
//                htmlBuilder.append("Sẵn sàng giao dịch");
//            } else if (order.getStatus() == 2) {
//                htmlBuilder.append("Đang chờ người mua xác nhận");
//            } else if (order.getStatus() == 3) {
//                htmlBuilder.append("Hoàn tất");
//            } else if (orderStatusNumber == 3) {
//                htmlBuilder.append("Hoàn tất");
//            }
//            htmlBuilder.append("</td></tr>");
//
//            htmlBuilder.append("<tr><td>Người bán</td><td>").append(u.getUserName()).append("</td></tr>")
//                    .append("<tr><td>Phương thức liên hệ</td><td>").append(order.getProductcontact()).append("</td></tr>");
//
//// Phạm vi
//            htmlBuilder.append("<tr><td>Phạm vi</td><td>");
//            if (order.getIsPrivate() == 0) {
//                htmlBuilder.append("Công khai");
//            } else {
//                htmlBuilder.append("Riêng tư");
//            }
//            htmlBuilder.append("</td></tr>");
//
//            htmlBuilder.append("<tr><td>Giá tiền</td><td>").append(order.getProductprice()).append("</td></tr>");
//
//// Bên chịu phí trung gian
//            htmlBuilder.append("<tr><td>Phí trung gian</td><td>").append(order.getTransactionfee()).append("</td></tr>")
//                    .append("<tr><td>Bên chịu phí trung gian</td><td>");
//            if (!order.isFeePayer()) {
//                htmlBuilder.append("Bên bán");
//            } else {
//                htmlBuilder.append("Bên mua");
//            }
//            htmlBuilder.append("</td></tr>")
//                    .append("<tr><td>Tổng tiền bên mua đã thanh toán</td><td>").append(order.getTotalPrice()).append("</td></tr>")
//                    .append("<tr><td>Tổng tiền bên bán thực nhận</td><td id=\"truemoneysellergot").append(order.getId()).append("\">").append(order.getSellerReceivedTrueMoney()).append("</td></tr>")
//                    .append("<tr><td>Thời gian tạo</td><td>").append(new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(order.getCreatedAt())).append("</td></tr>")
//                    .append("<tr><td>Cập nhật cuối</td><td>").append(new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(order.getUpdatedAt())).append("</td></tr>");
//            htmlBuilder.append("</tbody>")
//                    .append("</table>")
//                    .append("<!-- First Nested Modal - Xác nhận thông tin đơn hàng -->");
//            if (order.getStatus() == 2) {//đơn hàng đang chờ xác nhận từ người mua
//                htmlBuilder.append("<div class=\"row justify-content-center mb-3 mt-3\">");
//                htmlBuilder.append("<div id=\"button-report\" class=\"col col-3 d-flex justify-content-center\">");
//                htmlBuilder.append("<button type=\"button\" class=\"btn d-block mx-auto\" style=\"background-color: #ff3333; color: white\">Khiếu nại</button>");
//                htmlBuilder.append("</div>");
//                htmlBuilder.append("<div id=\"button-confirm-info\" class=\"col col-3 d-flex justify-content-center\">");
//                htmlBuilder.append("<button type=\"button\" class=\"btn btn-success\" data-bs-toggle=\"modal\" data-bs-target=\"#confirmModal").append(order.getId()).append("\">Xác nhận</button>");
//                htmlBuilder.append("</div>");
//                htmlBuilder.append("</div>");
//            }
//            htmlBuilder.append("</div>\n")
//                    .append("</div>\n")
//                    .append("</div>\n")
//                    .append("</div>\n");
//
//// Second Nested Modal - Hoàn tất giao dịch
//            htmlBuilder.append("<div class=\"modal fade\" id=\"confirmModal").append(order.getId()).append("\" tabindex=\"-1\" aria-labelledby=\"confirmModalLabel").append(order.getId()).append("\" aria-hidden=\"true\">")
//                    .append("    <div class=\"modal-dialog\">")
//                    .append("        <div class=\"modal-content\">")
//                    .append("            <div class=\"modal-header\">")
//                    .append("                <h1 class=\"modal-title fs-5\" id=\"confirmModalLabel").append(order.getId()).append("\">Xác nhận thông tin đơn hàng</h1>")
//                    .append("                <button type=\"button\" class=\"btn-close\" data-bs-dismiss=\"modal\" aria-label=\"Close\"></button>")
//                    .append("            </div>")
//                    .append("            <div class=\"modal-body\">")
//                    .append("                <div>Bạn xác nhận rằng thông tin bên bán cung cấp là đúng mô tả?</div>")
//                    .append("            </div>")
//                    .append("            <div class=\"modal-footer\">")
//                    .append("                <button type=\"button\" class=\"btn btn-secondary\" data-bs-dismiss=\"modal\">Huỷ</button>")
//                    //                    .append("                <button type=\"button\" class=\"btn btn-success\" id=\"confirmButton").append(order.getId()).append("\">Xác nhận</button>")
//                    .append("<button id=\"confirm-information-ok").append(order.getId()).append("\" type=\"button\" class=\"btn btn-success\" data-bs-toggle=\"modal\" data-bs-target=\"#successModal").append(order.getId()).append("\">Xác nhận</button>\n")
//                    .append("            </div>")
//                    .append("        </div>")
//                    .append("    </div>")
//                    .append("</div>");
//
//            htmlBuilder.append("</div>\n")
//                    .append("</div>\n")
//                    .append("</div>\n")
//                    .append("</div>\n")
            htmlBuilder.append("</td>");

            htmlBuilder.append("</tr>");
        }
        out.println(htmlBuilder.toString());

        //tìm kiếm theo productType từ việc click vào type cụ thể ở trang home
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
