/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controller;

import DAO.CorrespondDAO;
import DAO.OrderDAO;
import DAO.TransactionDAO;
import DAO.ProductDAO;
import DAO.UserDAO;
import Model.Order;
import Model.OrderQueueSingletonBuyer;
import Model.OrderQueueSingletonSeller;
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
import java.sql.SQLException;
import java.time.Duration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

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
        HttpSession session = request.getSession();
        String productId = request.getParameter("productId");
        String benChiuPhi = request.getParameter("benChiuPhi");
        String totalPriceBuyer = request.getParameter("totalPriceBuyer");
        String sellerReceivedTrueMoney = request.getParameter("sellerReceivedTrueMoney");
        double totalNeededPriceBuyer = Double.parseDouble(totalPriceBuyer);
        double sellerTrueMoney = Double.parseDouble(sellerReceivedTrueMoney);
        User userAccountBuyer = (User) session.getAttribute("account");
        System.out.println("Tiền người bán thực nhận:" + sellerTrueMoney);
        UserDAO userdao = new UserDAO();
        OrderDAO orderDao = new OrderDAO();
//        ProductDAO pdDao = new ProductDAO();

//        User userAccountSeller = (User) session.getAttribute("account");
        //--------------tạo đơn mua của tôi-------------------------
        ProductDAO pddao = new ProductDAO();
        Product product = pddao.getProductInformation(productId);//lấy thông tin sản phẩm

        //duyệt qua danh sách sản phẩm của user (nếu đơn mua hiện tại có trùng với product của họ thì không cho phép)
        ArrayList<Product> pdListByUsername = pddao.getAllProductByUserName(userAccountBuyer.getUserName());
        for (Product pd : pdListByUsername) {
            if (pd.getId() == productId) {
                //   Copy link kết quả đơn hàng của user1 (với người bán là user2) sang phiên đăng nhập của user2 
                //=>   Không cho phép user2 mua sản phẩm của chính mình
                StringBuilder htmlBuilder = new StringBuilder();
                //trả về trang public market khi số dư không đủ (hiển thị modal và option chuyển hướng tới nạp tiền)
                System.out.println("Không thể mua sản phẩm của chính mình.");
//                        if (productFilter == "true") {
//                            htmlBuilder.append("PublicMarketFilter.jsp?notenoughpid=").append(product.getId());
//                        } else {
                htmlBuilder.append("PublicMarket.jsp?myProduct=true&pId=").append(product.getId());
//                        }
                out.println(htmlBuilder.toString());
            }
        }
        Product p = getProductCreateByName(product);//dựa vào thông tin sản phẩm đã có, lấy thông tin user dựa trên trường product.createdBy
        String sellerUserName = p.getUser().getUserName();//lấy tên người bán
        userdao.updateUserWallet(totalPriceBuyer, totalNeededPriceBuyer);
        User sellerInfor = userdao.getUserByUsername(sellerUserName);//lấy thông tin người bán dựa vào tên

        //lấy dữ liệu wallet từ database // bỏ
        //lấy dựa vào token riêng
        double accountBalanceBuyer = userdao.getUserWalletByUsername(userAccountBuyer.getUserName());
//        = userAccountBuyer.getWallet();

