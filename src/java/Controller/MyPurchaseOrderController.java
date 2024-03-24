/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controller;

import DAO.OrderDAO;
import DAO.UserDAO;
import Model.Order;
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
 * @author User
 */
public class MyPurchaseOrderController extends HttpServlet {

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
            out.println("<title>Servlet MyPurchaseOrderController</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet MyPurchaseOrderController at " + request.getContextPath() + "</h1>");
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
//        processRequest(request, response);
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        OrderDAO dao = new OrderDAO();
        HttpSession session = request.getSession();
        
        UserDAO userDao = new UserDAO();
        //lấy ra token của người đang đăng nhập
        String jwtLoggedInUser = (String) session.getAttribute("jwt");
        UserTokenMap mapToken = UserTokenMap.getInstance();

        String usernameBuyer = mapToken.getUsernameByToken(jwtLoggedInUser);
        //không dựa vào attribute "account" ở session mà dựa vào token của người dùng để kiểm tra đó là người dùng nào
        User userAccount = userDao.getUserByUsername(usernameBuyer);

        int recordsPerPage = 8;
//        String currentPage = request.getParameter("currentPage");
        ArrayList<Order> orderList = dao.getBuyOrder(userAccount, "1", recordsPerPage);
        
        UserDAO userdao = new UserDAO();
           
            
            ArrayList<Order> newOrderList = new ArrayList<>();
            
            for (Order order : orderList) {
                 User u = userdao.getUserbyId(order.getProductCreatedBy());
            newOrderList.add(new Order(order.getId(), order.getProductname(), order.getHiddenField(), order.getSellerReceivedTrueMoney(), order.getStatus(), u.getUserName(), order.getProductcontact(), order.getIsPrivate(), order.getProductprice(), order.isFeePayer(), order.getTransactionfee(), order.getTotalPrice(), order.getType(), order.getCreatedAt(), order.getUpdatedAt()));
        }

