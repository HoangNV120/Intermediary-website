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
        ArrayList<Order> orderList;
        OrderDAO dao = new OrderDAO();
        HttpSession session = request.getSession();
        User userAccount = (User) session.getAttribute("account");

        int recordsPerPage = 8;
        String currentPage = request.getParameter("currentPage");
        orderList = dao.getBuyOrder(userAccount, currentPage, recordsPerPage);

        StringBuilder htmlBuilder = new StringBuilder();

        for (Order order : orderList) {
            htmlBuilder.append("<tr>");
            htmlBuilder.append("<td>").append(order.getId()).append("</td>");
            htmlBuilder.append("<td>").append(order.getProductname()).append("</td>");
            htmlBuilder.append("<td>").append(order.getHiddenField()).append("</td>");
//            htmlBuilder.append("<td>").append(order.getType()).append("</td>");
            if (order.getStatus() == 1) {
                htmlBuilder.append("<td>Sẵn sàng giao dịch</td>");
            }
            if (order.getStatus() == 2) {
                htmlBuilder.append("<td>Đang chờ người mua xác nhận</td>");
            }
            if (order.getStatus() == 3) {
                htmlBuilder.append("<td>Hoàn tất</td>");
            }
            UserDAO userdao = new UserDAO();
            User u = userdao.getUserbyId(order.getCreatedBy());
            htmlBuilder.append("<td>").append(u.getUserName()).append("</td>");
//            htmlBuilder.append("<td>").append(order.getProductcontact()).append("</td>");
//            if(order.getIsPrivate() == 0){
//                htmlBuilder.append("<td>Công khai</td>");
//            }else{
//                htmlBuilder.append("<td>Riêng tư</td>");
//            }
            htmlBuilder.append("<td>").append(order.getProductprice()).append("</td>");

            if (order.isFeePayer() == false) {
                htmlBuilder.append("<td>Bên bán</td>");
            } else {
                htmlBuilder.append("<td>Bên mua</td>");
            }

//            htmlBuilder.append("<td>").append(order.getTransactionfee()).append("</td>");
            htmlBuilder.append("<td>").append(order.getTotalPrice()).append("</td>");
//            htmlBuilder.append("<td>").append(order.getTruemoney()).append("</td>");
            
//            htmlBuilder.append("<td>").append(new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(order.getCreatedAt())).append("</td>");
//            htmlBuilder.append("<td>").append(new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(order.getUpdatedAt())).append("</td>");
            
            //Modal "Chi tiết"
            htmlBuilder.append("<td><button type=\"button\" class=\"btn btn-outline-success\" data-bs-toggle=\"modal\" data-bs-target=\"#exampleModal").append(order.getId()).append("\">Chi tiết</button>");
                htmlBuilder.append("<div class=\"modal fade\" id=\"exampleModal").append(order.getId()).append("\" tabindex=\"-1\" aria-labelledby=\"exampleModalLabel").append(order.getId()).append("\" aria-hidden=\"true\">\n")
                        .append("    <div class=\"modal-dialog\">\n")
                        .append("        <div class=\"modal-content\">\n")
                        .append("            <div class=\"modal-header\">\n")
                        .append("                <h1 class=\"modal-title fs-5\" id=\"exampleModalLabel").append(order.getId()).append("\">Giao dịch trung gian số ").append(order.getId()).append("</h1>\n")
                        .append("                <button type=\"button\" class=\"btn-close\" data-bs-dismiss=\"modal\" aria-label=\"Close\"></button>\n")
                        .append("            </div>\n")
                        .append("            <div class=\"modal-body\">\n")
                        .append("                <div>Mã trung gian: ").append(order.getId()).append("</div>\n")
                        .append("                        <div>Chủ đề trung gian: ").append(order.getProductname()).append("</div>\n")
                        .append("                        <div>Nội dung ẩn: ").append(order.getHiddenField()).append("</div>\n");
                htmlBuilder.append("<div>Loại sản phẩm: ").append(order.getType()).append("</div>");
                        if (order.getStatus() == 1) {
                            htmlBuilder.append("<div>Trạng thái: Sẵn sàng giao dịch</div>");
                        }
                        if (order.getStatus() == 2) {
                            htmlBuilder.append("<div>Trạng thái: Đang chờ người mua xác nhận</div>");
                        }
                        if (order.getStatus() == 3) {
                            htmlBuilder.append("<div>Trạng thái: Hoàn tất</div>");
                        }
                
                        htmlBuilder.append("<div>Người tạo giao dịch: ").append(u.getUserName()).append("</div>");
                        htmlBuilder.append("<div>Phương thức liên hệ: ").append(order.getProductcontact()).append("</div>");
            
            
                if(order.getIsPrivate() == 0){
                htmlBuilder.append("<div>Phạm vi: Công khai</div>");
            }else{
                htmlBuilder.append("<div>Phạm vi: Riêng tư</div>");
            }
            htmlBuilder.append("<div>Giá tiền: ").append(order.getProductprice());

            if (order.isFeePayer() == false) {
                htmlBuilder.append("<div>Bên chịu phí trung gian: Bên bán</div>");
            } else {
                htmlBuilder.append("<div>Bên chịu phí trung gian: Bên mua</div>");
            }

            htmlBuilder.append("<div>Phí trung gian: ").append(order.getTransactionfee()).append("</div>");
            htmlBuilder.append("<div>Tổng tiền bên mua cần thanh toán: ").append(order.getTotalPrice()).append("</div>");
//            htmlBuilder.append("<div>Tiền bên bán thực nhận: ").append(order.getTruemoney()).append("</div>");  //--------tiền bên bán thực nhận---------
            
            htmlBuilder.append("<div>Thời gian tạo: ").append(new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(order.getCreatedAt())).append("</div>");
            htmlBuilder.append("<div>Cập nhật cuối: ").append(new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(order.getUpdatedAt())).append("</div>");
            
            

                        htmlBuilder.append("            </div>\n")
                        .append("            <div class=\"modal-footer\">\n")
                        .append("                <button type=\"button\" class=\"btn btn-secondary\" data-bs-dismiss=\"modal\">Đóng</button>\n")
                        .append("            </div>\n")
                        .append("        </div>\n")
                        .append("    </div>\n")
                        .append("</div>\n");
            htmlBuilder.append("</td>");
            
            htmlBuilder.append("</tr>");
        }

        //tìm kiếm theo productType từ việc click vào type cụ thể ở trang home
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
