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
                list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getBoolean(5), rs.getInt(6), rs.getString(7), rs.getDouble(8), rs.getString(9), rs.getString(10), rs.getBoolean(11), rs.getInt(12), rs.getTimestamp(13), rs.getTimestamp(14), rs.getTimestamp(15)));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;
    }

    //Tìm kiếm sản phẩm theo type
    public ArrayList<Product> getAllProductBySpecificType(String type, String page, int recordsPerPage) {
        int offset = calculateOffset(page, recordsPerPage);
        xSql = "select * from Product where Product.type = ? AND pId NOT IN (SELECT pId FROM Correspond) LIMIT ? OFFSET ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setString(1, type);
            ps.setInt(2, recordsPerPage);
            ps.setInt(3, offset);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getBoolean(5), rs.getInt(6), rs.getString(7), rs.getDouble(8), rs.getString(9), rs.getString(10), rs.getBoolean(11), rs.getInt(12), rs.getTimestamp(13), rs.getTimestamp(14), rs.getTimestamp(15)));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;
    }

    //Tìm kiếm sản phẩm theo tên
    public ArrayList<Product> getAllProductByName(String productName, String page, int recordsPerPage) {
        int offset = calculateOffset(page, recordsPerPage);
        xSql = "select * from Product where Product.name LIKE ? AND pId NOT IN (SELECT pId FROM Correspond) LIMIT ? OFFSET ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setString(1, '%' + productName + '%');
            ps.setInt(2, recordsPerPage);
            ps.setInt(3, offset);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getBoolean(5), rs.getInt(6), rs.getString(7), rs.getDouble(8), rs.getString(9), rs.getString(10), rs.getBoolean(11), rs.getInt(12), rs.getTimestamp(13), rs.getTimestamp(14), rs.getTimestamp(15)));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;

    }

    //Tìm kiếm sản phẩm theo giá from - to
    public ArrayList<Product> getAllProductByPriceFromTo(String priceFrom, String priceTo, String page, int recordsPerPage) {
        int offset = calculateOffset(page, recordsPerPage);
        xSql = "select * from Product where Product.price BETWEEN (? AND ?) AND pId NOT IN (SELECT pId FROM Correspond) LIMIT ? OFFSET ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setString(1, priceFrom);
            ps.setString(2, priceTo);
            ps.setInt(3, recordsPerPage);
            ps.setInt(4, offset);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getBoolean(5), rs.getInt(6), rs.getString(7), rs.getDouble(8), rs.getString(9), rs.getString(10), rs.getBoolean(11), rs.getInt(12), rs.getTimestamp(13), rs.getTimestamp(14), rs.getTimestamp(15)));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;
    }

    //Tìm kiếm sản phẩm theo người sở hữu: của tôi / của mọi người
    public ArrayList<Product> getAllProductByProductOwner(int userId, String page, int recordsPerPage) {
        int offset = calculateOffset(page, recordsPerPage);
        //       page hiện tại - page 2 => offset = 10 (bỏ qua 10 bản ghi đầu tiên) => hiển thị 10 bản ghi tiếp theo ở page 2 (tính từ bản ghi thứ 11)
        xSql = "SELECT *\n"
                + "FROM `Product`\n"
                + "JOIN `User` ON Product.createdBy = User.id\n"
                + "WHERE Product.createdBy = ? LIMIT ? OFFSET ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setInt(1, userId);
            ps.setInt(2, recordsPerPage);
            ps.setInt(3, offset);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getBoolean(5), rs.getInt(6), rs.getString(7), rs.getDouble(8), rs.getString(9), rs.getString(10), rs.getBoolean(11), rs.getInt(12), rs.getTimestamp(13), rs.getTimestamp(14), rs.getTimestamp(15)));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;
    }

    public Product getProductInformation(int pid) {

        xSql = "select * from product\n"
                + "where pid = ?;";
        
        try{
            ps = con.prepareStatement(xSql);
            ps.setInt(1, pid);
            rs = ps.executeQuery();
            while(rs.next()){
                return new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getBoolean(5), rs.getInt(6), rs.getString(7), 
                        rs.getDouble(8), rs.getString(9), rs.getString(10), rs.getBoolean(11), rs.getInt(12), rs.getTimestamp(13), rs.getTimestamp(14), rs.getTimestamp(15));
            }
            
        }catch(Exception e){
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
        try{
            ps = con.prepareStatement(xSql);
            ps.setInt(1, pId);
            rs = ps.executeQuery();
            while(rs.next()){
                return new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getBoolean(5), rs.getInt(6), rs.getString(7), rs.getDouble(8),
                        rs.getString(9), rs.getString(10), rs.getBoolean(11), rs.getInt(12), rs.getTimestamp(13), rs.getTimestamp(14), rs.getTimestamp(15));
            }
        }catch(Exception e){
            System.out.println(e);
        }
        return null;
    }

    public static void main(String[] args) {
        ProductDAO dao = new ProductDAO();
        ArrayList<Product> pdList = dao.getAllProduct("1", 100);
        for (Product product : pdList) {
            System.out.println(product);
        }
    }
}

