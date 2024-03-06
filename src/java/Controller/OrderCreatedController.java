/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controller;

import DAO.OrderDAO;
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
import java.util.LinkedList;
import java.util.Queue;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public class OrderCreatedController extends HttpServlet {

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
            out.println("<title>Servlet OrderCreated</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet OrderCreated at " + request.getContextPath() + "</h1>");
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
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        String productId = request.getParameter("productId");
        String benChiuPhi = request.getParameter("benChiuPhi");
        UserDAO userdao = new UserDAO();
        OrderDAO orderDao = new OrderDAO();

        HttpSession session = request.getSession();
        User userAccount = (User) session.getAttribute("account");
        //lấy dữ liệu wallet từ database
        double accountBalance = userAccount.getWallet();

        //--------------tạo đơn mua của tôi-------------------------
        ProductDAO dao = new ProductDAO();
//        ArrayList<Product> pdList = dao.getAllProduct("1", 100);
        Product product = dao.getProductInformation(productId);
        
        //mặc định là ở trạng thái sẵn sàng giao dịch (1) (sau khi sản phẩm được đăng lên)
        //sau khi ấn "Mua" => Tạo bản ghi mới vào order, correspond
        int status = 2; //Đã thanh toán, "Chờ xác nhận" từ phía người mua
        orderDao.createNewBuyOrder(userAccount, product, benChiuPhi, status);//chèn bản ghi vào bảng order và correspond

        User user = userdao.getUserbyId(userAccount.getUserId());
        Order newestOrder = orderDao.getLastestBuyOrder(product);

        StringBuilder htmlBuilder = new StringBuilder();
        htmlBuilder.append("<tr>");
        htmlBuilder.append("<td>Mã trung gian</td>");
        htmlBuilder.append("<td>").append(newestOrder.getId()).append("</td>");
        htmlBuilder.append("</tr>");
        htmlBuilder.append("<tr>");
        htmlBuilder.append("<td>Chủ đề trung gian</td>");
        htmlBuilder.append("<td>").append(newestOrder.getProductname()).append("</td>");
        htmlBuilder.append("</tr>");
        htmlBuilder.append("<tr>");
        htmlBuilder.append("<td>Nội dung ẩn</td>");
        htmlBuilder.append("<td>").append(newestOrder.getHiddenField()).append("</td>");
        htmlBuilder.append("</tr>");
        htmlBuilder.append("<tr>");
        htmlBuilder.append("<td>Trạng thái</td>");
        if (newestOrder.getStatus() == 1) {
            htmlBuilder.append("<td>Sẵn sàng giao dịch</td>");
        } else if (newestOrder.getStatus() == 2) {
            htmlBuilder.append("<td>Chờ xác nhận từ người mua</td>");
        }
        htmlBuilder.append("</tr>");
        htmlBuilder.append("<tr>");
        htmlBuilder.append("<td>Người bán</td>");

        User u = userdao.getUserbyId(newestOrder.getProductCreatedBy());
        htmlBuilder.append("<td>").append(u.getUserName()).append("</td>");
        htmlBuilder.append("</tr>");
        htmlBuilder.append("<tr>");
        htmlBuilder.append("<td>Phương thức liên hệ</td>");
        htmlBuilder.append("<td>").append(newestOrder.getProductcontact()).append("</td>");
        htmlBuilder.append("</tr>");
        htmlBuilder.append("<tr>");
        htmlBuilder.append("<td>Công khai/Riêng tư</td>");
        if (newestOrder.getIsPrivate() == 0) {
            htmlBuilder.append("<td>Công khai</td>");
        } else {
            htmlBuilder.append("<td>Riêng tư</td>");
        }
        htmlBuilder.append("</tr>");
        htmlBuilder.append("<tr>");
        htmlBuilder.append("<td>Giá tiền</td>");
        htmlBuilder.append("<td>").append(newestOrder.getProductprice()).append("</td>");
        htmlBuilder.append("</tr>");
        htmlBuilder.append("<tr>");
        htmlBuilder.append("<td>Bên chịu phí</td>");
        if (newestOrder.isFeePayer() == false) {
            htmlBuilder.append("<td>Bên bán</td>");
        } else {
            htmlBuilder.append("<td>Bên mua</td>");
        }
        htmlBuilder.append("</tr>");
        htmlBuilder.append("<tr>");
        htmlBuilder.append("<td>Phí giao dịch</td>");
        htmlBuilder.append("<td>").append(newestOrder.getTransactionfee()).append("</td>");
        htmlBuilder.append("</tr>");
        htmlBuilder.append("<tr>");
        htmlBuilder.append("<td>Tổng phí đã thanh toán</td>");
        htmlBuilder.append("<td>").append(newestOrder.getTotalPrice()).append("</td>");
        htmlBuilder.append("</tr>");
        htmlBuilder.append("<tr>");
        htmlBuilder.append("<td>Loại sản phẩm</td>");
        htmlBuilder.append("<td>").append(newestOrder.getType()).append("</td>");
        htmlBuilder.append("</tr>");
        htmlBuilder.append("<tr>");
        htmlBuilder.append("<td>Thời gian tạo</td>");
        htmlBuilder.append("<td>").append(newestOrder.getCreatedAt()).append("</td>");
        htmlBuilder.append("</tr>");
        htmlBuilder.append("<tr>");
        htmlBuilder.append("<td>Cập nhật cuối</td>");
        htmlBuilder.append("<td>").append(newestOrder.getUpdatedAt()).append("</td>");
        htmlBuilder.append("</tr>");
        out.println(htmlBuilder.toString());

        //hiển thị thông tin đơn trung gian trên trang mới
//        request.setAttribute("newestOrder", newestOrder);
//        request.getRequestDispatcher("IntermediateOrderInformation.jsp").forward(request, response);
        //đánh dấu sản phẩm đó đã được mua, không hiển thị trên chợ nữa
        //dựa vào truy vấn với id của sản phẩm nào (productId) đã tồn tại ở bảng order hoặc correspond thì ko hiển thị nữa (kiểm tra ở public market)
        //=> chỉ hiển thị những bản ghi không nằm trong correspond
        //---------------tạo đơn bán của tôi--------------------------------
        //----------------thêm sản phẩm---------------------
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
