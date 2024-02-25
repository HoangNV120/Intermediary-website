/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.Order;
import Model.Product;
import Model.User;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public class ProductDAO extends MyDAO {

    ArrayList<Product> list = new ArrayList<>();

    public ArrayList<Product> getAllProduct(String page, int recordsPerPage, User userAccount) {
    int offset = calculateOffset(page, recordsPerPage);
     xSql = "select * from `Product` p "
         + "where p.pId not in (select pId from Correspond) "
         + "and p.createdBy <> ? "
         + "limit ? offset ?";
    try {
        ps = con.prepareStatement(xSql);
        ps.setInt(1, userAccount.getUserId());
        ps.setInt(2, recordsPerPage);
        ps.setInt(3, offset);
        rs = ps.executeQuery();
        while (rs.next()) {
            list.add(new Product(
                    rs.getString(1), rs.getString(2), rs.getString(3),
                    rs.getBoolean(4), rs.getInt(5), rs.getString(6),
                    rs.getDouble(7), rs.getString(8), rs.getString(9),
                    rs.getBoolean(10), rs.getInt(11), rs.getTimestamp(12),
                    rs.getTimestamp(13), rs.getTimestamp(14)
            ));
        }
    } catch (SQLException e) {
        System.out.println(e);
    }
    return list;
}

    public ArrayList<Product> getAllProductBySpecificType(String type, String page, int recordsPerPage, User userAccount) {
    int offset = calculateOffset(page, recordsPerPage);
    xSql = "select * from `Product` p "
         + "where p.type = ? "
         + "and not exists (select 1 from Correspond c where c.pId = p.pId) "
         + "and p.createdBy <> ? "
         + "limit ? offset ?";
    try {
        ps = con.prepareStatement(xSql);
        ps.setString(1, type);
        ps.setInt(2, userAccount.getUserId());
        ps.setInt(3, recordsPerPage);
        ps.setInt(4, offset);
        rs = ps.executeQuery();
        while (rs.next()) {
            list.add(new Product(
                    rs.getString(1), rs.getString(2), rs.getString(3),
                    rs.getBoolean(4), rs.getInt(5), rs.getString(6),
                    rs.getDouble(7), rs.getString(8), rs.getString(9),
                    rs.getBoolean(10), rs.getInt(11), rs.getTimestamp(12),
                    rs.getTimestamp(13), rs.getTimestamp(14)
            ));
        }
    } catch (SQLException e) {
        System.out.println(e);
    }
    return list;
}

public ArrayList<Product> getAllProductByName(String productName, String page, int recordsPerPage, User userAccount) {
    int offset = calculateOffset(page, recordsPerPage);
    xSql = "select * from `Product` p "
         + "where p.name like ? "
         + "and not exists (select 1 from Correspond c where c.pId = p.pId) "
         + "and p.createdBy <> ? "
         + "limit ? offset ?";
    try {
        ps = con.prepareStatement(xSql);
        ps.setString(1, '%' + productName + '%');
        ps.setInt(2, userAccount.getUserId());
        ps.setInt(3, recordsPerPage);
        ps.setInt(4, offset);
        rs = ps.executeQuery();
        while (rs.next()) {
            list.add(new Product(
                    rs.getString(1), rs.getString(2), rs.getString(3),
                    rs.getBoolean(4), rs.getInt(5), rs.getString(6),
                    rs.getDouble(7), rs.getString(8), rs.getString(9),
                    rs.getBoolean(10), rs.getInt(11), rs.getTimestamp(12),
                    rs.getTimestamp(13), rs.getTimestamp(14)
            ));
        }
    } catch (SQLException e) {
        System.out.println(e);
    }
    return list;
}

public ArrayList<Product> getAllProductByPriceFromTo(String priceFrom, String priceTo, String page, int recordsPerPage, User userAccount) {
    int offset = calculateOffset(page, recordsPerPage);
    xSql = "select * from `Product` p "
         + "where p.price between ? and ? "
         + "and not exists (select 1 from Correspond c where c.pId = p.pId) "
         + "and p.createdBy <> ? "
         + "limit ? offset ?";
    try {
        ps = con.prepareStatement(xSql);
        ps.setString(1, priceFrom);
        ps.setString(2, priceTo);
        ps.setInt(3, userAccount.getUserId());
        ps.setInt(4, recordsPerPage);
        ps.setInt(5, offset);
        rs = ps.executeQuery();
        while (rs.next()) {
            list.add(new Product(
                    rs.getString(1), rs.getString(2), rs.getString(3),
                    rs.getBoolean(4), rs.getInt(5), rs.getString(6),
                    rs.getDouble(7), rs.getString(8), rs.getString(9),
                    rs.getBoolean(10), rs.getInt(11), rs.getTimestamp(12),
                    rs.getTimestamp(13), rs.getTimestamp(14)
            ));
        }
    } catch (SQLException e) {
        System.out.println(e);
    }
    return list;
}


    public Product getProductInformation(int pid) {

        xSql = "select * from product\n"
                + "where pid = ?;";

        try {
            ps = con.prepareStatement(xSql);
            ps.setInt(1, pid);
            rs = ps.executeQuery();
            while (rs.next()) {
                return new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getBoolean(4), rs.getInt(5), rs.getString(6), rs.getDouble(7), rs.getString(8), rs.getString(9), rs.getBoolean(10), rs.getInt(11), rs.getTimestamp(12), rs.getTimestamp(13), rs.getTimestamp(14));
            }

        } catch (Exception e) {
            System.out.println(e);
        }
        return null;
    }

    private int calculateOffset(String page, int recordsPerPage) {
        int offset = 0;

        try {
            offset = (Integer.parseInt(page) - 1) * recordsPerPage;
        } catch (NumberFormatException e) {
            System.out.println("Invalid page parameter: " + page);
        }

        return offset;
    }

    public Product getProductInforById(int pId) {
        xSql = "select * from product\n"
                + "where pid = ?;";
        try {
            ps = con.prepareStatement(xSql);
            ps.setInt(1, pId);
            rs = ps.executeQuery();
            while (rs.next()) {
                return new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getBoolean(4), rs.getInt(5), rs.getString(6), rs.getDouble(7), rs.getString(8), rs.getString(9), rs.getBoolean(10), rs.getInt(11), rs.getTimestamp(12), rs.getTimestamp(13), rs.getTimestamp(14));

            }
        } catch (Exception e) {
            System.out.println(e);
        }
        return null;
    }

    public static void main(String[] args) {
        ProductDAO dao = new ProductDAO();
//        ArrayList<Product> pdList = dao.getAllProduct("1", 100);
            UserDAO userdao = new UserDAO();
        User user = userdao.getUserbyId(1);
        ArrayList<Product> pdList = dao.getAllProductBySpecificType("Tài khoản", "1", 10, user);
        Product pd = dao.getProductInformation(1);
        System.out.println(pd);

//    OrderDAO orderdao = new OrderDAO();
//    int status = 2; //Đã thanh toán, "Chờ xác nhận" từ phía người mua
//        orderdao.createNewBuyOrder(user, pd, "benmua7", status);//chèn bản ghi vào bảng order và correspond
//
//        Order newestOrder = orderdao.getLastestBuyOrder(user);
//        System.out.println(newestOrder);
    }
    }


