/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controller;

import Model.User;
import dal.UserDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 *
 * @author User
 */
public class LoginPageController extends HttpServlet {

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
            out.println("<title>Servlet Login</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet Login at " + request.getContextPath() + "</h1>");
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
//tạo captcha và gửi tới giao diện Login
        String captcha = "";
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        for (int i = 0; i < 6; i++) {
            captcha += characters.charAt((int) Math.floor(Math.random() * characters.length()));
        }
        request.getSession().setAttribute("captcha", captcha);
        request.getRequestDispatcher("LoginPage.jsp").forward(request, response);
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
        String accountName = request.getParameter("username");
        String pass = request.getParameter("password");
        String userInputCaptcha = request.getParameter("captcha_input");
        //Kiểm tra xem người dùng đã nhập tên người dùng và mật khẩu hay chưa
        if (accountName == null || accountName.isEmpty() || pass == null || pass.isEmpty()) {
            // Nếu không nhập đủ thông tin, quay lại trang jsp
            request.getRequestDispatcher("LoginPage.jsp").forward(request, response);
            return;
        }

        // Kiểm tra captcha
        String captcha = (String) request.getSession().getAttribute("captcha");
        if (!userInputCaptcha.equals(captcha)) {
            // Nếu captcha không hợp lệ, quay lại trang jsp
            request.setAttribute("mess", "Captcha không hợp lệ.");
            request.getRequestDispatcher("LoginPage.jsp").forward(request, response);
            return;
        }

        UserDAO dao = new UserDAO();
        User anAccount = dao.login(accountName, pass);
        if (anAccount == null) {
            request.setAttribute("mess", "Sai tài khoản hoặc mật khẩu.");
            request.setAttribute("userNameValue", accountName);
            request.setAttribute("passwordValue", pass);
            request.getRequestDispatcher("LoginPage.jsp").forward(request, response);
        } else {
            HttpSession session = request.getSession();
            session.setAttribute("accountSession", anAccount);
            session.setMaxInactiveInterval(600);//a session with 600 seconds = 10 minutes
            response.sendRedirect("HomePage.jsp");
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
