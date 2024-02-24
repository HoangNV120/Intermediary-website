/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.Product;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public class ProductDAO extends MyDAO {

    ArrayList<Product> list = new ArrayList<>();

    public ArrayList<Product> getAllProduct(String page, int recordsPerPage) {
        int offset = calculateOffset(page, recordsPerPage);
        xSql = "select * from `Product` Where pId NOT IN (SELECT pId FROM Correspond) LIMIT ? OFFSET ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setInt(1, recordsPerPage);
            ps.setInt(2, offset);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getBoolean(4), rs.getInt(5), rs.getString(6), rs.getDouble(7), rs.getString(8), rs.getString(9), rs.getBoolean(10), rs.getInt(11), rs.getTimestamp(12), rs.getTimestamp(13), rs.getTimestamp(14)));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;
    }

//    //Tìm kiếm sản phẩm theo type
//    public ArrayList<Product> getAllProductBySpecificType(String type, String page, int recordsPerPage) {
//        int offset = calculateOffset(page, recordsPerPage);
//        xSql = "select * from Product where Product.type = ? AND pId NOT IN (SELECT pId FROM Correspond) LIMIT ? OFFSET ?";
//        try {
//            ps = con.prepareStatement(xSql);
//            ps.setString(1, type);
//            ps.setInt(2, recordsPerPage);
//            ps.setInt(3, offset);
//            rs = ps.executeQuery();
//            while (rs.next()) {
//                list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getBoolean(4), rs.getInt(5), rs.getString(6), rs.getDouble(7), rs.getString(8), rs.getString(9), rs.getBoolean(10), rs.getInt(11), rs.getTimestamp(12), rs.getTimestamp(13), rs.getTimestamp(14)));
//            }
//        } catch (SQLException e) {
//            System.out.println(e);
//        }
//        return list;
//    }
//
//    //Tìm kiếm sản phẩm theo tên
//    public ArrayList<Product> getAllProductByName(String productName, String page, int recordsPerPage) {
//        int offset = calculateOffset(page, recordsPerPage);
//        xSql = "select * from Product where Product.name LIKE ? AND pId NOT IN (SELECT pId FROM Correspond) LIMIT ? OFFSET ?";
//        try {
//            ps = con.prepareStatement(xSql);
//            ps.setString(1, '%' + productName + '%');
//            ps.setInt(2, recordsPerPage);
//            ps.setInt(3, offset);
//            rs = ps.executeQuery();
//            while (rs.next()) {
//                list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getBoolean(4), rs.getInt(5), rs.getString(6), rs.getDouble(7), rs.getString(8), rs.getString(9), rs.getBoolean(10), rs.getInt(11), rs.getTimestamp(12), rs.getTimestamp(13), rs.getTimestamp(14)));
//            }
//        } catch (SQLException e) {
//            System.out.println(e);
//        }
//        return list;
//
//    }
//
//    //Tìm kiếm sản phẩm theo giá from - to
//    public ArrayList<Product> getAllProductByPriceFromTo(String priceFrom, String priceTo, String page, int recordsPerPage) {
//        int offset = calculateOffset(page, recordsPerPage);
//        xSql = "select * from Product where Product.price BETWEEN (? AND ?) AND pId NOT IN (SELECT pId FROM Correspond) LIMIT ? OFFSET ?";
//        try {
//            ps = con.prepareStatement(xSql);
//            ps.setString(1, priceFrom);
//            ps.setString(2, priceTo);
//            ps.setInt(3, recordsPerPage);
//            ps.setInt(4, offset);
//            rs = ps.executeQuery();
//            while (rs.next()) {
//                list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getBoolean(4), rs.getInt(5), rs.getString(6), rs.getDouble(7), rs.getString(8), rs.getString(9), rs.getBoolean(10), rs.getInt(11), rs.getTimestamp(12), rs.getTimestamp(13), rs.getTimestamp(14)));
//            }
//        } catch (SQLException e) {
//            System.out.println(e);
//        }
//        return list;
//    }
//    public ArrayList<Product> getAllProduct(String page, int recordsPerPage) {
//        int offset = calculateOffset(page, recordsPerPage);
//        xSql = "SELECT * FROM `Product` p "
//                + "WHERE NOT EXISTS (SELECT 1 FROM `Correspond` c WHERE c.`pId` = p.`pId`) "
//                + "AND NOT EXISTS (SELECT 1 FROM `Order` o WHERE o.`pId` = p.`pId`) "
//                + "LIMIT ? OFFSET ?";
//        try {
//            ps = con.prepareStatement(xSql);
//            ps.setInt(1, recordsPerPage);
//            ps.setInt(2, offset);
//            rs = ps.executeQuery();
//            while (rs.next()) {
//                list.add(new Product(
//                        rs.getString(1), rs.getString(2), rs.getString(3),
//                        rs.getBoolean(4), rs.getInt(5), rs.getString(6),
//                        rs.getDouble(7), rs.getString(8), rs.getString(9),
//                        rs.getBoolean(10), rs.getInt(11), rs.getTimestamp(12),
//                        rs.getTimestamp(13), rs.getTimestamp(14)
//                ));
//            }
//        } catch (SQLException e) {
//            System.out.println(e);
//        }
//        return list;
//    }
//
    public ArrayList<Product> getAllProductBySpecificType(String type, String page, int recordsPerPage) {
        int offset = calculateOffset(page, recordsPerPage);
        xSql = "SELECT * FROM `Product` p "
                + "WHERE p.`type` = ? "
                + "AND NOT EXISTS (SELECT 1 FROM `Correspond` c WHERE c.`pId` = p.`pId`) "
                + "LIMIT ? OFFSET ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setString(1, type);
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

    public ArrayList<Product> getAllProductByName(String productName, String page, int recordsPerPage) {
        int offset = calculateOffset(page, recordsPerPage);
        xSql = "SELECT * FROM `Product` p "
                + "WHERE p.`name` LIKE ? "
                + "AND NOT EXISTS (SELECT 1 FROM `Correspond` c WHERE c.`pId` = p.`pId`) "
                + "LIMIT ? OFFSET ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setString(1, '%' + productName + '%');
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

    public ArrayList<Product> getAllProductByPriceFromTo(String priceFrom, String priceTo, String page, int recordsPerPage) {
        int offset = calculateOffset(page, recordsPerPage);
        xSql = "SELECT * FROM `Product` p "
                + "WHERE p.`price` BETWEEN ? AND ? "
                + "AND NOT EXISTS (SELECT 1 FROM `Correspond` c WHERE c.`pId` = p.`pId`) "
                + "LIMIT ? OFFSET ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setString(1, priceFrom);
            ps.setString(2, priceTo);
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
        ArrayList<Product> pdList = dao.getAllProductBySpecificType("Tài khoản", "1", 10);
        for (Product product : pdList) {
            System.out.println(product);
        }
    }

}
