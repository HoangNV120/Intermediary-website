/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.Payment;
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

    //Tìm kiếm lịch sử giao dịch của 1 user bằng id
    public ArrayList<Payment> getUserTransactionHistoryById(int id) {
        xSql = "select Payment.paymentId, Payment.transactionNo, Payment.amount, Payment.type, Payment.detail, Payment.status, Payment.createdAt, Payment.updatedAt, Payment.createdBy from `Payment` join `User` on User.id = Payment.createdBy where id = ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setInt(1, id);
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
    public ArrayList<Payment> getUserTransactionHistoryByTypeOfProduct(String productType) {
        xSql = "select Payment.paymentId, Payment.transactionNo, Payment.amount, Payment.type, Payment.detail, Payment.status, Payment.createdAt, Payment.updatedAt, Payment.createdBy from "
                + "`Payment` join `User` on User.id = Payment.createdBy "
                + "join `Product` on User.id = Product.createdBy where Product.type = ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setString(1, productType);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Payment(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getBoolean(4), rs.getString(5), rs.getBoolean(6), rs.getTimestamp(7), rs.getTimestamp(8), rs.getInt(9)));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;
    }

    //Tìm kiếm lịch sử giao dịch của 1 user bằng tên sản phẩm (name of product)
    public ArrayList<Payment> getUserTransactionHistoryByNameOfProduct(String productName) {
        xSql = "select Payment.paymentId, Payment.transactionNo, Payment.amount, Payment.type, Payment.detail, Payment.status, Payment.createdAt, Payment.updatedAt, Payment.createdBy from "
                + "`Payment` join `User` on User.id = Payment.createdBy "
                + "join `Product` on User.id = Product.createdBy where Product.name like ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setString(1, '%' + productName + '%');
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Payment(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getBoolean(4), rs.getString(5), rs.getBoolean(6), rs.getTimestamp(7), rs.getTimestamp(8), rs.getInt(9)));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;
    }

    //Tìm kiếm lịch sử giao dịch của 1 user bằng giá sản phẩm (price of product)
    public ArrayList<Payment> getUserTransactionHistoryByPriceOfProduct(String priceFrom, String priceTo) {
        xSql = "select Payment.paymentId, Payment.transactionNo, Payment.amount, Payment.type, Payment.detail, Payment.status, Payment.createdAt, Payment.updatedAt, Payment.createdBy from "
                + "`Payment` join `User` on User.id = Payment.createdBy "
                + "join `Product` on User.id = Product.createdBy where Product.price between ? and ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setString(1, priceFrom);
            ps.setString(2, priceTo);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Payment(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getBoolean(4), rs.getString(5), rs.getBoolean(6), rs.getTimestamp(7), rs.getTimestamp(8), rs.getInt(9)));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;
    }

    //Tìm kiếm lịch sử giao dịch của 1 user bằng loại giao dịch (type of transaction), default false (-), true (+)
    public ArrayList<Payment> getUserTransactionHistoryByTypeOfTransaction(String transactionType) {
        xSql = "select Payment.paymentId, Payment.transactionNo, Payment.amount, Payment.type, Payment.detail, Payment.status, Payment.createdAt, Payment.updatedAt, Payment.createdBy from \n"
                + "`Payment` join `User` on User.id = Payment.createdBy \n"
                + "join `Product` on User.id = Product.createdBy \n"
                + "where Payment.type = ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setBoolean(1, Boolean.parseBoolean(transactionType));
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Payment(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getBoolean(4), rs.getString(5), rs.getBoolean(6), rs.getTimestamp(7), rs.getTimestamp(8), rs.getInt(9)));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;
    }

    public static void main(String[] args) {
        PaymentDAO dao = new PaymentDAO();
//        ArrayList<Payment> paymentList = dao.getAllPayment();
//        for (Payment payment : paymentList) {
//            System.out.println(payment);
//        }
        ArrayList<Payment> transactionHistory = dao.getUserTransactionHistoryByTypeOfTransaction("true");
        for (Payment payment : transactionHistory) {
            System.out.println(payment);
        }

    }
}