//                        User newUserAccount = userdao.getUserbyId(userAccountBuyer.getUserId());//lấy dữ liệu user với accountBalance mới
//                        session.setAttribute("account", newUserAccount);//cập nhật lại user với thông tin mới nhất trên session (bao gồm cả accountbalance)
//                        UserTokenMap userTokenMap = new UserTokenMap();
//                        UserWalletMap userWalletMap = new UserWalletMap();
//                        //lấy token của user đang đăng nhập
//                        String jwt = (String) session.getAttribute("jwt");
//                        //Từ token xác minh user (username)
//                        String usernameLogged = userTokenMap.getUsernameByToken(jwt);//phân biệt người đăng nhập hiện tại với token riêng
//                        User userRecentlyLogged = userdao.getUserByUsername(usernameLogged);
////                        HashMap<String, Double> walletMap = userWalletMap.getUserWalletMap(userRecentlyLogged);//chứa key-value là username và account balance
//
//                        userWalletMap.updateUserWalletMapByUsername(userRecentlyLogged.getUserName(), newBalance);
        Queue q = new LinkedList();
        try {
            boolean isProductAlreadyProcessed = orderDao.checkIfProductProcessed(product.getId());
            if (!isProductAlreadyProcessed) {//nếu productId trong đơn hàng chưa từng được xử lý (chưa từng được mua)
                //mặc định là ở trạng thái sẵn sàng giao dịch (1) (sau khi sản phẩm được đăng lên)
                int status = 2; //Đã thanh toán, "Chờ xác nhận" từ phía người mua
                orderDao.createNewBuyOrder(userAccountBuyer, product, totalNeededPriceBuyer, sellerTrueMoney, benChiuPhi, status);//sau khi ấn "Mua" => Tạo bản ghi mới vào order, correspond, transaction

                Order recentlyOrder = orderDao.getRecentlyBuyOrder(product, totalNeededPriceBuyer);
                q.add(recentlyOrder);
                while (!q.isEmpty()) {
                    Order order = (Order) q.poll();//lấy order từ queue ra để xử lý lần lượt

                    if (accountBalanceBuyer >= order.getTotalPrice()) { //số dư người mua đủ để thanh toán

                        session.setAttribute("orderStatus", "2");
                        //cập nhật trạng thái của sản phẩm: isPurchased - true (đã được mua và không hiển thị ở publicmarket), updateable - false (người bán không thể cập nhật sản phẩm)
                        pddao.updateProductAfterBought(productId);

                        //trừ tiền của accountBalance của người mua
                        //buộc phải dùng queue duy nhất để trừ dồn các phần tiền từ nhiều đơn mua của buyer khi họ mua 1 lúc nhiều đơn
                        //logic xử lý tương tự như cộng tiền cho seller
                        OrderQueueSingletonBuyer orderQueueSingletonBuyer = OrderQueueSingletonBuyer.getInstance();
//                        System.out.println("Kich hoat xu ly cong viec duoc schedule sau 1 giay");
//
//                        ScheduledExecutorService schedulerForBuyProduct = Executors.newScheduledThreadPool(1);
//
//                        // Lấy thời điểm hiện tại
//                        Instant nowFromCreatedOrder = Instant.now();
//
//                        // Tính thời điểm kích hoạt công việc sau 1 giây
//                        Instant activationTime = nowFromCreatedOrder.plus(1, ChronoUnit.SECONDS);
//
//                        // Tính khoảng thời gian giữa hiện tại và thời điểm kích hoạt
//                        long initialDelay = Duration.between(nowFromCreatedOrder, activationTime).toMillis();

                        // Tạo và kích hoạt công việc sau khoảng thời gian cố định
//                        schedulerForBuyProduct.schedule(() -> {
//                            try {
                        // Lấy danh sách các đơn hàng từ queue
                        // Trừ tiền của accountBalance của người mua
                        double totalPriceForBuyer = order.getTotalPrice();
                        orderQueueSingletonBuyer.addOrder(userAccountBuyer.getUserName(), order);

                        double finalResultWalletBuyer = accountBalanceBuyer - totalPriceForBuyer;
                        

//                        Queue<Order> orderQueueBuyer = orderQueueSingletonBuyer.getOrderQueue();

                        //cần check xem đơn cộng dồn có totalprice chênh lệch với accountBalanceBuyer như nào
                        //accountBalance - getTotalPriceWhenUserBuyManyOrderAtOneTime >= 0 : Valid
                        //accountBalance - getTotalPriceWhenUserBuyManyOrderAtOneTime <0 : Invalid => Không cho phép thêm đơn mua
//                        double finalResultWalletBuyer = 0;
                        if (finalResultWalletBuyer >= 0 && accountBalanceBuyer >= 0) {
//                            orderQueueBuyer.add(order);
//                            while (!orderQueueBuyer.isEmpty()) {//duyệt qua queue của các order chưa được xác nhận
//                                Order orderBuyerCreated = orderQueueBuyer.poll();
//                                double totalBuyerPaid = orderBuyerCreated.getTotalPrice();//lấy ra tổng tiền cần thanh toán của từng đơn
//                                //cộng dồn số tiền 
//                                orderQueueSingletonBuyer.setTotalPriceWhenUserBuyManyOrderAtOneTime(totalBuyerPaid); //ban đầu là 0 => cập nhật và cộng dồn vào khi buyer mua nhiều sản phẩm
//                            }
//                            finalResultWalletBuyer = accountBalanceBuyer - orderQueueSingletonBuyer.getTotalPriceWhenUserBuyManyOrderAtOneTime();
                            userdao.updateUserWalletById(userAccountBuyer, finalResultWalletBuyer);
                        } else {
                            //nếu số dư không đủ => xoá bản ghi mới thêm (ở các bảng order -> correspond -> transaction)
//                        User newUserAccount = userdao.getUserbyId(userAccountBuyer.getUserId());//lấy dữ liệu user với accountBalance mới
//                        session.setAttribute("account", newUserAccount);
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
                        //Trừ tiền người mua: balance - tổng tiền đã cộng dồn từ nhiều lần tạo đơn mua hàng (nếu có)
//                                if(finalResultWalletBuyer >= 0){

//                                }else{
//                                    //hiển thị thông báo số dư không đủ để mua
//                                }
//                                    
//                                }
                        // Đóng scheduler sau khi công việc được thực hiện
//                                schedulerForBuyProduct.shutdown();
//                                System.out.println("cong viec da duoc thuc hien (1 seconds later)");
//                            } catch (Exception e) {
//                                System.out.println(e);
//                            }
//                        }, initialDelay, TimeUnit.MILLISECONDS);
                        //cập nhật lại total - biến "getTotalPriceWhenUserConfirmedForBuyer" về 0
                        orderQueueSingletonBuyer.resetTotalPriceForBuyer(userAccountBuyer.getUserName());

                        //Đặt thời gian exprise là 3 ngày sau khi tạo đơn
                        //Nếu user không xác nhận đơn thành công (status của đơn mua vẫn là trạng thái 2: bên mua kiểm tra đơn hàng
                        // hoặc trạng thái vẫn là 5: bên bán xác định đơn hàng đúng)
                        // thì tự động chuyển thành trạng thái 3: hoàn tất giao dịch
                        String orderStatus = (String) session.getAttribute("orderStatus");
                        OrderQueueSingletonSeller orderQueueSingletonSeller = OrderQueueSingletonSeller.getInstance();
//                        orderQueueSingleton.getInstancetotalPriceWhenUserConfirmedForSellerInstance();
                        if ("2".equals(orderStatus)) {//và chưa cập nhật trạng thái "hoàn tất" trong vòng 1 ngày kể từ thời điểm tạo đơn hàng
                            System.out.println("Kich hoat xu ly cong viec duoc schedule sau 1 phut");

                            ScheduledExecutorService schedulerForConfirmStatus = Executors.newScheduledThreadPool(1);

                            // Lấy thời điểm hiện tại
                            Instant nowFromCreated = Instant.now();

                            // Tính thời điểm kích hoạt công việc sau 1 phút
                            Instant activationTimeFromCreated = nowFromCreated.plus(60, ChronoUnit.SECONDS);

                            // Tính khoảng thời gian giữa hiện tại và thời điểm kích hoạt
                            long initialDelayTime = Duration.between(nowFromCreated, activationTimeFromCreated).toMillis();

                            // Tạo và kích hoạt công việc sau khoảng thời gian cố định
                            schedulerForConfirmStatus.schedule(() -> {
                                try {

                                    orderDao.updateOrderStatusWithoutConfirm(order.getId());

                                    // Lấy danh sách các đơn hàng từ queue của người bán cụ thể
                                    Queue<Order> orderQueueSeller = orderQueueSingletonSeller.getSellerOrderQueue(sellerUserName);
                                    orderQueueSeller.add(order);

                                    // Duyệt qua queue của các order chưa được xác nhận để cộng dồn số tiền
                                    while (!orderQueueSeller.isEmpty()) {
                                        Order orderUnconfirmed = orderQueueSeller.poll();
                                        double truemoneysellergot = orderUnconfirmed.getSellerReceivedTrueMoney();
                                        // Cộng dồn số tiền cho người bán cụ thể
                                        orderQueueSingletonSeller.setSellerTotalPrice(sellerUserName, truemoneysellergot);
                                    }

                                    // Thực hiện phần cộng tiền cho người bán chỉ sau khi người mua xác nhận đơn hàng thành công - status: 3
                                    double accountBalanceSeller = sellerInfor.getWallet();
                                    userdao.updateUserWallet(sellerUserName, (accountBalanceSeller + orderQueueSingletonSeller.getSellerTotalPrice(sellerUserName)));

                                    session.setAttribute("orderStatus", "3");

                                    // Đóng scheduler sau khi công việc được thực hiện
                                    schedulerForConfirmStatus.shutdown();
                                    System.out.println("cong viec da duoc thuc hien (1 minute later)");
                                } catch (Exception e) {
                                    System.out.println(e);
                                }
                            }, initialDelayTime, TimeUnit.MILLISECONDS);
                            //cập nhật lại total - biến "getTotalPriceWhenUserConfirmedForSeller" về 0
                            orderQueueSingletonSeller.resetTotalPriceWhenUserConfirmedForSeller(sellerUserName);
                        } else if ("5".equals(orderStatus)) {
                            ScheduledExecutorService schedulerForConfirmStatus = Executors.newScheduledThreadPool(1);

                            // Lấy thời điểm hiện tại
                            Instant nowFromCreated = Instant.now();

                            // Tính thời điểm kích hoạt công việc sau 1 phút
                            Instant activationTimeFromCreated = nowFromCreated.plus(60, ChronoUnit.SECONDS);

                            // Tính khoảng thời gian giữa hiện tại và thời điểm kích hoạt
                            long initialDelayTime = Duration.between(nowFromCreated, activationTimeFromCreated).toMillis();
                            // Tạo và kích hoạt công việc sau khoảng thời gian cố định
                            schedulerForConfirmStatus.schedule(() -> {
                                try {

                                    orderDao.updateOrderStatusWithoutConfirm(order.getId());

                                    // Lấy danh sách các đơn hàng từ queue của người bán cụ thể
                                    Queue<Order> orderQueueSeller = orderQueueSingletonSeller.getSellerOrderQueue(sellerUserName);
                                    orderQueueSeller.add(order);

                                    // Duyệt qua queue của các order chưa được xác nhận để cộng dồn số tiền
                                    while (!orderQueueSeller.isEmpty()) {
                                        Order orderUnconfirmed = orderQueueSeller.poll();
                                        double truemoneysellergot = orderUnconfirmed.getSellerReceivedTrueMoney();
                                        // Cộng dồn số tiền cho người bán cụ thể
                                        orderQueueSingletonSeller.setSellerTotalPrice(sellerUserName, truemoneysellergot);
                                    }

                                    // Thực hiện phần cộng tiền cho người bán chỉ sau khi người mua xác nhận đơn hàng thành công - status: 3
                                    double accountBalanceSeller = sellerInfor.getWallet();
                                    userdao.updateUserWallet(sellerUserName, (accountBalanceSeller + orderQueueSingletonSeller.getSellerTotalPrice(sellerUserName)));

                                    session.setAttribute("orderStatus", "3");

                                    // Đóng scheduler sau khi công việc được thực hiện
                                    schedulerForConfirmStatus.shutdown();
                                    System.out.println("cong viec da duoc thuc hien (1 minute later)");
                                } catch (Exception e) {
                                    System.out.println(e);
                                }
                            }, initialDelayTime, TimeUnit.MILLISECONDS);
                            //cập nhật lại total - biến "getTotalPriceWhenUserConfirmedForSeller" về 0
                            orderQueueSingletonSeller.resetTotalPriceWhenUserConfirmedForSeller(sellerUserName);
                        }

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
                        htmlBuilder.append("<td>Loại sản phẩm</td>");
                        htmlBuilder.append("<td>").append(recentlyOrder.getType()).append("</td>");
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
                        htmlBuilder.append("<td>Phạm vi</td>");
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
                        htmlBuilder.append("<td>Phí trung gian</td>");
                        htmlBuilder.append("<td>").append(recentlyOrder.getTransactionfee()).append("</td>");
                        htmlBuilder.append("</tr>");
                        htmlBuilder.append("<tr>");
                        htmlBuilder.append("<td>Bên chịu phí trung gian</td>");
                        if (recentlyOrder.isFeePayer() == false) {
                            htmlBuilder.append("<td>Bên bán</td>");
                        } else {
                            htmlBuilder.append("<td>Bên mua</td>");
                        }
                        htmlBuilder.append("</tr>");

                        htmlBuilder.append("<tr>");
                        htmlBuilder.append("<td>Tổng tiền bên mua đã thanh toán</td>");
                        htmlBuilder.append("<td>").append(recentlyOrder.getTotalPrice()).append("</td>");
                        htmlBuilder.append("</tr>");
                        htmlBuilder.append("<tr>");
                        htmlBuilder.append("<td>Tổng tiền bên bán thực nhận</td>");
                        htmlBuilder.append("<td>").append(recentlyOrder.getSellerReceivedTrueMoney()).append("</td>");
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
                    } else {//nếu số dư không đủ => xoá bản ghi mới thêm (ở các bảng order -> correspond -> transaction)
//                        User newUserAccount = userdao.getUserbyId(userAccountBuyer.getUserId());//lấy dữ liệu user với accountBalance mới
//                        session.setAttribute("account", newUserAccount);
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
//                User newUserAccount = userdao.getUserbyId(userAccountBuyer.getUserId());//lấy dữ liệu user với accountBalance mới
//                session.setAttribute("account", newUserAccount);
                //trả về trang public market khi đơn hàng selected đã được mua và không còn (hiển thị modal)
                StringBuilder htmlBuilder = new StringBuilder();
//                if (productFilter == "true") {
//                    htmlBuilder.append("PublicMarketFilter.jsp?productProcessedId=").append(product.getId());
//                } else {
                htmlBuilder.append("PublicMarket.jsp?productProcessedId=true&pId=").append(product.getId());
//                }
                out.println(htmlBuilder.toString());
            }
        } catch (SQLException ex) {
            System.out.println(ex);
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
        processRequest(request, response);
    }

    private Product getProductCreateByName(Product product) {
        int userId = product.getCreatedBy();
        UserDAO userDAO = new UserDAO();
        User user = userDAO.getUserbyId(userId);
        product.setUser(user);
        return product;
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
