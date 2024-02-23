/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package Controller;

import DAO.UserDAO;
import Model.User;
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
public class OrderCreated extends HttpServlet {
   
    /** 
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code> methods.
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet OrderCreated</title>");  
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet OrderCreated at " + request.getContextPath () + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    } 

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /** 
     * Handles the HTTP <code>GET</code> method.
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
        
        HttpSession session = request.getSession();
        User userAccount = (User) session.getAttribute("account");
        //lấy dữ liệu wallet từ database
        double accountBalance = userAccount.getWallet();
//        xử lý trường hợp người dùng đăng nhập phiên ở 2 tab/trình duyệt khác nhau, nhưng vẫn cùng 1 account

        
        //Kiểm tra số dư hiện tại: nếu số dư không đủ => thông báo, return
//        if(){
//            //Số dư không đủ, chuyển tới nạp tiền
//            
//        }else{
//            //Số dư đủ => Cho phép thanh toán
//            
//        }
//        
        
        
        
        
        //xử lý sau khi đã nhấn nút xác nhận mua hàng (trừ tiền trong ví của người mua)

        //gọi hàm tạo đơn hàng/ tạo bản ghi vào bảng order
        //kiểm tra đó là đơn bán/mua
        
        //set status
        //đơn hàng sau khi được mua thì status đổi thành: Đã thanh toán
       
    } 

    /** 
     * Handles the HTTP <code>POST</code> method.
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
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
