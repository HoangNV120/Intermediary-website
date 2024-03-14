/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.Transaction;
import Model.User;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public class TransactionDAO extends MyDAO {

    ArrayList<Transaction> list = new ArrayList<>();

    public ArrayList<Transaction> getAllPayment() {
        xSql = "select * from `Payment`";
        try {
            ps = con.prepareStatement(xSql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Transaction(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getBoolean(4), rs.getString(5), rs.getBoolean(6), rs.getTimestamp(7), rs.getTimestamp(8), rs.getInt(9)));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;
    }

    public void deleteNewestTransaction() {
        xSql = "DELETE FROM Transaction\n"
                + "WHERE id = (\n"
                + "    SELECT * FROM (\n"
                + "        SELECT MAX(id) as maxTransactionId FROM Transaction\n"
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
    public ArrayList<Transaction> getUserTransactionHistoryById(int id, String page, int recordsPerPage) {
        int offset = (Integer.parseInt(page) - 1) * recordsPerPage;// xác định điểm bắt đầu của bản ghi tiếp theo
        //ví dụ: page hiện tại - page 1 => offset = 0 (bỏ qua 0 bản ghi đầu tiên) => hiển thị 10 bản ghi đầu ở page 1
        //       page hiện tại - page 2 => offset = 10 (bỏ qua 10 bản ghi đầu tiên) => hiển thị 10 bản ghi tiếp theo ở page 2 (tính từ bản ghi thứ 11)
        xSql = "SELECT Transaction.id, Transaction.amount, Transaction.type, Transaction.detail, Transaction.status, Transaction.createdAt, Transaction.updatedAt, Transaction.createdBy FROM "
                + "`Transaction` JOIN `User` ON User.id = Transaction.createdBy WHERE User.id = ? "
                + "Group by Transaction.id, Transaction.amount, Transaction.type, Transaction.detail, Transaction.status, Transaction.createdAt, Transaction.updatedAt, Transaction.createdBy "
                + "LIMIT ? OFFSET ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setInt(1, id);
            ps.setInt(2, recordsPerPage);
            ps.setInt(3, offset);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Transaction(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getBoolean(4), rs.getString(5), rs.getBoolean(6), rs.getTimestamp(7), rs.getTimestamp(8), rs.getInt(9)));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;
    }

    //Tìm kiếm lịch sử giao dịch của 1 user bằng loại sản phẩm (type of product)
    public ArrayList<Transaction> getUserTransactionHistoryByTypeOfProduct(String productType, String page, int recordsPerPage, User account) {
        int offset = (Integer.parseInt(page) - 1) * recordsPerPage;// xác định điểm bắt đầu của bản ghi tiếp theo
        //ví dụ: page hiện tại - page 1 => offset = 0 (bỏ qua 0 bản ghi đầu tiên) => hiển thị 10 bản ghi đầu ở page 1
        //       page hiện tại - page 2 => offset = 10 (bỏ qua 10 bản ghi đầu tiên) => hiển thị 10 bản ghi tiếp theo ở page 2 (tính từ bản ghi thứ 11)

        if (account.getRole() == 1) {//admin
            xSql = "SELECT Transaction.id, Transaction.amount, Transaction.type, Transaction.detail, Transaction.status, Transaction.createdAt, Transaction.updatedAt, Transaction.createdBy FROM "
                    + "`Transaction` JOIN `User` ON User.id = Transaction.createdBy "
                    + "JOIN `Product` ON User.id = Product.createdBy WHERE Product.type = ?"
                    + "Group by Transaction.id, Transaction.amount, Transaction.type, Transaction.detail, Transaction.status, Transaction.createdAt, Transaction.updatedAt, Transaction.createdBy "
                    + "LIMIT ? OFFSET ?";
            try {
                ps = con.prepareStatement(xSql);
                ps.setString(1, productType);
                ps.setInt(2, recordsPerPage);
                ps.setInt(3, offset);
                rs = ps.executeQuery();
                while (rs.next()) {
                    list.add(new Transaction(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getBoolean(4), rs.getString(5), rs.getBoolean(6), rs.getTimestamp(7), rs.getTimestamp(8), rs.getInt(9)));
                }
            } catch (SQLException e) {
                System.out.println(e);
            }
        }
        if (account.getRole() == 0) {//user
            xSql = "SELECT Transaction.id, Transaction.amount, Transaction.type, Transaction.detail, Transaction.status, Transaction.createdAt, Transaction.updatedAt, Transaction.createdBy FROM "
                    + "`Transaction` JOIN `User` ON User.id = Transaction.createdBy "
                    + "JOIN `Product` ON User.id = Product.createdBy WHERE Product.type = ? and User.id = ? "
                    + "Group by Transaction.id, Transaction.amount, Transaction.type, Transaction.detail, Transaction.status, Transaction.createdAt, Transaction.updatedAt, Transaction.createdBy "
                    + "LIMIT ? OFFSET ?";
            try {
                ps = con.prepareStatement(xSql);
                ps.setString(1, productType);
                ps.setInt(2, account.getUserId());
                ps.setInt(3, recordsPerPage);
                ps.setInt(4, offset);
                rs = ps.executeQuery();
                while (rs.next()) {
                    list.add(new Transaction(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getBoolean(4), rs.getString(5), rs.getBoolean(6), rs.getTimestamp(7), rs.getTimestamp(8), rs.getInt(9)));
                }
            } catch (SQLException e) {
                System.out.println(e);
            }
        }
        return list;
    }

    //Tìm kiếm lịch sử giao dịch của 1 user bằng tên sản phẩm (name of product)
    public ArrayList<Transaction> getUserTransactionHistoryByStatus(String status, String page, int recordsPerPage, User account) {
        int offset = (Integer.parseInt(page) - 1) * recordsPerPage;// xác định điểm bắt đầu của bản ghi tiếp theo
        //ví dụ: page hiện tại - page 1 => offset = 0 (bỏ qua 0 bản ghi đầu tiên) => hiển thị 10 bản ghi đầu ở page 1
        //       page hiện tại - page 2 => offset = 10 (bỏ qua 10 bản ghi đầu tiên) => hiển thị 10 bản ghi tiếp theo ở page 2 (tính từ bản ghi thứ 11)

        if (account.getRole() == 1) {
            xSql = "SELECT Transaction.id, Transaction.amount, Transaction.type, Transaction.detail, Transaction.status, Transaction.createdAt, Transaction.updatedAt, Transaction.createdBy FROM "
                    + "`Transaction` JOIN `User` ON User.id = Transaction.createdBy "
                    + " WHERE Transaction.status = ? "
                    + "Group by Transaction.id, Transaction.amount, Transaction.type, Transaction.detail, Transaction.status, Transaction.createdAt, Transaction.updatedAt, Transaction.createdBy "
                    + "LIMIT ? OFFSET ?";
            try {
                ps = con.prepareStatement(xSql);
                ps.setString(1, status);
                ps.setInt(2, recordsPerPage);
                ps.setInt(3, offset);
                rs = ps.executeQuery();
                while (rs.next()) {
                    list.add(new Transaction(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getBoolean(4), rs.getString(5), rs.getBoolean(6), rs.getTimestamp(7), rs.getTimestamp(8), rs.getInt(9)));
                }
            } catch (SQLException e) {
                System.out.println(e);
            }
        }
        if (account.getRole() == 0) {
            xSql = "SELECT Transaction.id, Transaction.amount, Transaction.type, Transaction.detail, Transaction.status, Transaction.createdAt, Transaction.updatedAt, Transaction.createdBy FROM "
                    + "`Transaction` JOIN `User` ON User.id = Transaction.createdBy "
                    + " WHERE Transaction.status = ? and User.id = ? "
                    + "Group by Transaction.id, Transaction.amount, Transaction.type, Transaction.detail, Transaction.status, Transaction.createdAt, Transaction.updatedAt, Transaction.createdBy "
                    + "LIMIT ? OFFSET ?";
            try {
                ps = con.prepareStatement(xSql);
                ps.setString(1, status);
                ps.setInt(2, account.getUserId());
                ps.setInt(3, recordsPerPage);
                ps.setInt(4, offset);
                rs = ps.executeQuery();
                while (rs.next()) {
                    list.add(new Transaction(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getBoolean(4), rs.getString(5), rs.getBoolean(6), rs.getTimestamp(7), rs.getTimestamp(8), rs.getInt(9)));
                }
            } catch (SQLException e) {
                System.out.println(e);
            }
        }

        return list;
    }

    //Tìm kiếm lịch sử giao dịch của 1 user bằng giá sản phẩm (price of product)
    public ArrayList<Transaction> getUserTransactionHistoryByAmount(String priceFrom, String priceTo, String page, int recordsPerPage, User account) {
        int offset = (Integer.parseInt(page) - 1) * recordsPerPage;// xác định điểm bắt đầu của bản ghi tiếp theo
        //ví dụ: page hiện tại - page 1 => offset = 0 (bỏ qua 0 bản ghi đầu tiên) => hiển thị 10 bản ghi đầu ở page 1
        //       page hiện tại - page 2 => offset = 10 (bỏ qua 10 bản ghi đầu tiên) => hiển thị 10 bản ghi tiếp theo ở page 2 (tính từ bản ghi thứ 11)

        if (account.getRole() == 1) {
            xSql = "SELECT Transaction.id, Transaction.amount, Transaction.type, Transaction.detail, Transaction.status, Transaction.createdAt, Transaction.updatedAt, Transaction.createdBy FROM \n"
                    + "                  `Transaction` JOIN `User` ON User.id = Transaction.createdBy \n"
                    + "                  WHERE Transaction.amount BETWEEN ? AND ? \n"
                    + "                   Group by Transaction.id, Transaction.amount, Transaction.type, Transaction.detail, Transaction.status, Transaction.createdAt, Transaction.updatedAt, Transaction.createdBy \n"
                    + "                   LIMIT ? OFFSET ?";
            try {
                ps = con.prepareStatement(xSql);
                ps.setString(1, priceFrom);
                ps.setString(2, priceTo);
                ps.setInt(3, recordsPerPage);
                ps.setInt(4, offset);
                rs = ps.executeQuery();
                while (rs.next()) {
                    list.add(new Transaction(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getBoolean(4), rs.getString(5), rs.getBoolean(6), rs.getTimestamp(7), rs.getTimestamp(8), rs.getInt(9)));
                }
            } catch (SQLException e) {
                System.out.println(e);
            }
        }
        if (account.getRole() == 0) {
            xSql = "SELECT Transaction.id, Transaction.amount, Transaction.type, Transaction.detail, Transaction.status, Transaction.createdAt, Transaction.updatedAt, Transaction.createdBy FROM \n"
                    + "                  `Transaction` JOIN `User` ON User.id = Transaction.createdBy \n"
                    + "                  WHERE Transaction.amount BETWEEN ? AND ? AND User.id = ? \n"
                    + "                   Group by Transaction.id, Transaction.amount, Transaction.type, Transaction.detail, Transaction.status, Transaction.createdAt, Transaction.updatedAt, Transaction.createdBy \n"
                    + "                   LIMIT ? OFFSET ?";
            try {
                ps = con.prepareStatement(xSql);
                ps.setString(1, priceFrom);
                ps.setString(2, priceTo);
                ps.setInt(3, account.getUserId());
                ps.setInt(4, recordsPerPage);
                ps.setInt(5, offset);
                rs = ps.executeQuery();
                while (rs.next()) {
                    list.add(new Transaction(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getBoolean(4), rs.getString(5), rs.getBoolean(6), rs.getTimestamp(7), rs.getTimestamp(8), rs.getInt(9)));
                }
            } catch (SQLException e) {
                System.out.println(e);
            }
        }
        return list;
    }

    //Tìm kiếm lịch sử giao dịch của 1 user bằng loại giao dịch (type of transaction), default false (-), true (+)
    public ArrayList<Transaction> getUserTransactionHistoryByTypeOfTransaction(String transactionType, String page, int recordsPerPage, User account) {
        int offset = (Integer.parseInt(page) - 1) * recordsPerPage;// xác định điểm bắt đầu của bản ghi tiếp theo
        //ví dụ: page hiện tại - page 1 => offset = 0 (bỏ qua 0 bản ghi đầu tiên) => hiển thị 10 bản ghi đầu ở page 1
        //       page hiện tại - page 2 => offset = 10 (bỏ qua 10 bản ghi đầu tiên) => hiển thị 10 bản ghi tiếp theo ở page 2 (tính từ bản ghi thứ 11)

        if (account.getRole() == 1) {
            xSql = "SELECT Transaction.id, Transaction.amount, Transaction.type, Transaction.detail, Transaction.status, Transaction.createdAt, Transaction.updatedAt, Transaction.createdBy FROM "
                    + "`Transaction` JOIN `User` ON User.id = Transaction.createdBy"
                    + " WHERE Transaction.type = ? "
                    + "Group by Transaction.id, Transaction.amount, Transaction.type, Transaction.detail, Transaction.status, Transaction.createdAt, Transaction.updatedAt, Transaction.createdBy "
                    + "LIMIT ? OFFSET ?";
            try {
                ps = con.prepareStatement(xSql);
                ps.setBoolean(1, Boolean.parseBoolean(transactionType));
                ps.setInt(2, recordsPerPage);
                ps.setInt(3, offset);
                rs = ps.executeQuery();
                while (rs.next()) {
                    list.add(new Transaction(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getBoolean(4), rs.getString(5), rs.getBoolean(6), rs.getTimestamp(7), rs.getTimestamp(8), rs.getInt(9)));
                }
            } catch (SQLException e) {
                System.out.println(e);
            }
        }
        if (account.getRole() == 0) {
            xSql = "SELECT Transaction.id, Transaction.amount, Transaction.type, Transaction.detail, Transaction.status, Transaction.createdAt, Transaction.updatedAt, Transaction.createdBy FROM "
                    + "`Transaction` JOIN `User` ON User.id = Transaction.createdBy"
                    + " WHERE Transaction.type = ? and User.id = ? "
                    + "Group by Transaction.id, Transaction.amount, Transaction.type, Transaction.detail, Transaction.status, Transaction.createdAt, Transaction.updatedAt, Transaction.createdBy "
                    + "LIMIT ? OFFSET ?";
            try {
                ps = con.prepareStatement(xSql);
                ps.setBoolean(1, Boolean.parseBoolean(transactionType));
                ps.setInt(2, account.getUserId());
                ps.setInt(3, recordsPerPage);
                ps.setInt(4, offset);
                rs = ps.executeQuery();
                while (rs.next()) {
                    list.add(new Transaction(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getBoolean(4), rs.getString(5), rs.getBoolean(6), rs.getTimestamp(7), rs.getTimestamp(8), rs.getInt(9)));
                }
            } catch (SQLException e) {
                System.out.println(e);
            }
        }
        return list;
    }

    public void insertNewTransaction(Transaction x) {
        xSql = "insert into `transaction`(`amount`, `type`, `detail`, `status`, `createdBy`)\n"
                + "values (?,?,?,?,?);";
        try {
            ps = con.prepareStatement(xSql);
            ps.setDouble(1, x.getAmount());
            ps.setBoolean(2, x.isType());
            ps.setString(3, x.getDetail());
            ps.setBoolean(4, x.isStatus());
            ps.setInt(5, x.getCreatedBy());
            ps.executeUpdate();
            ps.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        TransactionDAO dao = new TransactionDAO();
//        ArrayList<Payment> paymentList = dao.getAllPayment();
//        for (Transaction payment : paymentList) {
//            System.out.println(payment);
//        }
        UserDAO userdao = new UserDAO();
        User account = userdao.login("user2", "0f73528d68d75f9ba15719a25e19b3881718e6a1");
        System.out.println(account);
        ArrayList<Transaction> transactionHistory = dao.getUserTransactionHistoryByTypeOfTransaction("true", "1", 4, account);
        System.out.println(transactionHistory.isEmpty());
        for (Transaction payment : transactionHistory) {
            System.out.println(payment);
        }

    }
}
