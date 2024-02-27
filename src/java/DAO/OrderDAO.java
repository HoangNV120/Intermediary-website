/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.Order;
import Model.Payment;
import Model.Product;
import Model.User;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public class OrderDAO extends MyDAO {

    ArrayList<Order> list = new ArrayList<>();

    public ArrayList<Order> getAllOrder() {
        xSql = "select * from `Order`";
        try {
            ps = con.prepareStatement(xSql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Order(rs.getString(1), rs.getInt(2), rs.getDouble(3), rs.getInt(4), rs.getTimestamp(5), rs.getTimestamp(6)));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;
    }
    
    public void deleteAnRecordOfOrderByOrderId(String orderId){
        xSql = "DELETE FROM Order WHERE oId = ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setString(1, orderId);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

//    //Tạo đơn mua mới
    public void createNewBuyOrder(User user, Product product, String benChiuPhi, int transactionStatus) {
        xSql = "INSERT INTO `Order` (`oId`, `createdBy`, `totalPrice`, `status`) VALUES (?, ?, ?, ?)";

        try {
            con.setAutoCommit(false); // Bắt đầu một giao dịch

            // Kiểm tra trạng thái của sản phẩm
            boolean isProductAlreadyProcessed = checkIfProductProcessed(product.getId());

            if (!isProductAlreadyProcessed) {
                // Nếu sản phẩm chưa được xử lý, tiếp tục thêm bản ghi
                OrderDAO dao = new OrderDAO();
                list = dao.getAllOrder();
                int length = list.size();
                int oId = length + 1;

                double price = product.getPrice();
                double transactionFee = 0.05 * price; // 5% phí giao dịch

                ps = con.prepareStatement(xSql);
                ps.setInt(1, oId);
                ps.setInt(2, user.getUserId());

                if (benChiuPhi.contains("benban")) {
                    ps.setDouble(3, price);
                }
                if (benChiuPhi.contains("benmua")) {
                    ps.setDouble(3, price + transactionFee);
                }
                ps.setInt(4, transactionStatus);
                ps.executeUpdate();

                // Kiểm tra xem Bản ghi Tương ứng đã Tồn tại chưa
                xSql = "SELECT * FROM `Correspond` WHERE `oId` = ? AND `pId` = ?";
                ps = con.prepareStatement(xSql);
                ps.setInt(1, oId);
                ps.setInt(2, Integer.valueOf(product.getId()));
                ResultSet correspondResult = ps.executeQuery();

                if (!correspondResult.next()) { // Nếu không có bản ghi tương ứng tồn tại
                    // Chèn vào Correspond
                    xSql = "INSERT INTO `Correspond` VALUES (?, ?)";
                    ps = con.prepareStatement(xSql);
                    ps.setInt(1, oId);
                    ps.setInt(2, Integer.valueOf(product.getId()));
                    ps.executeUpdate();

                    // Chèn vào Payment
                    xSql = "INSERT INTO `Payment` (`transactionNo`, `amount`, `type`, `detail`, `status`, `createdBy`) VALUES (?, ?, ?, ?, ?, ?)";
                    ps = con.prepareStatement(xSql);
                    PaymentDAO paymentdao = new PaymentDAO();
                    ArrayList<Payment> paymentList = paymentdao.getAllPayment();
                    int size = paymentList.size();
                    String transactionNo = "TXN" + String.valueOf((size + 1));
                    double paymentAmount = price + transactionFee;

                    ps.setString(1, transactionNo);
                    if (benChiuPhi.contains("benban")) {
                        ps.setDouble(2, transactionFee);
                    }
                    if (benChiuPhi.contains("benmua")) {
                        ps.setDouble(2, paymentAmount);
                    }
                    ps.setBoolean(3, false);
                    ps.setString(4, "Tạo giao dịch thành công");
                    ps.setInt(5, 1);
                    ps.setInt(6, user.getUserId());
                    ps.executeUpdate();
                }

                con.commit(); // Hoàn thành giao dịch
            } else {
                System.out.println("Sản phẩm đã được xử lý trước đó. Không thể thêm bản ghi mới.");
            }

            con.setAutoCommit(true); // Thiết lập lại chế độ tự động commit
        } catch (SQLException e) {
            try {
                con.rollback(); // Quay lại trạng thái trước đó nếu có lỗi
                con.setAutoCommit(true); // Thiết lập lại chế độ tự động commit
            } catch (SQLException rollbackException) {
                System.out.println(rollbackException);
            }
            System.out.println(e);
        }
    }

// Hàm kiểm tra xem sản phẩm đã được xử lý chưa
    private boolean checkIfProductProcessed(String productId) throws SQLException {
        String checkSql = "SELECT COUNT(*) AS count FROM `Correspond` WHERE `pId` = ?";
        PreparedStatement checkPs = con.prepareStatement(checkSql);
        checkPs.setString(1, productId);
        ResultSet checkResult = checkPs.executeQuery();

        if (checkResult.next()) {
            int count = checkResult.getInt("count");
            return count > 0;
        }

        return false;
    }

    //Hiển thị trên đơn bán của tôi
    public ArrayList<Order> getSellOrder(User user, String page, int recordsPerPage) {
        int offset = (Integer.parseInt(page) - 1) * recordsPerPage;// xác định điểm bắt đầu của bản ghi tiếp theo
        //ví dụ: page hiện tại - page 1 => offset = 0 (bỏ qua 0 bản ghi đầu tiên) => hiển thị 10 bản ghi đầu ở page 1
        //       page hiện tại - page 2 => offset = 10 (bỏ qua 10 bản ghi đầu tiên) => hiển thị 10 bản ghi tiếp theo ở page 2 (tính từ bản ghi thứ 11)

        xSql = "SELECT \n"
                + "                   `order`.oId, -- mã trung gian \n"
                + "                   product.name, -- chủ đề trung gian\n"
                + "                   `order`.status, -- trạng thái đơn hàng: 1 - sẵn sàng giao dịch, 2 - đang chờ xác nhận từ người mua, 3 - hoàn tất\n"
                + "				`order`.createdBy, -- người mua - tạo đơn mua hàng\n"
                + "                   product.contact, -- phương thức liên hệ\n"
                + "				product.isPrivate, -- công khai riêgn tư\n"
                + "                   product.hiddenField, -- nội dung ẩn \n"
                + "                   product.price, -- giá sản phẩm\n"
                + "                    product.feePayer, -- bên chịu phí: do người bán lựa chọn khi tạo sản phẩm\n"
                + "                    product.price * 0.05 AS transactionFee, -- phí giao dịch: 5% tiền của sản phẩm\n"
                + "                  CASE \n"
                + "                       WHEN product.feePayer = 0 THEN product.price + (product.price * 0.05) \n"
                + "                        ELSE product.price - (product.price * 0.05) \n"
                + "                   END AS totalPrice,  -- tổng phí thu người mua\n"
                + "                   CASE \n"
                + "                        WHEN product.feePayer = 0 THEN product.price \n"
                + "                        ELSE product.price - (product.price * 0.05) \n"
                + "                    END AS trueReceivedMoney, -- tiền thực nhận\n"
                + "                product.type, -- loại sản phẩm\n"
                + "                product.createdAt, -- tạo lúc\n"
                + "                product.updatedAt  -- cập nhật cuối lúc\n"
                + "               FROM \n"
                + "					Product product\n"
                + "				JOIN \n"
                + "					`Order` ON product.pId = `order`.oId\n"
                + "				JOIN \n"
                + "					`User` u ON product.createdBy = u.id\n"
                + "				WHERE \n"
                + "					u.id = ?\n"
                + "LIMIT ? OFFSET ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setInt(1, user.getUserId());
            ps.setInt(2, recordsPerPage);
            ps.setInt(3, offset);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Order(rs.getString(1), rs.getString(2), rs.getInt(3), rs.getInt(4), rs.getString(5), rs.getInt(6), rs.getString(7), rs.getDouble(8), rs.getBoolean(9),
                        rs.getDouble(10), rs.getDouble(11), rs.getDouble(12), rs.getString(13), rs.getTimestamp(14), rs.getTimestamp(15)));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;
    }

    //Hiển thị trên đơn mua của tôi

    public ArrayList<Order> getBuyOrder(User user, String page, int recordsPerPage) {
        int offset = (Integer.parseInt(page) - 1) * recordsPerPage;// xác định điểm bắt đầu của bản ghi tiếp theo
        //ví dụ: page hiện tại - page 1 => offset = 0 (bỏ qua 0 bản ghi đầu tiên) => hiển thị 10 bản ghi đầu ở page 1
        //       page hiện tại - page 2 => offset = 10 (bỏ qua 10 bản ghi đầu tiên) => hiển thị 10 bản ghi tiếp theo ở page 2 (tính từ bản ghi thứ 11)

        xSql = "SELECT \n"
                + "    o.oId, \n"
                + "    product.name,\n"
                + "    o.status,\n"
                + "    product.createdBy,\n"
                + "    product.contact,\n"
                + "    product.isPrivate,\n"
                + "    product.hiddenField,\n"
                + "    product.price,\n"
                + "    product.feePayer,\n"
                + "    product.price * 0.05 AS transactionFee,\n"
                + "    CASE \n"
                + "        WHEN product.feePayer = 0 THEN product.price + (product.price * 0.05) \n"
                + "        ELSE product.price - (product.price * 0.05) \n"
                + "    END AS totalPrice,\n"
                + "    product.type,\n"
                + "    product.createdAt,\n"
                + "    product.updatedAt\n"
                + "FROM \n"
                + "    `Order` o\n"
                + "JOIN \n"
                + "    `Correspond` c ON o.oId = c.oId\n"
                + "JOIN \n"
                + "    `Product` product ON c.pId = product.pId\n"
                + "JOIN \n"
                + "    `User` u ON o.createdBy = u.id\n"
                + "WHERE \n"
                + "    u.username = ? "
                + "LIMIT ? OFFSET ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setString(1, user.getUserName());
            ps.setInt(2, recordsPerPage);
            ps.setInt(3, offset);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Order(rs.getString(1), rs.getString(2), rs.getInt(3), rs.getInt(4), rs.getString(5), rs.getInt(6), rs.getString(7), rs.getDouble(8), rs.getBoolean(9),
                        rs.getDouble(10), rs.getDouble(11), 0, rs.getString(12), rs.getTimestamp(13), rs.getTimestamp(14)));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;
    }

    //Lấy đơn mới nhất vừa được buyer tạo
    public Order getLastestBuyOrder(Product product) {
        // Assuming createNewBuyOrder function adds records to Order, Correspond, etc.
        // Retrieve information for the recently purchased product
        xSql = "SELECT `order`.oId, product.name, product.hiddenField, `order`.status, \n"
                + "                product.createdBy, product.contact, product.isPrivate, product.price, \n"
                + "                product.feePayer, product.price * 0.05 AS transactionFee, \n"
                + "                CASE WHEN product.feePayer = 0 THEN product.price + (product.price * 0.05) \n"
                + "                ELSE product.price - (product.price * 0.05) END AS totalPrice, \n"
                + "                product.type, product.createdAt, product.updatedAt \n"
                + "                FROM Product \n"
                + "                JOIN `Correspond` correspond ON product.pId = correspond.pid\n"
                + "                 JOIN `Order` ON correspond.oId = `order`.oId \n"
                + "                WHERE `order`.oId = (SELECT MAX(oId) FROM `Order` WHERE `order`.oId = correspond.oId) AND product.pId = ?";

        try {
            ps = con.prepareStatement(xSql);
            ps.setString(1, product.getId());  // Use the correct method to set the product ID
            rs = ps.executeQuery();
            while (rs.next()) {
                return new Order(
                        rs.getString(1), rs.getString(2), rs.getString(3), rs.getInt(4),
                        rs.getInt(5), rs.getString(6), rs.getInt(7), rs.getDouble(8),
                        rs.getBoolean(9), rs.getDouble(10), rs.getDouble(11),
                        rs.getString(12), rs.getTimestamp(13), rs.getTimestamp(14)
                );
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return null;
    }

    public static void main(String[] args) {
        OrderDAO dao = new OrderDAO();
//        ArrayList<Order> orderList = dao.getSellOrder("user1", "1", 1);
        UserDAO userdao = new UserDAO();
        User user = userdao.getUserbyId(1);
        ProductDAO pddao = new ProductDAO();
//        Product pd = pddao.getProductInformation(10);
//        Order newestOrder = dao.getLastestBuyOrder(pd);
////        ArrayList<Order> orderList = dao.getAllOrder();
//        System.out.println("Đơn mới nhất: \n" + newestOrder);
        ArrayList<Order> orderList = dao.getSellOrder(user, "1", 1);
        for (Order order : orderList) {
            System.out.println(order);
        }
//        ProductDAO productdao = new ProductDAO();
////        ArrayList<Product> pdList = dao.getAllProduct("1", 100);
//        Product product = productdao.getProductInformation(38);
//
//        dao.createNewBuyOrder(user, product, "benmua40", 2);
//        System.out.println(orderList.size());
    }
}
