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
import Model.Product;
import Model.User;
import com.google.gson.Gson;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public class UpdateOrderStatusNSellerWalletController extends HttpServlet {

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
            out.println("<title>Servlet UpdateOrderStatusNSellerWalletController</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet UpdateOrderStatusNSellerWalletController at " + request.getContextPath() + "</h1>");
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
        String productId = request.getParameter("productId");
        String sellerReceivedTrueMoney = request.getParameter("sellerReceivedTrueMoney");
        double sellerTrueMoneyDouble = Double.parseDouble(sellerReceivedTrueMoney);
        int newStatus = 3;
        UserDAO userdao = new UserDAO();
        OrderDAO orderDao = new OrderDAO();
        ProductDAO pddao = new ProductDAO();
        TransactionDAO tsDao = new TransactionDAO();
        Order o = orderDao.getOrderByProductId(productId);

        Product product = getProductCreateByName(pddao.getProductInformation(productId));
        String sellerUserName = product.getUser().getUserName();

        HttpSession session = request.getSession();
        String oldStatus = (String) session.getAttribute("orderStatus");
        if (oldStatus == "2" || oldStatus == "5") {
            session.setAttribute("orderStatus", "3");
            orderDao.updateOrderStatusByID(o.getId(), newStatus);

            //--thực hiện phần cộng tiền cho người bán chỉ sau khi người mua xác nhận đơn hàng thành công - status: 3 --
            //cộng tiền cho người bán (sellerReceivedTrueMoney - đã bao gồm trừ tiền phí trung gian của người bán (nếu người bán chịu phí))
            User sellerInfor = userdao.getUserByUsername(sellerUserName);
            double accountBalanceSeller = sellerInfor.getWallet();
            userdao.updateUserWallet(sellerUserName, (accountBalanceSeller + sellerTrueMoneyDouble));

            //chèn bản ghi vào lịch sử giao dịch khi người bán đã được cộng tiền
            tsDao.insertNewTransactionAfterOrderSuccess(sellerInfor, o.getId(), sellerTrueMoneyDouble);

            //Update trạng thái order và tiền cho người bán thành công
            session.removeAttribute("productId");
            session.removeAttribute("sellerTrueMoney");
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
//        processRequest(request, response);
        PrintWriter out = response.getWriter();
        String orderId = request.getParameter("orderId");
        ProductDAO pddao = new ProductDAO();
        String pId = pddao.getProductIdbyOrderId(orderId);

        String pIdJSON = new Gson().toJson(pId);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(pIdJSON);
    }

    private Product getProductCreateByName(Product product) {
        int userId = product.getCreatedBy();
        UserDAO userDAO = new UserDAO();
        User user = userDAO.getUserbyId(userId);
        product.setUser(user);
        return product;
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
