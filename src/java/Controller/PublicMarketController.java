/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controller;

import DAO.ProductDAO;
import Model.Product;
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
public class PublicMarketController extends HttpServlet {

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
            out.println("<title>Servlet PublicMarketController</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet PublicMarketController at " + request.getContextPath() + "</h1>");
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

        ProductDAO productdao = new ProductDAO();

        String productType = request.getParameter("productType");
        String currentPage = request.getParameter("currentPage");
        
        int recordsPerPage = 8;
        StringBuilder htmlBuilder = new StringBuilder();
        ArrayList<Product> pdList;
        
        //tìm kiếm theo productType từ việc click vào type cụ thể ở trang home
        if (productType != "" && productType != null) {
            pdList = productdao.getAllProductBySpecificType(productType, currentPage, recordsPerPage);
            for (Product o : pdList) {
                htmlBuilder.append("<div class=\"col-md-3 mb-4\">")
                        .append("<div class=\"card\" style=\"height: 100%\">");


        
        //tìm kiếm theo productType từ việc click vào type cụ thể ở trang home
        if (productType != "" && productType != null) {
            pdList = productdao.getAllProductBySpecificType(productType, currentPage, recordsPerPage);
            for (Product o : pdList) {
                htmlBuilder.append("<div class=\"col-md-3 mb-4\">")
                        .append("<div class=\"card\" style=\"height: 100%\">");

                // Add your image logic here based on product type
                switch (o.getType()) {
                    case "Phần mềm":
                        htmlBuilder.append("<img style=\"height: 65%\" src=\"./logo_icon_blabla/software.jpg\" class=\"card-img-left img-fluid\" alt=\"...\">");
                        break;
                    case "Tài liệu":
                        htmlBuilder.append("<img style=\"height: 65%\" src=\"./logo_icon_blabla/document.jpg\" class=\"card-img-left img-fluid\" alt=\"...\">");
                        break;
                    case "Tài khoản":
                        htmlBuilder.append("<img style=\"height: 65%\" src=\"./logo_icon_blabla/account.jpg\" class=\"card-img-left img-fluid\" alt=\"...\">");
                        break;
                    case "Khác":
                        htmlBuilder.append("<img style=\"height: 65%\" src=\"./logo_icon_blabla/other.jpg\" class=\"card-img-left img-fluid\" alt=\"...\">");
                        break;
                    default:
                        break;
                }

                htmlBuilder.append("<div class=\"card-body\">")
                        .append("<h5 class=\"card-title\">Tên sản phẩm: ").append(o.getName()).append("</h5>")
                        .append("<p class=\"card-text\">Người bán: ").append(o.getCreatedBy()).append("</p>")
                        .append("<p class=\"card-text product-description\" id=\"productDescription_").append(o.getId()).append("\">Mô tả: ").append(o.getDescription()).append("</p>")
                        .append("<p class=\"card-text\">Giá: ").append(o.getPrice()).append("</p>")
                        .append("<button type=\"button\" value=\"").append(o.getId()).append("\" class=\"btn btn-outline-success d-block text-center product-detail\" data-bs-toggle=\"modal\" data-bs-target=\"#openProductDetail\">Chi tiết</button>")
                        .append("</div>")
                        .append("</div>")
                        .append("</div>");

                // Close row and start a new row after every 4 products
                if (pdList.indexOf(o) % 4 == 3) {
                    htmlBuilder.append("</div><div class=\"row\">");
                }
            }
        }
          out.println(htmlBuilder.toString());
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

        ProductDAO productdao = new ProductDAO();

        String nameProduct = request.getParameter("nameProduct");
        String optionProductType = request.getParameter("optionProductType");
        String priceProductFrom = request.getParameter("priceProductFrom");
        String priceProductTo = request.getParameter("priceProductTo");
        String currentPage = request.getParameter("currentPage");
        int recordsPerPage = 8;
        StringBuilder htmlBuilder = new StringBuilder();
        ArrayList<Product> pdList;

        
            //Tìm kiếm trong phạm vi trang public market
            if (nameProduct == "" && optionProductType == "" && priceProductFrom == "" && priceProductTo == "") {
                //Hiển thị all sản phẩm khi mới load page
                pdList = productdao.getAllProduct(currentPage, recordsPerPage);
                for (Product o : pdList) {
                    htmlBuilder.append("<div class=\"col-md-3 mb-4\">")
                            .append("<div class=\"card\" style=\"height: 100%\">");

                    switch (o.getType()) {
                        case "Phần mềm":
                            htmlBuilder.append("<img style=\"height: 65%\" src=\"./logo_icon_blabla/software.jpg\" class=\"card-img-left img-fluid\" alt=\"...\">");
                            break;
                        case "Tài liệu":
                            htmlBuilder.append("<img style=\"height: 65%\" src=\"./logo_icon_blabla/document.jpg\" class=\"card-img-left img-fluid\" alt=\"...\">");
                            break;
                        case "Tài khoản":
                            htmlBuilder.append("<img style=\"height: 65%\" src=\"./logo_icon_blabla/account.jpg\" class=\"card-img-left img-fluid\" alt=\"...\">");
                            break;
                        case "Khác":
                            htmlBuilder.append("<img style=\"height: 65%\" src=\"./logo_icon_blabla/other.jpg\" class=\"card-img-left img-fluid\" alt=\"...\">");
                            break;
                        default:
                            break;
                    }

                    htmlBuilder.append("<div class=\"card-body\">")
                            .append("<h5 class=\"card-title\">Tên sản phẩm: ").append(o.getName()).append("</h5>")
                            .append("<p class=\"card-text\">Người bán: ").append(o.getCreatedBy()).append("</p>")
                            .append("<p class=\"card-text product-description\" id=\"productDescription_").append(o.getId()).append("\">Mô tả: ").append(o.getDescription()).append("</p>")
                            .append("<p class=\"card-text\">Giá: ").append(o.getPrice()).append("</p>")
                            .append("<button type=\"button\" value=\"").append(o.getId()).append("\" class=\"btn btn-outline-success d-block text-center product-detail\" data-bs-toggle=\"modal\" data-bs-target=\"#openProductDetail\">Chi tiết</button>")
                            .append("</div>")
                            .append("</div>")
                            .append("</div>");

                    // Close row and start a new row after every 4 products
                    if (pdList.indexOf(o) % 4 == 3) {
                        htmlBuilder.append("</div><div class=\"row\">");
                    }
                }
            }

            // Tìm kiếm và lấy dữ liệu từ cơ sở dữ liệu dựa trên các trường được chọn
            if (nameProduct != null && !nameProduct.isEmpty()) {
                pdList = productdao.getAllProductByName(nameProduct, currentPage, recordsPerPage);
                for (Product o : pdList) {
                    htmlBuilder.append("<div class=\"col-md-3 mb-4\">")
                            .append("<div class=\"card\" style=\"height: 100%\">");

                    // Add your image logic here based on product type
                    switch (o.getType()) {
                        case "Phần mềm":
                            htmlBuilder.append("<img style=\"height: 65%\" src=\"./logo_icon_blabla/software.jpg\" class=\"card-img-left img-fluid\" alt=\"...\">");
                            break;
                        case "Tài liệu":
                            htmlBuilder.append("<img style=\"height: 65%\" src=\"./logo_icon_blabla/document.jpg\" class=\"card-img-left img-fluid\" alt=\"...\">");
                            break;
                        case "Tài khoản":
                            htmlBuilder.append("<img style=\"height: 65%\" src=\"./logo_icon_blabla/account.jpg\" class=\"card-img-left img-fluid\" alt=\"...\">");
                            break;
                        case "Khác":
                            htmlBuilder.append("<img style=\"height: 65%\" src=\"./logo_icon_blabla/other.jpg\" class=\"card-img-left img-fluid\" alt=\"...\">");
                            break;
                        default:
                            break;
                    }

                    htmlBuilder.append("<div class=\"card-body\">")
                            .append("<h5 class=\"card-title\">Tên sản phẩm: ").append(o.getName()).append("</h5>")
                            .append("<p class=\"card-text\">Người bán: ").append(o.getCreatedBy()).append("</p>")
                            .append("<p class=\"card-text product-description\" id=\"productDescription_").append(o.getId()).append("\">Mô tả: ").append(o.getDescription()).append("</p>")
                            .append("<p class=\"card-text\">Giá: ").append(o.getPrice()).append("</p>")
                            .append("<button type=\"button\" value=\"").append(o.getId()).append("\" class=\"btn btn-outline-success d-block text-center product-detail\" data-bs-toggle=\"modal\" data-bs-target=\"#openProductDetail\">Chi tiết</button>")
                            .append("</div>")
                            .append("</div>")
                            .append("</div>");

                    // Close row and start a new row after every 4 products
                    if (pdList.indexOf(o) % 4 == 3) {
                        htmlBuilder.append("</div><div class=\"row\">");
                    }
                }

            } 
            if (priceProductFrom != null && priceProductTo != null && !priceProductFrom.isEmpty() && !priceProductTo.isEmpty()) {
                pdList = productdao.getAllProductByPriceFromTo(priceProductFrom, priceProductTo, currentPage, recordsPerPage);
                for (Product o : pdList) {
                    htmlBuilder.append("<div class=\"col-md-3 mb-4\">")
                            .append("<div class=\"card\" style=\"height: 100%\">");

                    // Add your image logic here based on product type
                    switch (o.getType()) {
                        case "Phần mềm":
                            htmlBuilder.append("<img style=\"height: 65%\" src=\"./logo_icon_blabla/software.jpg\" class=\"card-img-left img-fluid\" alt=\"...\">");
                            break;
                        case "Tài liệu":
                            htmlBuilder.append("<img style=\"height: 65%\" src=\"./logo_icon_blabla/document.jpg\" class=\"card-img-left img-fluid\" alt=\"...\">");
                            break;
                        case "Tài khoản":
                            htmlBuilder.append("<img style=\"height: 65%\" src=\"./logo_icon_blabla/account.jpg\" class=\"card-img-left img-fluid\" alt=\"...\">");
                            break;
                        case "Khác":
                            htmlBuilder.append("<img style=\"height: 65%\" src=\"./logo_icon_blabla/other.jpg\" class=\"card-img-left img-fluid\" alt=\"...\">");
                            break;
                        default:
                            break;
                    }

                    htmlBuilder.append("<div class=\"card-body\">")
                            .append("<h5 class=\"card-title\">Tên sản phẩm: ").append(o.getName()).append("</h5>")
                            .append("<p class=\"card-text\">Người bán: ").append(o.getCreatedBy()).append("</p>")
                            .append("<p class=\"card-text product-description\" id=\"productDescription_").append(o.getId()).append("\">Mô tả: ").append(o.getDescription()).append("</p>")
                            .append("<p class=\"card-text\">Giá: ").append(o.getPrice()).append("</p>")
                            .append("<button type=\"button\" value=\"").append(o.getId()).append("\" class=\"btn btn-outline-success d-block text-center product-detail\" data-bs-toggle=\"modal\" data-bs-target=\"#openProductDetail\">Chi tiết</button>")
                            .append("</div>")
                            .append("</div>")
                            .append("</div>");

                    // Close row and start a new row after every 4 products
                    if (pdList.indexOf(o) % 4 == 3) {
                        htmlBuilder.append("</div><div class=\"row\">");
                    }
                }
//            out.println(htmlBuilder.toString());
            } 
            if (optionProductType != null && !optionProductType.isEmpty()) {
                pdList = productdao.getAllProductBySpecificType(optionProductType, currentPage, recordsPerPage);
//            StringBuilder htmlBuilder = new StringBuilder();

                for (Product o : pdList) {
                    htmlBuilder.append("<div class=\"col-md-3 mb-4\">")
                            .append("<div class=\"card\" style=\"height: 100%\">");

                    // Add your image logic here based on product type
                    switch (o.getType()) {
                        case "Phần mềm":
                            htmlBuilder.append("<img style=\"height: 65%\" src=\"./logo_icon_blabla/software.jpg\" class=\"card-img-left img-fluid\" alt=\"...\">");
                            break;
                        case "Tài liệu":
                            htmlBuilder.append("<img style=\"height: 65%\" src=\"./logo_icon_blabla/document.jpg\" class=\"card-img-left img-fluid\" alt=\"...\">");
                            break;
                        case "Tài khoản":
                            htmlBuilder.append("<img style=\"height: 65%\" src=\"./logo_icon_blabla/account.jpg\" class=\"card-img-left img-fluid\" alt=\"...\">");
                            break;
                        case "Khác":
                            htmlBuilder.append("<img style=\"height: 65%\" src=\"./logo_icon_blabla/other.jpg\" class=\"card-img-left img-fluid\" alt=\"...\">");
                            break;
                        default:
                            break;
                    }

                    htmlBuilder.append("<div class=\"card-body\">")
                            .append("<h5 class=\"card-title\">Tên sản phẩm: ").append(o.getName()).append("</h5>")
                            .append("<p class=\"card-text\">Người bán: ").append(o.getCreatedBy()).append("</p>")
                            .append("<p class=\"card-text product-description\" id=\"productDescription_").append(o.getId()).append("\">Mô tả: ").append(o.getDescription()).append("</p>")
                            .append("<p class=\"card-text\">Giá: ").append(o.getPrice()).append("</p>")
                            .append("<button type=\"button\" value=\"").append(o.getId()).append("\" class=\"btn btn-outline-success d-block text-center product-detail\" data-bs-toggle=\"modal\" data-bs-target=\"#openProductDetail\">Chi tiết</button>")
                            .append("</div>")
                            .append("</div>")
                            .append("</div>");

                    // Close row and start a new row after every 4 products
                    if (pdList.indexOf(o) % 4 == 3) {
                        htmlBuilder.append("</div><div class=\"row\">");
                    }
                }

            }

        out.println(htmlBuilder.toString());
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