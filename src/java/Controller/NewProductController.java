/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package Controller;

import DAO.ProductDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import Model.*;


/**
 *
 * @author ADMIN
 */
public class NewProductController extends HttpServlet {
   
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
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        ProductDAO productdao = new ProductDAO();
        HttpSession session = request.getSession();
        
        User userAccount = (User) session.getAttribute("account");
        //
        String name = request.getParameter("productName");
        String stringPrice = request.getParameter("productPrice");
        String description = request.getParameter("productDescription");
        String isBenBanSelected = request.getParameter("isBenBanSelected");
        String contact = request.getParameter("productContact");
        String isPublicSelected = request.getParameter("isPublicSelected");
        String hiddenField = request.getParameter("productHiddenField");
        String type = request.getParameter("productType");
        //
        String insertType = null;
        if(type.equals("tailieu")){
            insertType = "Tài liệu";
        }else if(type.equals("taikhoan")){
            insertType = "Tài khoản";
        }else if(type.equals("phanmem")){
            insertType = "Phần mềm";
        }else{
            insertType = "Khác";
        }
        //
        double price = Double.parseDouble(stringPrice);
        boolean chiuPhi = !Boolean.parseBoolean(isBenBanSelected);
        
        boolean congKhai = Boolean.parseBoolean(isPublicSelected);
        
        //
        productdao.insertNewProduct(name, description, chiuPhi, congKhai ,hiddenField ,price , contact, insertType, false, userAccount.getUserId());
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
