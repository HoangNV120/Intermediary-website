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
//        ArrayList<Order> orderList;
//        OrderDAO dao = new OrderDAO();
//        orderList = dao.getTop10SellOrder("1");
////        totalList = dao.getSellOrder();
//        for (Order order : orderList) {
//            order.setTransactionfee((order.getProductprice() * 5) / 100);;
//            // Nếu trả về true thì mình chịu phí , người mua ko phải trả phí giao dịch
//            if (order.isFeePayer()) {
//                order.setTotalPrice(order.getProductprice());
//                order.setTruemoney(order.getProductprice() - order.getTransactionfee());
//            } else {
//                order.setTotalPrice(order.getProductprice() + order.getTransactionfee());
//                order.setTruemoney(order.getProductprice());
//            }
//        }
//        request.setAttribute("order", orderList);
//        request.getRequestDispatcher("MySellOrder.jsp").forward(request, response);
//        double totalPage = dao.getTotalPage(dao.getSellOrder().size(), 10);
//        HttpSession session = request.getSession();
//        session.setAttribute("totalPage", totalPage);

        HttpSession session = request.getSession();
        User userAccount = (User) session.getAttribute("account");

        int recordsPerPage = 8;
        String currentPage = request.getParameter("currentPage");
        orderList = dao.getSellOrder(userAccount, currentPage, recordsPerPage);

        StringBuilder htmlBuilder = new StringBuilder();

        for (Order order : orderList) {
            htmlBuilder.append("<tr>");
            htmlBuilder.append("<td>").append(order.getId()).append("</td>");
            htmlBuilder.append("<td>").append(order.getProductname()).append("</td>");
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
            htmlBuilder.append("<td>").append(order.getProductcontact()).append("</td>");
            if(order.getIsPrivate() == 0){
                htmlBuilder.append("<td>Công khai</td>");
            }else{
                htmlBuilder.append("<td>Riêng tư</td>");
            }
            
            htmlBuilder.append("<td>").append(order.getProductprice()).append("</td>");

            if (order.isFeePayer() == false) {
                htmlBuilder.append("<td>Bên bán</td>");
            } else {
                htmlBuilder.append("<td>Bên mua</td>");
            }

            htmlBuilder.append("<td>").append(order.getTransactionfee()).append("</td>");
            htmlBuilder.append("<td>").append(order.getTotalPrice()).append("</td>");
            htmlBuilder.append("<td>").append(order.getSellerReceivedTrueMoney()).append("</td>");
            htmlBuilder.append("<td>").append(order.getType()).append("</td>");
            htmlBuilder.append("<td>").append(new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(order.getCreatedAt())).append("</td>");
            htmlBuilder.append("<td>").append(new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(order.getUpdatedAt())).append("</td>");
            htmlBuilder.append("<td></td>");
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