        StringBuilder htmlBuilder = new StringBuilder();

//        for (Order order : orderList) {
//            htmlBuilder.append("<tr>");
//            htmlBuilder.append("<td id=\"orderId").append(order.getId()).append("\">").append(order.getId()).append("</td>");
//            htmlBuilder.append("<td>").append(order.getProductname()).append("</td>");
//            htmlBuilder.append("<td>").append(order.getHiddenField()).append("</td>");
////            htmlBuilder.append("<td>").append(order.getType()).append("</td>");
//            switch (order.getStatus()) {
//                case 1:
//                    htmlBuilder.append("<td>Sẵn sàng giao dịch</td>");
//                    break;
//                case 2:
//                    htmlBuilder.append("<td>Đang chờ người mua xác nhận</td>");
//                    break;
//                case 3:
//                    htmlBuilder.append("<td>Hoàn tất</td>");
//                    break;
//                case 4:
//                    htmlBuilder.append("<td>Bên mua khiếu nại sản phẩm không đúng mô tả</td>");
//                    break;
//                case 5:
//                    htmlBuilder.append("<td>Bên bán xác nhận sản phẩm đúng mô tả</td>");
//                    break;
//                case 6:
//                    htmlBuilder.append("<td>Huỷ đơn hàng - Bên bán xác nhận thông tin đơn hàng không chính xác</td>");
//                    break;
//                default:
//                    break;
//            }
//            
//            htmlBuilder.append("<td>").append(u.getUserName()).append("</td>");
////            htmlBuilder.append("<td>").append(order.getProductcontact()).append("</td>");
////            if(order.getIsPrivate() == 0){
////                htmlBuilder.append("<td>Công khai</td>");
////            }else{
////                htmlBuilder.append("<td>Riêng tư</td>");
////            }
//            htmlBuilder.append("<td>").append(order.getProductprice()).append("</td>");
//
//            if (order.isFeePayer() == false) {
//                htmlBuilder.append("<td>Bên bán</td>");
//            } else {
//                htmlBuilder.append("<td>Bên mua</td>");
//            }
//
////            htmlBuilder.append("<td>").append(order.getTransactionfee()).append("</td>");
//            htmlBuilder.append("<td>").append(order.getTotalPrice()).append("</td>");
//            htmlBuilder.append("<td>").append(order.getSellerReceivedTrueMoney()).append("</td>");
//
////            htmlBuilder.append("<td>").append(new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(order.getCreatedAt())).append("</td>");
////            htmlBuilder.append("<td>").append(new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(order.getUpdatedAt())).append("</td>");
////Modal "Chi tiết"
//            htmlBuilder.append("<td><button type=\"button\" id=\"button-exampleModal").append(order.getId()).append("\" class=\"btn btn-outline-success\" data-bs-toggle=\"modal\" data-bs-target=\"#exampleModal").append(order.getId()).append("\">Chi tiết</button>");
//            htmlBuilder.append("<div class=\"modal fade\" id=\"exampleModal").append(order.getId()).append("\" tabindex=\"-1\" aria-labelledby=\"exampleModalLabel").append(order.getId()).append("\" aria-hidden=\"true\">\n")
//                    .append("    <div class=\"modal-dialog modal-lg\">\n")
//                    .append("        <div class=\"modal-content\">\n")
//                    .append("            <div class=\"modal-header\">\n")
//                    .append("                <h1 class=\"modal-title fs-5\" id=\"exampleModalLabel").append(order.getId()).append("\">Thông tin đơn trung gian</h1>\n")
//                    .append("                <button type=\"button\" class=\"btn-close\" data-bs-dismiss=\"modal\" aria-label=\"Đóng\"></button>\n")
//                    .append("            </div>\n")
//                    .append("            <div class=\"modal-body\">\n");
//                    if(order.getStatus() == 5){
//                        htmlBuilder.append("<div class=\"d-flex justify-content-end\" ><button type=\"button\" class=\"btn btn-danger mb-3\" id=\"reportAdmin").append(order.getId()).append("\">Yêu cầu Admin giải quyết</button></div>\n");
//                    }
//                    htmlBuilder.append("<table class=\"table table-responsive table-bordered table-hover\">")
//                    .append("<tbody>")
//                    .append("<tr><td>Mã trung gian</td><td id=\"o").append(order.getId()).append("\">").append(order.getId()).append("</td></tr>")
//                    .append("<tr><td>Chủ đề trung gian</td><td>").append(order.getProductname()).append("</td></tr>")
//                    .append("<tr><td>Nội dung ẩn</td><td>").append(order.getHiddenField()).append("</td></tr>")
//                    .append("<tr><td>Loại sản phẩm</td><td>").append(order.getType()).append("</td></tr>");
//
//// Trạng thái
//            htmlBuilder.append("<tr><td>Trạng thái</td><td>");
//            switch (order.getStatus()) {
//                case 1:
//                    htmlBuilder.append("Sẵn sàng giao dịch");
//                    break;
//                case 2:
//                    htmlBuilder.append("Đang chờ người mua xác nhận");
//                    break;
//                case 3:
//                    htmlBuilder.append("Hoàn tất");
//                    break;
//                case 4:
//                    htmlBuilder.append("Bên mua khiếu nại sản phẩm không đúng mô tả");
//                    break;
//                case 5:
//                    htmlBuilder.append("Bên bán xác nhận sản phẩm đúng mô tả");
//                    break;
//                case 6:
//                    htmlBuilder.append("Huỷ đơn hàng - Bên bán xác nhận thông tin đơn hàng không chính xác");
//                    break;
//                default:
//                    break;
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
//            .append("<tr><td>Bên chịu phí trung gian</td><td>");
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
//                htmlBuilder.append("<button id=\"report-order").append(order.getId()).append("\" type=\"button\" class=\"btn d-block mx-auto\" style=\"background-color: #ff3333; color: white\">Khiếu nại</button>");
//                htmlBuilder.append("</div>");
//                htmlBuilder.append("<div id=\"button-confirm-info\" class=\"col col-3 d-flex justify-content-center\">");
//                htmlBuilder.append("<button type=\"button\" class=\"btn btn-success\" data-bs-toggle=\"modal\" data-bs-target=\"#confirmModal").append(order.getId()).append("\">Xác nhận</button>");
//                htmlBuilder.append("</div>");
//                htmlBuilder.append("</div>");
//            }else if(order.getStatus() == 5){
//                htmlBuilder.append("<div class=\"row justify-content-center mb-3 mt-3\">");
//                htmlBuilder.append("<div id=\"button-confirm-info\" class=\"col col-3 d-flex justify-content-center\">");
//                htmlBuilder.append("<button type=\"button\" class=\"btn btn-success\" data-bs-toggle=\"modal\" data-bs-target=\"#confirmModalAfterCheckAgain\">Xác nhận</button>");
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
//                    .append("<button id=\"confirm-information-ok").append(order.getId()).append("\" type=\"button\" class=\"btn btn-success\" data-bs-toggle=\"modal\" data-bs-target=\"#successModal").append(order.getId()).append("\">Xác nhận</button>\n")
//                    .append("            </div>")
//                    .append("        </div>")
//                    .append("    </div>")
//                    .append("</div>");
//
//// Third Nested Modal - Hoàn tất giao dịch
//            htmlBuilder.append("<div class=\"modal fade\" id=\"successModal").append(order.getId()).append("\" tabindex=\"-1\" aria-labelledby=\"successLabel").append(order.getId()).append("\" aria-hidden=\"true\">")
//                    .append("    <div class=\"modal-dialog\">")
//                    .append("        <div class=\"modal-content\">")
//                    .append("            <div class=\"modal-header\">")
//                    .append("                <h1 class=\"modal-title fs-5\" id=\"successLabel").append(order.getId()).append("\">Hoàn tất giao dịch</h1>")
//                    .append("                <button type=\"button\" class=\"btn-close\" data-bs-dismiss=\"modal\" aria-label=\"Close\"></button>")
//                    .append("            </div>")
//                    .append("            <div class=\"modal-body\">")
//                    .append("                <div>Giao dịch của bạn đã được hoàn tất. Cảm ơn bạn đã sử dụng dịch vụ của chúng tôi!</div>")
//                    .append("            </div>")
//                    .append("            <div class=\"modal-footer\">")
//                    .append("                <button type=\"button\" class=\"btn btn-secondary\" data-bs-dismiss=\"modal\">Đóng</button>")
//                    .append("            </div>")
//                    .append("        </div>")
//                    .append("    </div>")
//                    .append("</div>")
//                    .append("</div>");
//
//            htmlBuilder.append("</div>\n")
//                    .append("</div>\n")
//                    .append("</div>\n")
//                    .append("</div>\n")
//                    .append("</td>");
//
//            htmlBuilder.append("</tr>");
//        }

//        out.println(htmlBuilder.toString());
    request.setAttribute("orderList", newOrderList);
    request.getRequestDispatcher("MyPurchaseOrder.jsp").forward(request, response);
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
