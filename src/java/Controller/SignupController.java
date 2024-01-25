/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controller;

import DAO.UserDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import utils.Encrypt;
import utils.SendEmail;

/**
 *
 * @author ADMIN
 */
public class SignupController extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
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
        request.getRequestDispatcher("SignUpPage.jsp").forward(request, response);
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
        PrintWriter out = response.getWriter();
        // khởi tạo các object cần thiết
        HttpSession session = request.getSession();
        UserDAO u = new UserDAO();
        // lấy thông tin như username, password và mail từ form đăng ký về đây
        String usernameSignup = request.getParameter("username");

        String passwordSignup = request.getParameter("password");

        String emailSignup = request.getParameter("email");

        // lấy captcha từ form đăng ký về đây
        String captchaSignup = request.getParameter("captcha");

        String captchas = "";

        // gọi captcha từ session và gán nó vào biến captchas
        try {
            captchas = session.getAttribute("captchas").toString();
            session.removeAttribute("captchas");
        } catch (Exception ex) {

        }
        // so sánh xem captcha lấy từ form đăng ký với captcha lấy từ session
        if (captchas.equals(captchaSignup)) {
            // nếu đúng captcha và thỏa mãn các điều kiện trên frontend thì gán
            // username, password và gmail lên session để dùng sau khi nhập OTP
            if(u.checkUsernameExist(usernameSignup)){
                request.setAttribute("message", "Tên đăng nhập này đã tồn tại trong hệ thống! Vui lòng thử lại!");
                request.getRequestDispatcher("SignUpPage.jsp").forward(request, response);
            }
            session.setAttribute("usernameSignup", usernameSignup);
            session.setAttribute("passwordSignup", passwordSignup);
            session.setAttribute("emailSignup", emailSignup);
            request.setAttribute("emailValue", emailSignup);
            // sinh OTP ngẫu nhiên và lưu vào session
            String otpSignup = Encrypt.generateOTP();
            session.setAttribute("otpSignup", otpSignup);
            // gửi OTP đó về mail cho người dùng
            SendEmail.sendOTP(emailSignup,"Xác thực tài khoản tại hệ thống giao dịch trung gian GD77_G6", otpSignup);
            session.setMaxInactiveInterval(3 * 60); // 3 phút
            // chuyển hướng về trang nhập OTP
            request.getRequestDispatcher("ConfirmSignupOTP.jsp").forward(request, response);
        } else {
            // nếu sai catpcha thì lưu lại thông tin người dùng đã nhập
            // đẩy ngược lại lên SignupPage.jsp
            request.setAttribute("usernameValue", usernameSignup);
            request.setAttribute("emailValue", emailSignup);
            request.setAttribute("message", "Mã captcha không đúng! Vui lòng thử lại");
            request.getRequestDispatcher("SignUpPage.jsp").forward(request, response);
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
