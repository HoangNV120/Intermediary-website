/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controller;

import DAO.PaymentDAO;
import Model.Payment;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public class TransactionManagementController extends HttpServlet {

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
            out.println("<title>Servlet TransactionManagementController</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet TransactionManagementController at " + request.getContextPath() + "</h1>");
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
        PaymentDAO dao = new PaymentDAO();
        ArrayList<Payment> paymentList = dao.getAllPayment();
        request.setAttribute("transactionHistory", paymentList);
        request.getRequestDispatcher("TransactionManagement.jsp").forward(request, response);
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
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        PaymentDAO dao = new PaymentDAO();

        String optionType = request.getParameter("optionType");
        String priceFrom = request.getParameter("priceFrom");
        String priceTo = request.getParameter("priceTo");
        String transactionType = request.getParameter("optionTransactionType");
        String productName = request.getParameter("productName");

        // Tìm kiếm và lấy dữ liệu từ cơ sở dữ liệu dựa trên các trường được chọn
        if (optionType != null && !optionType.isEmpty()) {
            ArrayList<Payment> paymentList1 = dao.getUserTransactionHistoryByTypeOfProduct(optionType);
            StringBuilder htmlBuilder = new StringBuilder();

            for (Payment o : paymentList1) {
                htmlBuilder.append("<tr class=\"text-center\">\n")
                        .append("    <td>").append(o.getTransactionNo()).append("</td>\n")
                        .append("    <td>").append(o.getAmount()).append("</td>\n");

                if (!o.isType()) {
                    htmlBuilder.append("    <td>-</td>\n");
                } else {
                    htmlBuilder.append("    <td>+</td>\n");
                }

                if (!o.isStatus()) {
                    htmlBuilder.append("    <td>Chưa xử lý</td>\n");
                } else {
                    htmlBuilder.append("    <td>Đã xử lý</td>\n");
                }

                htmlBuilder.append("    <td>").append(o.getCreatedBy()).append("</td>\n")
                        .append("    <td>").append(o.getCreatedAt()).append("</td>\n")
                        .append("    <td>").append(o.getUpdatedAt()).append("</td>\n")
                        .append("    <td><a class=\"text-decoration-none\" href=\"#\">Chi tiết</a></td>\n")
                        .append("</tr>");
            }

            out.println(htmlBuilder.toString());

        } else if (priceFrom != null && priceTo != null && !priceFrom.isEmpty() && !priceTo.isEmpty()) {
            ArrayList<Payment> paymentList2 = dao.getUserTransactionHistoryByPriceOfProduct(priceFrom, priceTo);
            StringBuilder htmlBuilder = new StringBuilder();

            for (Payment o : paymentList2) {
                htmlBuilder.append("<tr class=\"text-center\">\n")
                        .append("    <td>").append(o.getTransactionNo()).append("</td>\n")
                        .append("    <td>").append(o.getAmount()).append("</td>\n");

                if (!o.isType()) {
                    htmlBuilder.append("    <td>-</td>\n");
                } else {
                    htmlBuilder.append("    <td>+</td>\n");
                }

                if (!o.isStatus()) {
                    htmlBuilder.append("    <td>Chưa xử lý</td>\n");
                } else {
                    htmlBuilder.append("    <td>Đã xử lý</td>\n");
                }

                htmlBuilder.append("    <td>").append(o.getCreatedBy()).append("</td>\n")
                        .append("    <td>").append(o.getCreatedAt()).append("</td>\n")
                        .append("    <td>").append(o.getUpdatedAt()).append("</td>\n")
                        .append("    <td><a class=\"text-decoration-none\" href=\"#\">Chi tiết</a></td>\n")
                        .append("</tr>");
            }

            out.println(htmlBuilder.toString());
        } else if (transactionType != null && !transactionType.isEmpty()) {
            ArrayList<Payment> paymentList3 = dao.getUserTransactionHistoryByTypeOfTransaction(transactionType);
            StringBuilder htmlBuilder = new StringBuilder();

            for (Payment o : paymentList3) {
                htmlBuilder.append("<tr class=\"text-center\">\n")
                        .append("    <td>").append(o.getTransactionNo()).append("</td>\n")
                        .append("    <td>").append(o.getAmount()).append("</td>\n");

                if (!o.isType()) {
                    htmlBuilder.append("    <td>-</td>\n");
                } else {
                    htmlBuilder.append("    <td>+</td>\n");
                }

                if (!o.isStatus()) {
                    htmlBuilder.append("    <td>Chưa xử lý</td>\n");
                } else {
                    htmlBuilder.append("    <td>Đã xử lý</td>\n");
                }

                htmlBuilder.append("    <td>").append(o.getCreatedBy()).append("</td>\n")
                        .append("    <td>").append(o.getCreatedAt()).append("</td>\n")
                        .append("    <td>").append(o.getUpdatedAt()).append("</td>\n")
                        .append("    <td><a class=\"text-decoration-none\" href=\"#\">Chi tiết</a></td>\n")
                        .append("</tr>");
            }

            out.println(htmlBuilder.toString());
        } else if (productName != null && !productName.isEmpty()) {
            ArrayList<Payment> paymentList4 = dao.getUserTransactionHistoryByNameOfProduct(productName);
            StringBuilder htmlBuilder = new StringBuilder();

            for (Payment o : paymentList4) {
                htmlBuilder.append("<tr class=\"text-center\">\n")
                        .append("    <td>").append(o.getTransactionNo()).append("</td>\n")
                        .append("    <td>").append(o.getAmount()).append("</td>\n");

                if (!o.isType()) {
                    htmlBuilder.append("    <td>-</td>\n");
                } else {
                    htmlBuilder.append("    <td>+</td>\n");
                }

                if (!o.isStatus()) {
                    htmlBuilder.append("    <td>Chưa xử lý</td>\n");
                } else {
                    htmlBuilder.append("    <td>Đã xử lý</td>\n");
                }

                htmlBuilder.append("    <td>").append(o.getCreatedBy()).append("</td>\n")
                        .append("    <td>").append(o.getCreatedAt()).append("</td>\n")
                        .append("    <td>").append(o.getUpdatedAt()).append("</td>\n")
                        .append("    <td><a class=\"text-decoration-none\" href=\"#\">Chi tiết</a></td>\n")
                        .append("</tr>");
            }

            out.println(htmlBuilder.toString());
        }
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
