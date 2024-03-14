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
import java.sql.SQLException;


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

        //--------------tạo đơn mua của tôi-------------------------
        ProductDAO dao = new ProductDAO();
        Product product = dao.getProductInformation(productId);

        //lấy dữ liệu wallet từ database
        double accountBalance = userAccount.getWallet();

        Queue q = new LinkedList();
        try {
            boolean isProductAlreadyProcessed = orderDao.checkIfProductProcessed(product.getId());
            if (!isProductAlreadyProcessed) {//nếu productId trong đơn hàng chưa từng được xử lý (chưa từng được mua)
                //mặc định là ở trạng thái sẵn sàng giao dịch (1) (sau khi sản phẩm được đăng lên)
                int status = 2; //Đã thanh toán, "Chờ xác nhận" từ phía người mua
                orderDao.createNewBuyOrder(userAccount, product, totalNeededPrice, benChiuPhi, status);//sau khi ấn "Mua" => Tạo bản ghi mới vào order, correspond, transaction
                //trừ tiền của người bán (nếu người bán chịu phí giao dịch)

                Order recentlyOrder = orderDao.getRecentlyBuyOrder(product, totalNeededPrice);
                q.add(recentlyOrder);
                while (!q.isEmpty()) {
                    Order order = (Order) q.poll();//lấy order từ queue ra để xử lý lần lượt

                    if (accountBalance >= order.getTotalPrice()) { //số dư người mua đủ để thanh toán
                        //trừ tiền của accountBalance
                        double newBalance = accountBalance - order.getTotalPrice();
                        userdao.updateUserWalletById(userAccount, newBalance);
                        User newUserAccount = userdao.getUserbyId(userAccount.getUserId());//lấy dữ liệu user với accountBalance mới
                        session.setAttribute("account", newUserAccount);
                        System.out.println("Số dư khả dụng");
                        StringBuilder htmlBuilder = new StringBuilder();
                        htmlBuilder.append("<tr>");
                        htmlBuilder.append("<td>Mã trung gian</td>");
                        htmlBuilder.append("<td>").append(recentlyOrder.getId()).append("</td>");
                        htmlBuilder.append("</tr>");
                        htmlBuilder.append("<tr>");
                        htmlBuilder.append("<td>Chủ đề trung gian</td>");
                        htmlBuilder.append("<td>").append(recentlyOrder.getProductname()).append("</td>");
                        htmlBuilder.append("</tr>");
                        htmlBuilder.append("<tr>");
                        htmlBuilder.append("<td>Nội dung ẩn</td>");
                        htmlBuilder.append("<td>").append(recentlyOrder.getHiddenField()).append("</td>");
                        htmlBuilder.append("</tr>");
                        htmlBuilder.append("<tr>");
                        htmlBuilder.append("<td>Trạng thái</td>");
                        if (recentlyOrder.getStatus() == 1) {
                            htmlBuilder.append("<td>Sẵn sàng giao dịch</td>");
                        } else if (recentlyOrder.getStatus() == 2) {
                            htmlBuilder.append("<td>Chờ xác nhận từ người mua</td>");
                        }
                        htmlBuilder.append("</tr>");
                        htmlBuilder.append("<tr>");
                        htmlBuilder.append("<td>Người bán</td>");

                        User u = userdao.getUserbyId(recentlyOrder.getProductCreatedBy());
                        htmlBuilder.append("<td>").append(u.getUserName()).append("</td>");
                        htmlBuilder.append("</tr>");
                        htmlBuilder.append("<tr>");
                        htmlBuilder.append("<td>Phương thức liên hệ</td>");
                        htmlBuilder.append("<td>").append(recentlyOrder.getProductcontact()).append("</td>");
                        htmlBuilder.append("</tr>");
                        htmlBuilder.append("<tr>");
                        htmlBuilder.append("<td>Công khai/Riêng tư</td>");
                        if (recentlyOrder.getIsPrivate() == 0) {
                            htmlBuilder.append("<td>Công khai</td>");
                        } else {
                            htmlBuilder.append("<td>Riêng tư</td>");
                        }
                        htmlBuilder.append("</tr>");
                        htmlBuilder.append("<tr>");
                        htmlBuilder.append("<td>Giá tiền</td>");
                        htmlBuilder.append("<td>").append(recentlyOrder.getProductprice()).append("</td>");
                        htmlBuilder.append("</tr>");
                        htmlBuilder.append("<tr>");
                        htmlBuilder.append("<td>Bên chịu phí</td>");
                        if (recentlyOrder.isFeePayer() == false) {
                            htmlBuilder.append("<td>Bên bán</td>");
                        } else {
                            htmlBuilder.append("<td>Bên mua</td>");
                        }
                        htmlBuilder.append("</tr>");
                        htmlBuilder.append("<tr>");
                        htmlBuilder.append("<td>Phí giao dịch</td>");
                        htmlBuilder.append("<td>").append(recentlyOrder.getTransactionfee()).append("</td>");
                        htmlBuilder.append("</tr>");
                        htmlBuilder.append("<tr>");
                        htmlBuilder.append("<td>Tổng phí đã thanh toán</td>");
                        htmlBuilder.append("<td>").append(recentlyOrder.getTotalPrice()).append("</td>");
                        htmlBuilder.append("</tr>");
                        htmlBuilder.append("<tr>");
                        htmlBuilder.append("<td>Loại sản phẩm</td>");
                        htmlBuilder.append("<td>").append(recentlyOrder.getType()).append("</td>");
                        htmlBuilder.append("</tr>");
                        htmlBuilder.append("<tr>");
                        htmlBuilder.append("<td>Thời gian tạo</td>");
                        htmlBuilder.append("<td>").append(recentlyOrder.getCreatedAt()).append("</td>");
                        htmlBuilder.append("</tr>");
                        htmlBuilder.append("<tr>");
                        htmlBuilder.append("<td>Cập nhật cuối</td>");
                        htmlBuilder.append("<td>").append(recentlyOrder.getUpdatedAt()).append("</td>");
                        htmlBuilder.append("</tr>");
                        out.println(htmlBuilder.toString());
                        //trừ tiền người bán ....
                    } else {//nếu số dư không đủ => xoá bản ghi mới thêm (ở các bảng order -> correspond -> transaction)
                        User newUserAccount = userdao.getUserbyId(userAccount.getUserId());//lấy dữ liệu user với accountBalance mới
                        session.setAttribute("account", newUserAccount);
                        //xoá bản ghi transaction
                        TransactionDAO transactionDao = new TransactionDAO();
                        transactionDao.deleteNewestTransaction();

                        String orderId = order.getId();
                        //xoá bản ghi order
                        orderDao.deleteAnRecordOfOrderByOrderId(orderId);
                        //xoá bản ghi correspond
                        CorrespondDAO crpDao = new CorrespondDAO();
                        crpDao.deleteAnRecordOfCorrespondByOrderId(orderId);

                        StringBuilder htmlBuilder = new StringBuilder();
                        //trả về trang public market khi số dư không đủ (hiển thị modal và option chuyển hướng tới nạp tiền)
                        System.out.println("Số dư không đủ để thực hiện giao dịch");
//                        if (productFilter == "true") {
//                            htmlBuilder.append("PublicMarketFilter.jsp?notenoughpid=").append(product.getId());
//                        } else {
                            htmlBuilder.append("PublicMarket.jsp?productNotEnoughId=true&pId=").append(product.getId());
//                        }
                        out.println(htmlBuilder.toString());
                    }
                }
            } else {
                System.out.println("Đơn hàng không tồn tại.");
                User newUserAccount = userdao.getUserbyId(userAccount.getUserId());//lấy dữ liệu user với accountBalance mới
                        session.setAttribute("account", newUserAccount);
                //trả về trang public market khi đơn hàng selected đã được mua và không còn (hiển thị modal)
                StringBuilder htmlBuilder = new StringBuilder();
//                if (productFilter == "true") {
//                    htmlBuilder.append("PublicMarketFilter.jsp?productProcessedId=").append(product.getId());
//                } else {
                    htmlBuilder.append("PublicMarket.jsp?productProcessedId=true&pId=").append(product.getId());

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
