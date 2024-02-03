/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.Order;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public class OrderDAO extends MyDAO{
    ArrayList<Order> list = new ArrayList<>();
    
    public ArrayList<Order> getAllOrder() {
        xSql = "select * from `Order`";
        try {
            ps = con.prepareStatement(xSql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Order(rs.getString(1), rs.getInt(2), rs.getDouble(3), rs.getBoolean(4), rs.getTimestamp(5), rs.getTimestamp(6)));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;
    }
    
    public static void main(String[] args) {
        OrderDAO dao = new OrderDAO();
        ArrayList<Order> orderList = dao.getAllOrder();
        for (Order order : orderList) {
            System.out.println(order);
        }
    }
}
