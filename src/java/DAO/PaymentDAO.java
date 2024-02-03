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
public class PaymentDAO extends MyDAO{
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
    
    public static void main(String[] args) {
        PaymentDAO dao = new PaymentDAO();
        ArrayList<Payment> paymentList = dao.getAllPayment();
        for (Payment payment : paymentList) {
            System.out.println(payment);
        }
    }
}
