/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.Order;
import Model.Product;
import Model.User;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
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
                list.add(new Order(rs.getString(1), rs.getInt(2), rs.getDouble(3), rs.getDouble(4), rs.getInt(5), rs.getInt(6), rs.getTimestamp(7), rs.getTimestamp(8)));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;
    }

    public void updateOrderStatusByID(String oId, int newStatus, String productId) {
        xSql = "update `Order` set `Order`.status = ? where `Order`.id = ? LIMIT 1";
        try {
            ps = con.prepareStatement(xSql);
            ps.setInt(1, newStatus);
            ps.setString(2, oId);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);
        }
        if (newStatus == 3) {//Trạng thái đơn hàng hoàn tất => Cập nhật isPurchased của product từ 0(false - chưa ai mua) => 1(true - đã có người mua) 
            xSql = "update `Product` set `Product`.isPurchased = true where `Product`.id = ? LIMIT 1";
            try {
                ps = con.prepareStatement(xSql);
                ps.setString(1, productId);
                ps.executeUpdate();
            } catch (SQLException e) {
                System.out.println(e);
            }
        }
    }

    public void updateOrderStatusWithoutConfirm(String oId) {
        xSql = "UPDATE `Order`\n"
                + "SET status = 3\n"
                + "WHERE (status = 2 OR status = 5) AND id = ?\n"
                + "LIMIT 1";
        try {
            ps = con.prepareStatement(xSql);
            ps.setString(1, oId);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    public Order getOrderByProductId(String productId) {
        xSql = "SELECT o.*\n"
                + "FROM `Order` o\n"
                + "JOIN `Correspond` c ON o.id = c.oId\n"
                + "JOIN `Product` p ON c.pId = p.id\n"
                + "WHERE p.id = ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setString(1, productId);
            rs = ps.executeQuery();
            while (rs.next()) {
                return new Order(rs.getString(1), rs.getInt(2), rs.getDouble(3), rs.getDouble(4), rs.getInt(5), rs.getInt(6), rs.getTimestamp(7), rs.getTimestamp(8));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return null;
    }

    public void deleteAnRecordOfOrderByOrderId(String orderId) {
        xSql = "DELETE FROM Order WHERE id = ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setString(1, orderId);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

//    //Tạo đơn mua mới -- cần sửa (có sự thay đổi trong database)
//    public void createNewBuyOrder(User user, Product product, double totalPriceBuyer, double sellerReceivedTrueMoney, String benChiuPhi, int transactionStatus) {
//        xSql = "INSERT INTO `Order` (`id`, `createdBy`, `totalPrice`, `sellerReceivedTrueMoney`, `status`) VALUES (?, ?, ?, ?, ?)";
//
//        try {
//            con.setAutoCommit(false); // Bắt đầu một giao dịch
//
//            // Kiểm tra trạng thái của sản phẩm
//            boolean isProductAlreadyProcessed = checkIfProductProcessed(product.getId());
//
//            if (!isProductAlreadyProcessed) {
//                // Nếu sản phẩm chưa được xử lý, tiếp tục thêm bản ghi
//                OrderDAO dao = new OrderDAO();
//                list = dao.getAllOrder();
//                int length = list.size();
//                int oId = length + 1;
//                System.out.println("length trong orderDAO: " + length);
//                System.out.println("oId trong orderDAO: " + oId);
//                ps = con.prepareStatement(xSql);
//                ps.setInt(1, oId);
//                ps.setInt(2, user.getUserId());
//                ps.setDouble(3, totalPriceBuyer);
////                ps.setDouble(4, totalPrice - product.getFeeOnSuccess());
//                ps.setDouble(4, sellerReceivedTrueMoney);
//                ps.setInt(5, transactionStatus);
//                ps.executeUpdate();
//
//                // Kiểm tra xem Bản ghi Tương ứng đã Tồn tại chưa
//                xSql = "SELECT * FROM `Correspond` WHERE `oId` = ? AND `pId` = ?";
//                ps = con.prepareStatement(xSql);
//                ps.setInt(1, oId);
//                ps.setInt(2, Integer.valueOf(product.getId()));
//                ResultSet correspondResult = ps.executeQuery();
//
//                if (!correspondResult.next()) { // Nếu không có bản ghi tương ứng tồn tại
//                    // Chèn vào Correspond
//                    xSql = "INSERT INTO `Correspond` VALUES (?, ?)";
//                    ps = con.prepareStatement(xSql);
//                    ps.setInt(1, oId);
//                    ps.setInt(2, Integer.valueOf(product.getId()));
//                    ps.executeUpdate();
//
//                    // Chèn vào Payment
//                    xSql = "INSERT INTO `Payment` (`transactionNo`, `amount`, `type`, `detail`, `status`, `createdBy`) VALUES (?, ?, ?, ?, ?, ?)";
//                    ps = con.prepareStatement(xSql);
//                    ps.setDouble(1, totalPriceBuyer); //trừ số tiền này trong wallet của người mua
//                    ps.setBoolean(2, false);
//                    ps.setString(3, "Thu phí tạo yêu cầu đơn trung gian số " + oId);
//                    ps.setInt(4, 1);
//                    ps.setInt(5, user.getUserId());
//                    ps.executeUpdate();
//                }
//
//                con.commit(); // Hoàn thành giao dịch
//            } else {
//                System.out.println("Sản phẩm đã được xử lý trước đó. Không thể thêm bản ghi mới.");
//            }
//
//            con.setAutoCommit(true); // Thiết lập lại chế độ tự động commit
//        } catch (SQLException e) {
//            try {
//                con.rollback(); // Quay lại trạng thái trước đó nếu có lỗi
//                con.setAutoCommit(true); // Thiết lập lại chế độ tự động commit
//            } catch (SQLException rollbackException) {
//                System.out.println("Lỗi transaction rollback:" + rollbackException);
//            }
//            System.out.println(e);
//        }
//    }
    
    //    //Tạo đơn mua mới -- cần sửa (có sự thay đổi trong database)
    public void createNewBuyOrder(User user, Product product, double totalPriceBuyer, double sellerReceivedTrueMoney, String benChiuPhi, int transactionStatus) {
        xSql = "INSERT INTO `Order` (`id`, `createdBy`, `totalPrice`, `sellerReceivedTrueMoney`, `status`) VALUES (?, ?, ?, ?, ?)";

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
                System.out.println("length: " + length);
                System.out.println("oId: " + oId);
                ps = con.prepareStatement(xSql);
                ps.setString(1, String.valueOf(oId));
                ps.setInt(2, user.getUserId());
                ps.setDouble(3, totalPriceBuyer);
//                ps.setDouble(4, totalPrice - product.getFeeOnSuccess());
                ps.setDouble(4, sellerReceivedTrueMoney);
                ps.setInt(5, transactionStatus);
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

                    // Chèn vào Transaction
                    xSql = "INSERT INTO `Transaction` (`amount`, `type`, `detail`, `status`, `createdBy`) VALUES (?, ?, ?, ?, ?)";
                    ps = con.prepareStatement(xSql);
                    ps.setDouble(1, totalPriceBuyer); //trừ số tiền này trong wallet của người mua
                    ps.setBoolean(2, false);
                    ps.setString(3, "Thu phí tạo yêu cầu đơn trung gian số " + oId);
                    ps.setInt(4, 1);
                    ps.setInt(5, user.getUserId());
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
                System.out.println("Lỗi transaction rollback:" + rollbackException);
            }
            System.out.println(e);
        }
    }
    

// Hàm kiểm tra xem sản phẩm đã được xử lý chưa
    public boolean checkIfProductProcessed(String productId) throws SQLException {
        String checkSql = "SELECT COUNT(*) AS count FROM `Correspond` WHERE `pId` = ?";
        PreparedStatement checkPs = con.prepareStatement(checkSql);
        checkPs.setString(1, productId);
        ResultSet checkResult = checkPs.executeQuery();

        if (checkResult.next()) {
            int count = checkResult.getInt("count");
            return count > 0;
        } else {
            return false;
        }
    }

    //Hiển thị trên đơn bán của tôi //-----------------assigned for NghiaTT--------------------
//    public ArrayList<Order> getSellOrder(User user, String page, int recordsPerPage) {
//        int offset = (Integer.parseInt(page) - 1) * recordsPerPage;// xác định điểm bắt đầu của bản ghi tiếp theo
//        //ví dụ: page hiện tại - page 1 => offset = 0 (bỏ qua 0 bản ghi đầu tiên) => hiển thị 10 bản ghi đầu ở page 1
//        //       page hiện tại - page 2 => offset = 10 (bỏ qua 10 bản ghi đầu tiên) => hiển thị 10 bản ghi tiếp theo ở page 2 (tính từ bản ghi thứ 11)
//
//        xSql = "SELECT \n"
//                + "                   `order`.id, -- mã trung gian \n"
//                + "                   product.name, -- chủ đề trung gian\n"
//                + "                   `order`.status, -- trạng thái đơn hàng: 1 - sẵn sàng giao dịch, 2 - đang chờ xác nhận từ người mua, 3 - hoàn tất\n"
//                + "				`order`.createdBy, -- người mua - tạo đơn mua hàng\n"
//                + "                   product.contact, -- phương thức liên hệ\n"
//                + "				product.isPrivate, -- công khai riêgn tư\n"
//                + "                   product.hiddenField, -- nội dung ẩn \n"
//                + "                   product.price, -- giá sản phẩm\n"
//                + "                    product.feePayer, -- bên chịu phí: do người bán lựa chọn khi tạo sản phẩm\n"
//                + "                    product.price * 0.05 AS transactionFee, -- phí giao dịch: 5% tiền của sản phẩm\n"
//                + "                  CASE \n"
//                + "                       WHEN product.feePayer = 0 THEN product.price + (product.price * 0.05) \n"
//                + "                        ELSE product.price - (product.price * 0.05) \n"
//                + "                   END AS totalPrice,  -- tổng phí thu người mua\n"
//                + "                   CASE \n"
//                + "                        WHEN product.feePayer = 0 THEN product.price \n"
//                + "                        ELSE product.price - (product.price * 0.05) \n"
//                + "                    END AS trueReceivedMoney, -- tiền seller thực nhận\n"
//                + "                product.type, -- loại sản phẩm\n"
//                + "                `order`.createdAt, -- tạo lúc\n"
//                + "                `order`.updatedAt  -- cập nhật cuối lúc\n"
//                + "               FROM \n"
//                + "					Product product\n"
//                + "				JOIN \n"
//                + "					`Order` ON product.id = `order`.id\n"
//                + "				JOIN \n"
//                + "					`User` u ON product.createdBy = u.id\n"
//                + "				WHERE \n"
//                + "					u.id = ?\n"
//                + "LIMIT ? OFFSET ?";
//        try {
//            ps = con.prepareStatement(xSql);
//            ps.setInt(1, user.getUserId());
//            ps.setInt(2, recordsPerPage);
//            ps.setInt(3, offset);
//            rs = ps.executeQuery();
//            while (rs.next()) {
//                list.add(new Order(rs.getString(1), rs.getString(2), rs.getInt(3), rs.getInt(4), rs.getString(5), rs.getInt(6), rs.getString(7), rs.getDouble(8), rs.getBoolean(9),
//                        rs.getDouble(10), rs.getDouble(11), rs.getDouble(12), rs.getString(13), rs.getTimestamp(14), rs.getTimestamp(15)));
//            }
//        } catch (SQLException e) {
//            System.out.println(e);
//        }
//        return list;
//    }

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
//                list.add(new Order(rs.getString(1), rs.getString(2), rs.getInt(3), rs.getInt(4), rs.getString(5), rs.getInt(6), rs.getString(7), rs.getDouble(8), rs.getBoolean(9),
//                        rs.getDouble(10), rs.getDouble(11), rs.getDouble(12), rs.getString(13), rs.getTimestamp(14), rs.getTimestamp(15)));
                                list.add(new Order(rs.getString(1), rs.getString(2), rs.getString(3), rs.getDouble(4), rs.getInt(5), rs.getInt(6), rs.getString(7), rs.getInt(8), rs.getDouble(9), rs.getBoolean(10), rs.getDouble(11), rs.getDouble(12), rs.getString(13), rs.getTimestamp(14), rs.getTimestamp(15)));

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
                + "       o.id, \n"
                + "      product.name,\n"
                + "           product.hiddenField,\n"
                + "         o.sellerReceivedTrueMoney,\n"
                + "         o.status,\n"
                + "         product.createdBy,\n"
                + "           product.contact,\n"
                + "          product.isPrivate,\n"
                + "           product.price,\n"
                + "          product.feePayer,\n"
                + "          product.price * 0.05 AS transactionFee,\n"
                + "           CASE \n"
                + "            WHEN product.feePayer = 0 THEN product.price\n"
                + "           ELSE product.price + (product.price * 0.05) \n"
                + "         END AS totalPrice,\n"
                + "           product.type,\n"
                + "            o.createdAt,\n"
                + "        o.updatedAt\n"
                + "       FROM \n"
                + "          `Order` o\n"
                + "      JOIN \n"
                + "          `Correspond` c ON o.id = c.oId\n"
                + "      JOIN \n"
                + "       `Product` product ON c.pId = product.id\n"
                + "       JOIN \n"
                + "          `User` u ON o.createdBy = u.id\n"
                + "       WHERE  u.username = ?\n"
                + "       ORDER BY\n"
                + "           CASE WHEN o.status <> 3 THEN 0 ELSE 1 END,\n"
                + "          o.updatedAt DESC\n"
                + "LIMIT ? OFFSET ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setString(1, user.getUserName());
            ps.setInt(2, recordsPerPage);
            ps.setInt(3, offset);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Order(rs.getString(1), rs.getString(2), rs.getString(3), rs.getDouble(4), rs.getInt(5), rs.getInt(6), rs.getString(7), rs.getInt(8), rs.getDouble(9), rs.getBoolean(10), rs.getDouble(11), rs.getDouble(12), rs.getString(13), rs.getTimestamp(14), rs.getTimestamp(15)));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;
    }

    //Lấy đơn mới nhất vừa được buyer tạo
    public Order getRecentlyBuyOrder(Product product, double totalPrice) {
        // Assuming createNewBuyOrder function adds records to Order, Correspond, etc.
        // Retrieve information for the recently purchased product
        xSql = "SELECT `order`.id, product.name, product.hiddenField, `order`.sellerReceivedTrueMoney,`order`.status,\n"
                + "    product.createdBy, product.contact, product.isPrivate, product.price,\n"
                + "                 product.feePayer, product.price * 0.05 AS transactionFee, \n"
                + "                        ? AS totalPrice,\n"
                + "                             product.type, `order`.createdAt, `order`.updatedAt\n"
                + "                         FROM Product \n"
                + "                            JOIN `Correspond` correspond ON product.id = correspond.pid\n"
                + "JOIN `Order` ON correspond.oId = `order`.id \n"
                + "                       WHERE product.id = ?";

        try {
            ps = con.prepareStatement(xSql);
            ps.setDouble(1, totalPrice);
            ps.setString(2, product.getId());  // Use the correct method to set the product ID
            rs = ps.executeQuery();
            while (rs.next()) {
                return new Order(rs.getString(1), rs.getString(2), rs.getString(3), rs.getDouble(4), rs.getInt(5), rs.getInt(6), rs.getString(7), rs.getInt(8), rs.getDouble(9), rs.getBoolean(10), rs.getDouble(11), rs.getDouble(12), rs.getString(13), rs.getTimestamp(14), rs.getTimestamp(15));
            }
        } catch (SQLException e) {
            System.out.println("Lỗi ở phương thức getRecentlyBuyOrder: " + e);
        }
        return null;
    }

    public static void main(String[] args) {
        OrderDAO dao = new OrderDAO();
//        ArrayList<Order> orderList = dao.getSellOrder("user1", "1", 1);
        UserDAO userdao = new UserDAO();
        User user = userdao.getUserbyId(2);
        ProductDAO pddao = new ProductDAO();
//        Product pd = pddao.getProductInformation(10);
//        Order newestOrder = dao.getLastestBuyOrder(pd);
////        ArrayList<Order> orderList = dao.getAllOrder();
//        System.out.println("Đơn mới nhất: \n" + newestOrder);
//        ArrayList<Order> orderList = dao.getSellOrder(user, "1", 1);
//        ArrayList<Order> orderList = dao.getBuyOrder(user, "1", 100);
        ArrayList<Order> orderList = dao.getAllOrder();
//        for (Order order : orderList) {
//            System.out.println(order);
//        }
//        System.out.println(orderList.size());
//        Order o = dao.getBuyOrder("1");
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
