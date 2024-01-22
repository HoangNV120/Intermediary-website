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
public class VerifyEmailController extends HttpServlet {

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
            out.println("<title>Servlet VerifyEmailController</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet VerifyEmailController at " + request.getContextPath() + "</h1>");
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
        HttpSession session = request.getSession();
        String action = (String) session.getAttribute("action") + "";
        if (action.equals("forget")) {
            request.getRequestDispatcher("VerifyEmailPage.jsp").forward(request, response);
        }
        else{
            request.setAttribute("message", "Bạn không có quyền truy cập vào trang này!");
            request.getRequestDispatcher("LoginPage.jsp").forward(request, response);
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
        HttpSession session = request.getSession();
        String action = (String) session.getAttribute("action") + "";
        if (action == null) {
            session.invalidate();
            request.setAttribute("message", "Bạn không có quyền truy cập vào trang gửi otp ");
            request.getRequestDispatcher("Login.jsp").forward(request, response);
        } else {
            String otp = (String) session.getAttribute("otp") + "";
            String username = (String) session.getAttribute("username") + "";
            UserDAO userDAO = new UserDAO();
            String email = userDAO.getEmailByUsername(username);
            String otpAction = request.getParameter("action");
            if (otpAction.equals("submit")) {

                String num1 = request.getParameter("num1").trim();
                String num2 = request.getParameter("num2").trim();
                String num3 = request.getParameter("num3").trim();
                String num4 = request.getParameter("num4").trim();
                String num5 = request.getParameter("num5").trim();
                String num6 = request.getParameter("num6").trim();
                String otpInput = num1 + num2 + num3 + num4 + num5 + num6;

                int otpSubmitCount = (int) session.getAttribute("otpSubmitCount");
                if (otpSubmitCount == 5) {
                    session.removeAttribute("otp");
                    session.setAttribute("otp", "");
                    session.removeAttribute("otpSubmitCount");
                    session.setAttribute("otpSubmitCount", 0);
                    request.setAttribute("message", "Mã OTP không chính xác, vui lòng thử lại.");
                    request.getRequestDispatcher("VerifyEmailPage.jsp").forward(request, response);
                } else {
                    if (otpInput.equals(otp)) {
                        long otpExpiredTime = (Long) session.getAttribute("otpExpiredTime");
                        long currentTime = System.currentTimeMillis();
                        session.removeAttribute("otp");
                        if (otpExpiredTime < currentTime) {
                            session.setAttribute("otp", "");
                            request.setAttribute("message", "Mã OTP không chính xác, vui lòng thử lại.");
                            otpSubmitCount++;
                            session.removeAttribute("otpSubmitCount");
                            session.setAttribute("otpSubmitCount", otpSubmitCount);
                            request.getRequestDispatcher("VerifyEmailPage.jsp").forward(request, response);
                        } else {
                            session.setAttribute("verify", "ok");
                            session.removeAttribute("otpSubmitCount");
                            session.removeAttribute("otpResendCount");
                            session.removeAttribute("otpExpiredTime");
                            response.sendRedirect("/swp391_g6_se1755_net/reset-password");
                        }

                    } else {
                        request.setAttribute("message", "Mã OTP không chính xác, vui lòng thử lại.");
                        otpSubmitCount++;
                        session.removeAttribute("otpSubmitCount");
                        session.setAttribute("otpSubmitCount", otpSubmitCount);
                        request.getRequestDispatcher("VerifyEmailPage.jsp").forward(request, response);
                    }
                }
            } else if (otpAction.equals("resend")) {
                Integer otpResendCount = (Integer) session.getAttribute("otpResendCount");
                Long lastOtpTime = (Long) session.getAttribute("lastOtpTime");
                long oneMinuteInMillis = 60 * 1000;
                long currentTime = System.currentTimeMillis();
                if (otpResendCount == 5 && System.currentTimeMillis() - lastOtpTime <= oneMinuteInMillis) {
                    request.setAttribute("message", "Yêu cầu gửi quá nhiều lần. Vui lòng đợi trong giây lát");
                    request.getRequestDispatcher("VerifyEmailPage.jsp").forward(request, response);
                } else {
                    if (otpResendCount == null || lastOtpTime == null || System.currentTimeMillis() - lastOtpTime > oneMinuteInMillis) {
                        otpResendCount = 1;
                    } else {
                        otpResendCount++;
                    }
                }
                session.removeAttribute("otpResendCount");
                session.removeAttribute("lastOtpTime");
                session.setAttribute("otpResendCount", otpResendCount);
                session.setAttribute("lastOtpTime", currentTime);
                session.removeAttribute("otp");
                session.removeAttribute("otpExpiredTime");
                otp = Encrypt.generateOTP();
                session.setAttribute("otp", otp);
                long otpExpireTime = System.currentTimeMillis() + 5 * 60 * 1000;
                session.setAttribute("otpExpiredTime", otpExpireTime);
                SendEmail.sendOTP(email, "Xác thực tài khoản", otp);
                request.setAttribute("message", "Mail đã được gửi. Vui lòng kiểm tra hòm thư của bạn.");
                request.getRequestDispatcher("VerifyEmailPage.jsp").forward(request, response);
            }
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
