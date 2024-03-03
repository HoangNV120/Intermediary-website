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
//        response.setContentType("text/html;charset=UTF-8");
//        PrintWriter out = response.getWriter();
//        StringBuilder builder = new StringBuilder();
//
//        ArrayList<Order> orderlist;
//        OrderDAO dao = new OrderDAO();
//
//        String page = request.getParameter("currentPage");
//        orderlist = dao.getTop10SellOrder(page);
//
//        builder.append("                        <tr>\n"
//                + "                            <td></td>\n"
//                + "                            <td></td>\n"
//                + "                            <td></td>\n"
//                + "                            <td></td>\n"
//                + "                            <td></td>\n"
//                + "                            <td></td>\n"
//                + "                            <td></td>\n"
//                + "                            <td></td>\n"
//                + "                            <td></td>\n"
//                + "                            <td></td>\n"
//                + "                            <td></td>\n"
//                + "                            <td></td>\n"
//                + "                            <td></td>")
//                .append("</tr>");
//        for (Order o : orderlist) {
//            o.setTransactionfee((o.getProductprice() * 5) / 100);;
//            // Nếu trả về true thì mình chịu phí , người mua ko phải trả phí giao dịch
//            if (o.isFeePayer()) {
//                o.setTotalPrice(o.getProductprice());
//                o.setTruemoney(o.getProductprice() - o.getTransactionfee());
//            } else {
//                o.setTotalPrice(o.getProductprice() + o.getTransactionfee());
//                o.setTruemoney(o.getProductprice());
//            }
//            builder.append("<tr>").append("<td>")
//                    .append(o.getTransactionNo())
//                    .append("</td>")
//                    .append("<td>")
//                    .append(o.getProductname())
//                    .append("</td>");
//
//            switch (o.getStatus()) {
//                case 1:
//                    builder.append("<td>Trạng thái 1</td>");
//                    break;
//                case 2:
//                    builder.append("<td>Trạng thái 2</td>");
//                    break;
//                case 3:
//                    builder.append("<td>Trạng thái 3</td>");
//                    break;
//                case 4:
//                    builder.append("<td>Trạng thái 4</td>");
//                    break;
//                default:
//                    throw new AssertionError();
//            }
//
//            builder.append("<td>").append(o.getSellername()).append("</td>")
//                    .append("<td>").append(o.getProductcontact())
//                    .append("</td>");
//
//            if (o.getIsPrivate() == 0) {
//                builder.append("<td>Công khai</td>");
//            } else {
//                builder.append("<td>Riêng tư</td>");
//            }
//
//            builder.append("<td>").append(o.getProductprice()).append("</td>");
//
//            if (o.isFeePayer()) {
//                builder.append("<td>Bên bán</td>");
//            } else {
//                builder.append("<td>Bên mua</td>");
//            }
//
//            builder.append("<td>").append(o.getTransactionfee()).append("</td>")
//                    .append("<td>").append(o.getTotalPrice()).append("</td>")
//                    .append("<td>").append(o.getTruemoney()).append("</td>")
//                    .append("<td>").append(o.getType()).append("</td>")
//                    .append("<td>").append(o.getCreatedAt()).append("</td>")
//                    .append("<td>").append(o.getUpdatedAt()).append("</td>")
//                    .append("<td>")
//                    .append("<div class=\"d-flex justify-content-center\">")
//                    .append("<button class=\"btn btn-success btn-circle mx-2 \" data-bs-toggle=\"modal\" data-bs-target=\"#detailModal\">")
//                    .append("<i class=\"fas fa-eye\"></i>")
//                    .append("</button>")
//                    .append("<button class=\"btn btn-dark btn-circle mx-2 \" data-bs-toggle=\"modal\" data-bs-target=\"#historyModal\">")
//                    .append("<i class=\"fas fa-history\"></i>")
//                    .append("</button>")
//                    .append("</div>")
//                    .append("</td>")
//                    .append("</tr>");
//        }
//        out.println(builder.toString());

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
