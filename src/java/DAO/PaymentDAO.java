/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.Payment;
import Model.User;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public class PaymentDAO extends MyDAO {

    ArrayList<Payment> list = new ArrayList<>();

    public ArrayList<Payment> getAllPayment() {
        xSql = "select * from `Payment`";
        try {
            ps = con.prepareStatement(xSql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Payment(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getBoolean(4), rs.getString(5), rs.getBoolean(6), rs.getTimestamp(7), rs.getTimestamp(8), rs.getInt(9)));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;
    }

    public void deleteNewestPayment() {
        xSql = "DELETE FROM Payment\n"
                + "WHERE paymentId = (\n"
                + "    SELECT * FROM (\n"
                + "        SELECT MAX(paymentId) as maxPaymentId FROM Payment\n"
                + "    ) as temp\n"
                + ");";
        try {
            ps = con.prepareStatement(xSql);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    //Tìm kiếm lịch sử giao dịch của 1 user bằng id
    public ArrayList<Payment> getUserTransactionHistoryById(int id, String page, int recordsPerPage) {
        int offset = (Integer.parseInt(page) - 1) * recordsPerPage;// xác định điểm bắt đầu của bản ghi tiếp theo
        //ví dụ: page hiện tại - page 1 => offset = 0 (bỏ qua 0 bản ghi đầu tiên) => hiển thị 10 bản ghi đầu ở page 1
        //       page hiện tại - page 2 => offset = 10 (bỏ qua 10 bản ghi đầu tiên) => hiển thị 10 bản ghi tiếp theo ở page 2 (tính từ bản ghi thứ 11)
        xSql = "SELECT Payment.paymentId, Payment.transactionNo, Payment.amount, Payment.type, Payment.detail, Payment.status, Payment.createdAt, Payment.updatedAt, Payment.createdBy FROM "
                + "`Payment` JOIN `User` ON User.id = Payment.createdBy WHERE User.id = ? "
                + "Group by Payment.paymentId, Payment.transactionNo, Payment.amount, Payment.type, Payment.detail, Payment.status, Payment.createdAt, Payment.updatedAt, Payment.createdBy "
                + "LIMIT ? OFFSET ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setInt(1, id);
            ps.setInt(2, recordsPerPage);
            ps.setInt(3, offset);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Payment(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getBoolean(4), rs.getString(5), rs.getBoolean(6), rs.getTimestamp(7), rs.getTimestamp(8), rs.getInt(9)));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;
    }

    //Tìm kiếm lịch sử giao dịch của 1 user bằng loại sản phẩm (type of product)
    public ArrayList<Payment> getUserTransactionHistoryByTypeOfProduct(String productType, String page, int recordsPerPage, User account) {
        int offset = (Integer.parseInt(page) - 1) * recordsPerPage;// xác định điểm bắt đầu của bản ghi tiếp theo
        //ví dụ: page hiện tại - page 1 => offset = 0 (bỏ qua 0 bản ghi đầu tiên) => hiển thị 10 bản ghi đầu ở page 1
        //       page hiện tại - page 2 => offset = 10 (bỏ qua 10 bản ghi đầu tiên) => hiển thị 10 bản ghi tiếp theo ở page 2 (tính từ bản ghi thứ 11)

        if (account.getRole() == 1) {//admin
            xSql = "SELECT Payment.paymentId, Payment.transactionNo, Payment.amount, Payment.type, Payment.detail, Payment.status, Payment.createdAt, Payment.updatedAt, Payment.createdBy FROM "
                    + "`Payment` JOIN `User` ON User.id = Payment.createdBy "
                    + "JOIN `Product` ON User.id = Product.createdBy WHERE Product.type = ?"
                    + "Group by Payment.paymentId, Payment.transactionNo, Payment.amount, Payment.type, Payment.detail, Payment.status, Payment.createdAt, Payment.updatedAt, Payment.createdBy "
                    + "LIMIT ? OFFSET ?";
            try {
                ps = con.prepareStatement(xSql);
                ps.setString(1, productType);
                ps.setInt(2, recordsPerPage);
                ps.setInt(3, offset);
                rs = ps.executeQuery();
                while (rs.next()) {
                    list.add(new Payment(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getBoolean(4), rs.getString(5), rs.getBoolean(6), rs.getTimestamp(7), rs.getTimestamp(8), rs.getInt(9)));
                }
            } catch (SQLException e) {
                System.out.println(e);
            }
        }
        if (account.getRole() == 0) {//user
            xSql = "SELECT Payment.paymentId, Payment.transactionNo, Payment.amount, Payment.type, Payment.detail, Payment.status, Payment.createdAt, Payment.updatedAt, Payment.createdBy FROM "
                    + "`Payment` JOIN `User` ON User.id = Payment.createdBy "
                    + "JOIN `Product` ON User.id = Product.createdBy WHERE Product.type = ? and User.id = ? "
                    + "Group by Payment.paymentId, Payment.transactionNo, Payment.amount, Payment.type, Payment.detail, Payment.status, Payment.createdAt, Payment.updatedAt, Payment.createdBy "
                    + "LIMIT ? OFFSET ?";
            try {
                ps = con.prepareStatement(xSql);
                ps.setString(1, productType);
                ps.setInt(2, account.getUserId());
                ps.setInt(3, recordsPerPage);
                ps.setInt(4, offset);
                rs = ps.executeQuery();
                while (rs.next()) {
                    list.add(new Payment(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getBoolean(4), rs.getString(5), rs.getBoolean(6), rs.getTimestamp(7), rs.getTimestamp(8), rs.getInt(9)));
                }
            } catch (SQLException e) {
                System.out.println(e);
            }
        }
        return list;
    }

    //Tìm kiếm lịch sử giao dịch của 1 user bằng tên sản phẩm (name of product)
    public ArrayList<Payment> getUserTransactionHistoryByNameOfProduct(String productName, String page, int recordsPerPage, User account) {
        int offset = (Integer.parseInt(page) - 1) * recordsPerPage;// xác định điểm bắt đầu của bản ghi tiếp theo
        //ví dụ: page hiện tại - page 1 => offset = 0 (bỏ qua 0 bản ghi đầu tiên) => hiển thị 10 bản ghi đầu ở page 1
        //       page hiện tại - page 2 => offset = 10 (bỏ qua 10 bản ghi đầu tiên) => hiển thị 10 bản ghi tiếp theo ở page 2 (tính từ bản ghi thứ 11)

        if (account.getRole() == 1) {
            xSql = "SELECT Payment.paymentId, Payment.transactionNo, Payment.amount, Payment.type, Payment.detail, Payment.status, Payment.createdAt, Payment.updatedAt, Payment.createdBy FROM "
                    + "`Payment` JOIN `User` ON User.id = Payment.createdBy "
                    + "JOIN `Product` ON User.id = Product.createdBy WHERE Product.name LIKE ? "
                    + "Group by Payment.paymentId, Payment.transactionNo, Payment.amount, Payment.type, Payment.detail, Payment.status, Payment.createdAt, Payment.updatedAt, Payment.createdBy "
                    + "LIMIT ? OFFSET ?";
            try {
                ps = con.prepareStatement(xSql);
                ps.setString(1, '%' + productName + '%');
                ps.setInt(2, recordsPerPage);
                ps.setInt(3, offset);
                rs = ps.executeQuery();
                while (rs.next()) {
                    list.add(new Payment(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getBoolean(4), rs.getString(5), rs.getBoolean(6), rs.getTimestamp(7), rs.getTimestamp(8), rs.getInt(9)));
                }
            } catch (SQLException e) {
                System.out.println(e);
            }
        }
        if (account.getRole() == 0) {
            xSql = "SELECT Payment.paymentId, Payment.transactionNo, Payment.amount, Payment.type, Payment.detail, Payment.status, Payment.createdAt, Payment.updatedAt, Payment.createdBy FROM "
                    + "`Payment` JOIN `User` ON User.id = Payment.createdBy "
                    + "JOIN `Product` ON User.id = Product.createdBy WHERE Product.name LIKE ? and User.id = ? "
                    + "Group by Payment.paymentId, Payment.transactionNo, Payment.amount, Payment.type, Payment.detail, Payment.status, Payment.createdAt, Payment.updatedAt, Payment.createdBy "
                    + "LIMIT ? OFFSET ?";
            try {
                ps = con.prepareStatement(xSql);
                ps.setString(1, '%' + productName + '%');
                ps.setInt(2, account.getUserId());
                ps.setInt(3, recordsPerPage);
                ps.setInt(4, offset);
                rs = ps.executeQuery();
                while (rs.next()) {
                    list.add(new Payment(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getBoolean(4), rs.getString(5), rs.getBoolean(6), rs.getTimestamp(7), rs.getTimestamp(8), rs.getInt(9)));
                }
            } catch (SQLException e) {
                System.out.println(e);
            }
        }

        return list;
    }

    //Tìm kiếm lịch sử giao dịch của 1 user bằng giá sản phẩm (price of product)
    public ArrayList<Payment> getUserTransactionHistoryByPriceOfProduct(String priceFrom, String priceTo, String page, int recordsPerPage, User account) {
        int offset = (Integer.parseInt(page) - 1) * recordsPerPage;// xác định điểm bắt đầu của bản ghi tiếp theo
        //ví dụ: page hiện tại - page 1 => offset = 0 (bỏ qua 0 bản ghi đầu tiên) => hiển thị 10 bản ghi đầu ở page 1
        //       page hiện tại - page 2 => offset = 10 (bỏ qua 10 bản ghi đầu tiên) => hiển thị 10 bản ghi tiếp theo ở page 2 (tính từ bản ghi thứ 11)

        if (account.getRole() == 1) {
            xSql = "SELECT Payment.paymentId, Payment.transactionNo, Payment.amount, Payment.type, Payment.detail, Payment.status, Payment.createdAt, Payment.updatedAt, Payment.createdBy FROM "
                    + "`Payment` JOIN `User` ON User.id = Payment.createdBy "
                    + "JOIN `Product` ON User.id = Product.createdBy WHERE Product.price BETWEEN ? AND ? "
                    + "Group by Payment.paymentId, Payment.transactionNo, Payment.amount, Payment.type, Payment.detail, Payment.status, Payment.createdAt, Payment.updatedAt, Payment.createdBy "
                    + "LIMIT ? OFFSET ?";
            try {
                ps = con.prepareStatement(xSql);
                ps.setString(1, priceFrom);
                ps.setString(2, priceTo);
                ps.setInt(3, recordsPerPage);
                ps.setInt(4, offset);
                rs = ps.executeQuery();
                while (rs.next()) {
                    list.add(new Payment(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getBoolean(4), rs.getString(5), rs.getBoolean(6), rs.getTimestamp(7), rs.getTimestamp(8), rs.getInt(9)));
                }
            } catch (SQLException e) {
                System.out.println(e);
            }
        }
        if (account.getRole() == 0) {
            xSql = "SELECT Payment.paymentId, Payment.transactionNo, Payment.amount, Payment.type, Payment.detail, Payment.status, Payment.createdAt, Payment.updatedAt, Payment.createdBy FROM "
                    + "`Payment` JOIN `User` ON User.id = Payment.createdBy "
                    + "JOIN `Product` ON User.id = Product.createdBy WHERE (Product.price BETWEEN ? AND ?) and (User.id = ?) "
                    + "Group by Payment.paymentId, Payment.transactionNo, Payment.amount, Payment.type, Payment.detail, Payment.status, Payment.createdAt, Payment.updatedAt, Payment.createdBy "
                    + "LIMIT ? OFFSET ?";
            try {
                ps = con.prepareStatement(xSql);
                ps.setString(1, priceFrom);
                ps.setString(2, priceTo);
                ps.setInt(3, account.getUserId());
                ps.setInt(4, recordsPerPage);
                ps.setInt(5, offset);
                rs = ps.executeQuery();
                while (rs.next()) {
                    list.add(new Payment(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getBoolean(4), rs.getString(5), rs.getBoolean(6), rs.getTimestamp(7), rs.getTimestamp(8), rs.getInt(9)));
                }
            } catch (SQLException e) {
                System.out.println(e);
            }
        }
        return list;
    }

    //Tìm kiếm lịch sử giao dịch của 1 user bằng loại giao dịch (type of transaction), default false (-), true (+)
    public ArrayList<Payment> getUserTransactionHistoryByTypeOfTransaction(String transactionType, String page, int recordsPerPage, User account) {
        int offset = (Integer.parseInt(page) - 1) * recordsPerPage;// xác định điểm bắt đầu của bản ghi tiếp theo
        //ví dụ: page hiện tại - page 1 => offset = 0 (bỏ qua 0 bản ghi đầu tiên) => hiển thị 10 bản ghi đầu ở page 1
        //       page hiện tại - page 2 => offset = 10 (bỏ qua 10 bản ghi đầu tiên) => hiển thị 10 bản ghi tiếp theo ở page 2 (tính từ bản ghi thứ 11)

        if (account.getRole() == 1) {
            xSql = "SELECT Payment.paymentId, Payment.transactionNo, Payment.amount, Payment.type, Payment.detail, Payment.status, Payment.createdAt, Payment.updatedAt, Payment.createdBy FROM "
                    + "`Payment` JOIN `User` ON User.id = Payment.createdBy"
                    + " WHERE Payment.type = ? "
                    + "Group by Payment.paymentId, Payment.transactionNo, Payment.amount, Payment.type, Payment.detail, Payment.status, Payment.createdAt, Payment.updatedAt, Payment.createdBy "
                    + "LIMIT ? OFFSET ?";
            try {
                ps = con.prepareStatement(xSql);
                ps.setBoolean(1, Boolean.parseBoolean(transactionType));
                ps.setInt(2, recordsPerPage);
                ps.setInt(3, offset);
                rs = ps.executeQuery();
                while (rs.next()) {
                    list.add(new Payment(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getBoolean(4), rs.getString(5), rs.getBoolean(6), rs.getTimestamp(7), rs.getTimestamp(8), rs.getInt(9)));
                }
            } catch (SQLException e) {
                System.out.println(e);
            }
        }
        if (account.getRole() == 0) {
            xSql = "SELECT Payment.paymentId, Payment.transactionNo, Payment.amount, Payment.type, Payment.detail, Payment.status, Payment.createdAt, Payment.updatedAt, Payment.createdBy FROM "
                    + "`Payment` JOIN `User` ON User.id = Payment.createdBy"
                    + " WHERE Payment.type = ? and User.id = ? "
                    + "Group by Payment.paymentId, Payment.transactionNo, Payment.amount, Payment.type, Payment.detail, Payment.status, Payment.createdAt, Payment.updatedAt, Payment.createdBy "
                    + "LIMIT ? OFFSET ?";
            try {
                ps = con.prepareStatement(xSql);
                ps.setBoolean(1, Boolean.parseBoolean(transactionType));
                ps.setInt(2, account.getUserId());
                ps.setInt(3, recordsPerPage);
                ps.setInt(4, offset);
                rs = ps.executeQuery();
                while (rs.next()) {
                    list.add(new Payment(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getBoolean(4), rs.getString(5), rs.getBoolean(6), rs.getTimestamp(7), rs.getTimestamp(8), rs.getInt(9)));
                }
            } catch (SQLException e) {
                System.out.println(e);
            }
        }
        return list;
    }

    public static void main(String[] args) {
        PaymentDAO dao = new PaymentDAO();
//        ArrayList<Payment> paymentList = dao.getAllPayment();
//        for (Payment payment : paymentList) {
//            System.out.println(payment);
//        }
        UserDAO userdao = new UserDAO();
        User account = userdao.login("user2", "0f73528d68d75f9ba15719a25e19b3881718e6a1");
        System.out.println(account);
        ArrayList<Payment> transactionHistory = dao.getUserTransactionHistoryByTypeOfTransaction("true", "1", 4, account);
        System.out.println(transactionHistory.isEmpty());
        for (Payment payment : transactionHistory) {
            System.out.println(payment);
        }
    }
}
