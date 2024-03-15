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
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
            ArrayList<Product> pdList;
            ProductDAO dao = new ProductDAO();
            HttpSession session = request.getSession();
            User user = (User) session.getAttribute("account");
            int recordsPerPage = 10;
            String currentPage = request.getParameter("currentPage");
            System.out.println("currentPage: "+currentPage);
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
                System.out.println("p.Status: "+ p.getStatus());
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
                    htmlBuilder.append("<td>Không</td>"); //người mua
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
                } else {
                    htmlBuilder.append("<td>Bên mua</td>");
                }
                
                htmlBuilder.append("<td>").append(p.getType()).append("</td>");
                htmlBuilder.append("<td>Hành động</td>");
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
