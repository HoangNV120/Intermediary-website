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

    public ArrayList<Order> getSellOrder() {
        xSql = "SELECT p.transactionNo,pr.name ,o.status, p.createdBy, pr.contact, pr.isPrivate, pr.price, pr.feePayer,pr.type,pr.createdAt, pr.updatedAt, u.username\n"
                + "FROM Payment p \n"
                + "INNER JOIN `Order` o ON p.createdBy = o.createdBy\n"
                + "INNER JOIN Correspond c ON o.oId = c.oId\n"
                + "INNER JOIN Product pr ON c.pId = pr.pId\n"
                + "INNER JOIN user u on p.createdBy = u.id";
        try {
            ps = con.prepareStatement(xSql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Order(rs.getString(1), rs.getString(2), rs.getInt(3), rs.getInt(4), rs.getString(5), rs.getInt(6), rs.getDouble(7), rs.getBoolean(8), rs.getString(9), rs.getTimestamp(10), rs.getTimestamp(11), rs.getString(12)));
            }
        } catch (Exception e) {
        }
        return list;
    }

    public ArrayList<Order> getTop10SellOrder(String page) {
        int offset = getOffset(page);
        
        xSql = "SELECT  p.transactionNo,pr.name ,o.status, p.createdBy, pr.contact, pr.isPrivate, pr.price, pr.feePayer,pr.type,pr.createdAt, pr.updatedAt, u.username\n"
                + "FROM Payment p \n"
                + "INNER JOIN `Order` o ON p.createdBy = o.createdBy\n"
                + "INNER JOIN Correspond c ON o.oId = c.oId\n"
                + "INNER JOIN Product pr ON c.pId = pr.pId\n"
                + "INNER JOIN user u on p.createdBy = u.id\n"
                + "Limit 10 Offset ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setInt(1,offset);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Order(rs.getString(1), rs.getString(2), rs.getInt(3), rs.getInt(4), rs.getString(5), rs.getInt(6), rs.getDouble(7), rs.getBoolean(8), rs.getString(9), rs.getTimestamp(10), rs.getTimestamp(11), rs.getString(12)));
            }
        } catch (Exception e) {
        }
        return list;
    }

    public int getOffset(String Page){
        int offset = 0;
        try {
            offset = (Integer.parseInt(Page) - 1) * 10;
        } catch (Exception e) {
        }
        return offset;
    }
    
    public double getTotalPage(int total, int recordPage){
        double devied = (double)total/recordPage;        
        return Math.ceil(devied);
    }
    
    public static void main(String[] args) {
        OrderDAO dao = new OrderDAO();
        ArrayList<Order> orderList = dao.getSellOrder();
//        for (Order order : orderList) {
//            System.out.println(order);
//        }
    
        double page = dao.getTotalPage(orderList.size(), 10);
        System.out.println(page);

    }
}