//
//package DAO;
//
//import Model.Product;
//
//import java.sql.SQLException;
//import java.util.ArrayList;
//
//public class ProductDAO extends MyDAO {
//
//    public ArrayList<Product> getAllProduct(String page, int recordsPerPage) {
//        int offset = calculateOffset(page, recordsPerPage);
//
//        xSql = "SELECT * FROM `Product` LIMIT ? OFFSET ?";
//        ArrayList<Product> list = new ArrayList<>();
//
//        try {
//            ps = con.prepareStatement(xSql);
//            ps.setInt(1, recordsPerPage);
//            ps.setInt(2, offset);
//            rs = ps.executeQuery();
//
//            while (rs.next()) {
//               list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getBoolean(5), rs.getInt(6), rs.getString(7), rs.getDouble(8), rs.getString(9), rs.getString(10), rs.getBoolean(11), rs.getInt(12), rs.getTimestamp(13), rs.getTimestamp(14), rs.getTimestamp(15)));
//            }
//        } catch (SQLException e) {
//            System.out.println(e);
//        }
//
//        return list;
//    }
//
//    public ArrayList<Product> getAllProductBySpecificType(String type, String page, int recordsPerPage) {
//        int offset = calculateOffset(page, recordsPerPage);
//
//        xSql = "SELECT * FROM Product WHERE Product.type = ? LIMIT ? OFFSET ?";
//        ArrayList<Product> list = new ArrayList<>();
//
//        try {
//            ps = con.prepareStatement(xSql);
//            ps.setString(1, type);
//            ps.setInt(2, recordsPerPage);
//            ps.setInt(3, offset);
//            rs = ps.executeQuery();
//
//            while (rs.next()) {
//                list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getBoolean(5), rs.getInt(6), rs.getString(7), rs.getDouble(8), rs.getString(9), rs.getString(10), rs.getBoolean(11), rs.getInt(12), rs.getTimestamp(13), rs.getTimestamp(14), rs.getTimestamp(15)));
//            }
//        } catch (SQLException e) {
//            System.out.println(e);
//        }
//
//        return list;
//    }
//
//    public ArrayList<Product> getAllProductByName(String productName, String page, int recordsPerPage) {
//        int offset = calculateOffset(page, recordsPerPage);
//
//        xSql = "SELECT * FROM Product WHERE Product.name LIKE ? LIMIT ? OFFSET ?";
//        ArrayList<Product> list = new ArrayList<>();
//
//        try {
//            ps = con.prepareStatement(xSql);
//            ps.setString(1, '%' + productName + '%');
//            ps.setInt(2, recordsPerPage);
//            ps.setInt(3, offset);
//            rs = ps.executeQuery();
//
//            while (rs.next()) {
//                list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getBoolean(5), rs.getInt(6), rs.getString(7), rs.getDouble(8), rs.getString(9), rs.getString(10), rs.getBoolean(11), rs.getInt(12), rs.getTimestamp(13), rs.getTimestamp(14), rs.getTimestamp(15)));
//            }
//        } catch (SQLException e) {
//            System.out.println(e);
//        }
//
//        return list;
//    }
//
//    public ArrayList<Product> getAllProductByPriceFromTo(String priceFrom, String priceTo, String page, int recordsPerPage) {
//        int offset = calculateOffset(page, recordsPerPage);
//
//        xSql = "SELECT * FROM Product WHERE Product.price BETWEEN ? AND ? LIMIT ? OFFSET ?";
//        ArrayList<Product> list = new ArrayList<>();
//
//        try {
//            ps = con.prepareStatement(xSql);
//            ps.setString(1, priceFrom);
//            ps.setString(2, priceTo);
//            ps.setInt(3, recordsPerPage);
//            ps.setInt(4, offset);
//            rs = ps.executeQuery();
//
//            while (rs.next()) {
//                list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getBoolean(5), rs.getInt(6), rs.getString(7), rs.getDouble(8), rs.getString(9), rs.getString(10), rs.getBoolean(11), rs.getInt(12), rs.getTimestamp(13), rs.getTimestamp(14), rs.getTimestamp(15)));
//            }
//        } catch (SQLException e) {
//            System.out.println(e);
//        }
//
//        return list;
//    }
//
//    public ArrayList<Product> getAllProductByProductOwner(int userId, String page, int recordsPerPage) {
//        int offset = calculateOffset(page, recordsPerPage);
//
//        xSql = "SELECT * FROM `Product` JOIN `User` ON Product.createdBy = User.id WHERE Product.createdBy = ? LIMIT ? OFFSET ?";
//        ArrayList<Product> list = new ArrayList<>();
//
//        try {
//            ps = con.prepareStatement(xSql);
//            ps.setInt(1, userId);
//            ps.setInt(2, recordsPerPage);
//            ps.setInt(3, offset);
//            rs = ps.executeQuery();
//
//            while (rs.next()) {
//                list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getBoolean(5), rs.getInt(6), rs.getString(7), rs.getDouble(8), rs.getString(9), rs.getString(10), rs.getBoolean(11), rs.getInt(12), rs.getTimestamp(13), rs.getTimestamp(14), rs.getTimestamp(15)));
//            }
//        } catch (SQLException e) {
//            System.out.println(e);
//        }
//
//        return list;
//    }
//
//    public ArrayList<Product> getAllProductByProductOwnerEveryone(int userId, String page, int recordsPerPage) {
//        int offset = calculateOffset(page, recordsPerPage);
//
//        xSql = "SELECT * FROM `Product` WHERE `createdBy` <> ? OR `createdBy` IS NULL LIMIT ? OFFSET ?";
//        ArrayList<Product> list = new ArrayList<>();
//
//        try {
//            ps = con.prepareStatement(xSql);
//            ps.setInt(1, userId);
//            ps.setInt(2, recordsPerPage);
//            ps.setInt(3, offset);
//            rs = ps.executeQuery();
//
//            while (rs.next()) {
//                list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getBoolean(5), rs.getInt(6), rs.getString(7), rs.getDouble(8), rs.getString(9), rs.getString(10), rs.getBoolean(11), rs.getInt(12), rs.getTimestamp(13), rs.getTimestamp(14), rs.getTimestamp(15)));
//            }
//        } catch (SQLException e) {
//            System.out.println(e);
//        }
//
//        return list;
//    }
//
//    private int calculateOffset(String page, int recordsPerPage) {
//        int offset = 0;
//
//        try {
//            offset = (Integer.parseInt(page) - 1) * recordsPerPage;
//        } catch (NumberFormatException e) {
//            System.out.println("Invalid page parameter: " + page);
//        }
//
//        return offset;
//    }
//
//
//    public static void main(String[] args) {
//        ProductDAO dao = new ProductDAO();
//        ArrayList<Product> pdList = dao.getAllProductByProductOwnerEveryone(1, "1", 100);
//        for (Product product : pdList) {
//            System.out.println(product);
//        }
//    }
//}
//
