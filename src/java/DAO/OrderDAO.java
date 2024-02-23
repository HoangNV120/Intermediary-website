/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.Order;
import Model.Product;
import Model.User;
import java.sql.SQLException;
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

    public void createNewBuyOrder(User user, Product product, String benChiuPhi, String status) {
        xSql = "INSERT INTO `Order` (`oId`, `createdBy`, `totalPrice`, `status`) VALUES (?, ?, ?, ?);"
                + "INSERT INTO `Correspond` VALUES (?, ?);";
        try {
            OrderDAO dao = new OrderDAO();
            list = dao.getAllOrder();
            int length = list.size();
            int oId = length + 1;
            
            double price = product.getPrice();
            ps = con.prepareStatement(xSql);
            ps.setInt(1, oId);
            ps.setInt(2, user.getUserId());
            if(benChiuPhi.contains("benban")){//bên bán chịu phí
                ps.setDouble(3, price); //total price 
            }
            if(benChiuPhi.contains("benmua")){//bên mua chịu phí
                ps.setDouble(3, price + (price * 0.05)); //total price + 5% phi giao dich
            }
            ps.setString(4, status);
            ps.setInt(5, oId);
            ps.setString(6, product.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    public ArrayList<Order> getSellOrder(String username, String page, int recordsPerPage) {
        int offset = (Integer.parseInt(page) - 1) * recordsPerPage;// xác định điểm bắt đầu của bản ghi tiếp theo
        //ví dụ: page hiện tại - page 1 => offset = 0 (bỏ qua 0 bản ghi đầu tiên) => hiển thị 10 bản ghi đầu ở page 1
        //       page hiện tại - page 2 => offset = 10 (bỏ qua 10 bản ghi đầu tiên) => hiển thị 10 bản ghi tiếp theo ở page 2 (tính từ bản ghi thứ 11)

        xSql = "SELECT \n"
                + "    p.transactionNo, "
                + "    pr.name, "
                + "    o.status, "
                + "    o.createdBy, "
                + "    pr.contact, "
                + "    pr.isPrivate, "
                + "    pr.price, "
                + "    pr.feePayer, "
                + "    pr.price * 0.05 AS transactionFee, "
                + "    CASE "
                + "        WHEN pr.feePayer = 0 THEN pr.price + (pr.price * 0.05) "
                + "        ELSE pr.price - (pr.price * 0.05) "
                + "    END AS totalPrice, "
                + "    CASE "
                + "        WHEN pr.feePayer = 0 THEN pr.price "
                + "        ELSE pr.price - (pr.price * 0.05) "
                + "    END AS trueReceivedMoney,"
                + "pr.type,"
                + "pr.createdAt, "
                + "pr.updatedAt "
                + "FROM "
                + "Payment p "
                + "INNER JOIN "
                + "`Order` o ON p.createdBy = o.createdBy "
                + "INNER JOIN "
                + "Correspond c ON o.oId = c.oId "
                + "INNER JOIN "
                + "Product pr ON c.pId = pr.pId "
                + "INNER JOIN "
                + "User u ON u.id = p.createdBy "
                + "where u.username = ? "
                + "LIMIT ? OFFSET ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setString(1, username);
            ps.setInt(2, recordsPerPage);
            ps.setInt(3, offset);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Order(rs.getString(1), rs.getString(2), rs.getInt(3), rs.getInt(4), rs.getString(5), rs.getInt(6), rs.getDouble(7), rs.getBoolean(8), rs.getDouble(9), rs.getDouble(10), rs.getDouble(11), rs.getString(12), rs.getTimestamp(13), rs.getTimestamp(14)));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;
    }
    
    public ArrayList<Order> getBuyOrder(String username, String page, int recordsPerPage) {
        int offset = (Integer.parseInt(page) - 1) * recordsPerPage;// xác định điểm bắt đầu của bản ghi tiếp theo
        //ví dụ: page hiện tại - page 1 => offset = 0 (bỏ qua 0 bản ghi đầu tiên) => hiển thị 10 bản ghi đầu ở page 1
        //       page hiện tại - page 2 => offset = 10 (bỏ qua 10 bản ghi đầu tiên) => hiển thị 10 bản ghi tiếp theo ở page 2 (tính từ bản ghi thứ 11)

        xSql = "SELECT \n"
                + "    p.transactionNo, "
                + "    pr.name, "
                + "    o.status, "
                + "    p.createdBy, "
                + "    pr.contact, "
                + "    pr.isPrivate, "
                + "    pr.price, "
                + "    pr.feePayer, "
                + "    pr.price * 0.05 AS transactionFee, "
                + "    CASE "
                + "        WHEN pr.feePayer = 0 THEN pr.price + (pr.price * 0.05) "
                + "        ELSE pr.price - (pr.price * 0.05) "
                + "    END AS totalPrice, "
                + "pr.type,"
                + "pr.createdAt, "
                + "pr.updatedAt "
                + "FROM "
                + "Payment p "
                + "INNER JOIN "
                + "`Order` o ON p.createdBy = o.createdBy "
                + "INNER JOIN "
                + "Correspond c ON o.oId = c.oId "
                + "INNER JOIN "
                + "Product pr ON c.pId = pr.pId "
                + "INNER JOIN "
                + "User u ON u.id = p.createdBy "
                + "where u.username = ? "
                + "LIMIT ? OFFSET ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setString(1, username);
            ps.setInt(2, recordsPerPage);
            ps.setInt(3, offset);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Order(rs.getString(1), rs.getString(2), rs.getInt(3), rs.getInt(4), rs.getString(5), rs.getInt(6), rs.getDouble(7), rs.getBoolean(8), 
                        rs.getDouble(9), rs.getDouble(10), 0, rs.getString(11), rs.getTimestamp(12), rs.getTimestamp(13)));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;
    }

//    
//    public ArrayList<Order> getSellOrder(User userAccount) {
//        xSql = "SELECT p.transactionNo,pr.name ,o.status, o.createdBy, pr.contact, pr.isPrivate, pr.price, pr.feePayer,pr.type,pr.createdAt, pr.updatedAt\n"
//                + "FROM Payment p \n"
//                + "INNER JOIN `Order` o ON p.createdBy = o.createdBy\n"
//                + "INNER JOIN Correspond c ON o.oId = c.oId\n"
//                + "INNER JOIN Product pr ON c.pId = pr.pId";
//        try {
//            ps = con.prepareStatement(xSql);
//            rs = ps.executeQuery();
//            while(rs.next()){
//                String transactionNo = rs.getString(1);
//                String productName = rs.getString(2);
//                int orderStatus = rs.getInt(3);
//                int createdBy = rs.getInt(4);
//                String productContact = rs.getString(5);
//                int isPrivate = rs.getInt(6);
//                double productPrice = rs.getDouble(7);
//                boolean feePayer = rs.getBoolean(8);
//                double transactionFee = (productPrice * 5) / 100;
//                double accountBalancePayer = userAccount.getWallet();
//                if(feePayer == false){//bên bán chịu phí
//                    //trừ tiền 5% sản phẩm của bên bán
//                    accountBalancePayer = accountBalancePayer - transactionFee;// cộng phần tiền transactionFee vào hệ thống
//                }else{//bên mua chịu phí
//                    //trừ tiền 5% sản phẩm của bên mua
//                    //lấy accountBalance
//                }
//                
//                double totalPrice = rs.getString(1);
//                double trueReceivedMoney = rs.getString(1);
//                String productType = rs.getString(9);
//                Timestamp createdAt = rs.getTimestamp(10);
//                Timestamp updatedAt = rs.getTimestamp(11);
//                list.add(new Order(transactionNo, productName, orderStatus, createdBy, productContact, isPrivate, productPrice, feePayer, transactionFee, totalPrice, trueReceivedMoney, productType, createdAt, updatedAt));
//            }
//        } catch (SQLException e) {
//            System.out.println(e);
//        }
//        return list;
//    }
    public static void main(String[] args) {
        OrderDAO dao = new OrderDAO();
//        ArrayList<Order> orderList = dao.getSellOrder("user1", "1", 1);
        ArrayList<Order> orderList = dao.getBuyOrder("user1", "1", 10);
//        ArrayList<Order> orderList = dao.getAllOrder();
        System.out.println(orderList.size());
        for (Order order : orderList) {
            System.out.println(order);
        }

    }
}
