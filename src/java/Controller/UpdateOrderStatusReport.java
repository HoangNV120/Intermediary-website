/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controller;

import DAO.OrderDAO;
import DAO.ProductDAO;
import DAO.TransactionDAO;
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
import java.util.HashMap;
import utils.UserTokenMap;
import utils.UserWalletMap;

/**
 *
 * @author User
 */
public class UpdateOrderStatusReport extends HttpServlet {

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
            out.println("<title>Servlet UpdateOrderStatusReport</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet UpdateOrderStatusReport at " + request.getContextPath() + "</h1>");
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
        String productId = request.getParameter("productId");//duoc gui tu intermediateOrderInformation
        String orderSttReport = request.getParameter("orderStt");

        if (orderSttReport.equals("4")) {
            System.out.println("orderStt report: " + orderSttReport);
            int newStatus = 4;
            OrderDAO orderDao = new OrderDAO();
            Order order = orderDao.getOrderByProductId(productId);
            orderDao.updateOrderStatusByID(order.getId(), newStatus);
        } else if (orderSttReport.equals("6")) {
            int newStatus = 6;
            OrderDAO orderDao = new OrderDAO();

            Order order = orderDao.getOrderByProductId(productId);
            orderDao.updateOrderStatusByID(order.getId(), newStatus);

            //Người bán xác nhận thông tin đơn hàng sai => Hoàn tiền cho người mua
            UserDAO userdao = new UserDAO();
            ProductDAO pddao = new ProductDAO();
            String buyerName = pddao.getUserByProductId(productId);
            double balance = userdao.getUserWalletByUsername(buyerName);

            double newBalance = order.getProductprice() + balance;
            userdao.updateUserWallet(buyerName, newBalance);
            
            TransactionDAO tsdao = new TransactionDAO();
            //In progress...   
        }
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
