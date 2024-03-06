/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.Order;
import Model.Product;
import Model.User;
import com.sun.org.apache.bcel.internal.generic.AALOAD;
import java.sql.SQLException;
import java.util.ArrayList;
import utils.GenerateUUID;

/**
 *
 * @author User
 */
public class ProductDAO extends MyDAO {
    static GenerateUUID uuidString = new GenerateUUID();
    ArrayList<Product> list = new ArrayList<>();

    public ArrayList<Product> getAllProduct() {
        xSql = "select * from `Product`";
        try {
            ps = con.prepareStatement(xSql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getBoolean(4), rs.getInt(5), rs.getString(6), rs.getDouble(7), rs.getDouble(8), rs.getString(9), rs.getBoolean(10), rs.getString(11), rs.getBoolean(12), rs.getString(13), rs.getBoolean(14), rs.getInt(15), rs.getTimestamp(16), rs.getTimestamp(17), rs.getTimestamp(18)));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }

        return list;
    }

    public ArrayList<Product> getAllProduct(User userAccount) {
     xSql = "select * from `Product` p "
         + "where p.id not in (select pid from Correspond) "
         + "and p.createdBy <> ?";
    try {
        ps = con.prepareStatement(xSql);
        ps.setInt(1, userAccount.getUserId());
        rs = ps.executeQuery();
        while (rs.next()) {
            list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getBoolean(4), rs.getInt(5), rs.getString(6), rs.getDouble(7), rs.getDouble(8), rs.getString(9), rs.getBoolean(10), rs.getString(11), rs.getBoolean(12), rs.getString(13), rs.getBoolean(14), rs.getInt(15), rs.getTimestamp(16), rs.getTimestamp(17), rs.getTimestamp(18)));
        }
    } catch (SQLException e) {
        System.out.println(e);
    }
        }
        return list;
    }

    //Tìm kiếm sản phẩm theo type
    public ArrayList<Product> getAllProductBySpecificType(String type) {
        xSql = "select * from Product where Product.type = ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setString(1, type);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getBoolean(4), rs.getInt(5), rs.getString(6), rs.getDouble(7), rs.getDouble(8), rs.getString(9), rs.getBoolean(10), rs.getString(11), rs.getBoolean(12), rs.getString(13), rs.getBoolean(14), rs.getInt(15), rs.getTimestamp(16), rs.getTimestamp(17), rs.getTimestamp(18)));
                        }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;
    }

    public ArrayList<Product> getAllProductBySpecificType(String type, User userAccount) {
    xSql = "select * from `Product` p "
         + "where p.type = ? "
         + "and not exists (select 1 from Correspond c where c.pId = p.id) "
         + "and p.createdBy <> ?";
    try {
        ps = con.prepareStatement(xSql);
        ps.setString(1, type);
        ps.setInt(2, userAccount.getUserId());
        rs = ps.executeQuery();
        while (rs.next()) {
            list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getBoolean(4), rs.getInt(5), rs.getString(6), rs.getDouble(7), rs.getDouble(8), rs.getString(9), rs.getBoolean(10), rs.getString(11), rs.getBoolean(12), rs.getString(13), rs.getBoolean(14), rs.getInt(15), rs.getTimestamp(16), rs.getTimestamp(17), rs.getTimestamp(18)));
        }
    } catch (SQLException e) {
        System.out.println(e);
    }
        }
        return list;
    }

    //Tìm kiếm sản phẩm theo tên
    public ArrayList<Product> getAllProductByName(String productName) {
        xSql = "select * from Product where Product.name LIKE ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setString(1, '%' + productName + '%');
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getBoolean(4), rs.getInt(5), rs.getString(6), rs.getDouble(7), rs.getDouble(8), rs.getString(9), rs.getBoolean(10), rs.getString(11), rs.getBoolean(12), rs.getString(13), rs.getBoolean(14), rs.getInt(15), rs.getTimestamp(16), rs.getTimestamp(17), rs.getTimestamp(18)));
                        }
        } catch (SQLException e) {
            System.out.println(e);

                    }
    return list;
}

public ArrayList<Product> getAllProductByName(String productName, User userAccount) {
    xSql = "select * from `Product` p "
         + "where p.name like ? "
         + "and not exists (select 1 from Correspond c where c.pId = p.id) "
         + "and p.createdBy <> ?";
    try {
        ps = con.prepareStatement(xSql);
        ps.setString(1, '%' + productName + '%');
        ps.setInt(2, userAccount.getUserId());
        rs = ps.executeQuery();
        while (rs.next()) {
            list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getBoolean(4), rs.getInt(5), rs.getString(6), rs.getDouble(7), rs.getDouble(8), rs.getString(9), rs.getBoolean(10), rs.getString(11), rs.getBoolean(12), rs.getString(13), rs.getBoolean(14), rs.getInt(15), rs.getTimestamp(16), rs.getTimestamp(17), rs.getTimestamp(18)));

        }
        return list;
    }

    public ArrayList<Product> getAllProductByName(String productName, User userAccount) {
        xSql = "select * from `Product` p "
                + "where p.name like ? "
                + "and not exists (select 1 from Correspond c where c.pId = p.pId) "
                + "and p.createdBy <> ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setString(1, '%' + productName + '%');
            ps.setInt(2, userAccount.getUserId());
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

    //Tìm kiếm sản phẩm theo giá from - to
    public ArrayList<Product> getAllProductByPriceFromTo(String priceFrom, String priceTo) {
        xSql = "select * from Product where Product.price BETWEEN ? AND ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setString(1, priceFrom);
            ps.setString(2, priceTo);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getBoolean(4), rs.getInt(5), rs.getString(6), rs.getDouble(7), rs.getDouble(8), rs.getString(9), rs.getBoolean(10), rs.getString(11), rs.getBoolean(12), rs.getString(13), rs.getBoolean(14), rs.getInt(15), rs.getTimestamp(16), rs.getTimestamp(17), rs.getTimestamp(18)));
            }
        } catch (SQLException e) {
            System.out.println(e);

                    }  
    return list;
}

public ArrayList<Product> getAllProductByPriceFromTo(String priceFrom, String priceTo, User userAccount) {
    xSql = "select * from `Product` p "
         + "where p.price between ? and ? "
         + "and not exists (select 1 from Correspond c where c.pId = p.id) "
         + "and p.createdBy <> ?";
    try {
        ps = con.prepareStatement(xSql);
        ps.setString(1, priceFrom);
        ps.setString(2, priceTo);
        ps.setInt(3, userAccount.getUserId());
        rs = ps.executeQuery();
        while (rs.next()) {
            list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getBoolean(4), rs.getInt(5), rs.getString(6), rs.getDouble(7), rs.getDouble(8), rs.getString(9), rs.getBoolean(10), rs.getString(11), rs.getBoolean(12), rs.getString(13), rs.getBoolean(14), rs.getInt(15), rs.getTimestamp(16), rs.getTimestamp(17), rs.getTimestamp(18)));

        }
        return list;
    }

    public ArrayList<Product> getAllProductByPriceFromTo(String priceFrom, String priceTo, User userAccount) {
        xSql = "select * from `Product` p "
                + "where p.price between ? and ? "
                + "and not exists (select 1 from Correspond c where c.pId = p.pId) "
                + "and p.createdBy <> ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setString(1, priceFrom);
            ps.setString(2, priceTo);
            ps.setInt(3, userAccount.getUserId());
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

    public Product getProductInformation(String pid) {

        xSql = "select * from product\n"
                + "where id = ?;";

        try {
            ps = con.prepareStatement(xSql);
            ps.setString(1, pid);
            rs = ps.executeQuery();
            while (rs.next()) {
                return new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getBoolean(4), rs.getInt(5), rs.getString(6), rs.getDouble(7), rs.getDouble(8), rs.getString(9), rs.getBoolean(10), rs.getString(11), rs.getBoolean(12), rs.getString(13), rs.getBoolean(14), rs.getInt(15), rs.getTimestamp(16), rs.getTimestamp(17), rs.getTimestamp(18));
            }

        } catch (Exception e) {
            System.out.println(e);
        }
        return null;
    }

    public ArrayList<Product> getAllProductBySearching(String productName, String priceFrom, String priceTo, String type) {
        int paramIndex = 1;
        xSql = "SELECT * FROM Product WHERE 1=1";

        if (!productName.isEmpty()) {
            xSql += " AND Product.name LIKE ?";
        }

//        if (!priceFrom.isEmpty() && !priceTo.isEmpty()) {
//            xSql += " AND Product.price BETWEEN ? AND ?";
//        }
        if (!priceFrom.isEmpty()) {
            xSql += " AND Product.price >= ?";
        }

        if (!priceTo.isEmpty()) {
            xSql += " AND Product.price <= ?";
        }

        if (!type.isEmpty()) {
            xSql += " AND Product.type = ?";
        }

        try {
            ps = con.prepareStatement(xSql);
            if (!productName.isEmpty()) {
                ps.setString(paramIndex, '%' + productName + '%');
                paramIndex++;
            }
//            if (!priceFrom.isEmpty() && !priceTo.isEmpty()) {
//                ps.setString(paramIndex, priceFrom);
//                paramIndex++;
//                ps.setString(paramIndex, priceTo);
//                paramIndex++;
//            }
            if (!priceFrom.isEmpty()) {
                Double priceFromDouble = Double.parseDouble(priceFrom);
                ps.setDouble(paramIndex, priceFromDouble);
                paramIndex++;
            }

            if (!priceTo.isEmpty()) {
                Double priceToDouble = Double.parseDouble(priceTo);
                ps.setDouble(paramIndex, priceToDouble);
                paramIndex++;
            }
            if (!type.isEmpty()) {
                System.out.println(paramIndex);
                ps.setString(paramIndex, type);
            }
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getBoolean(4), rs.getInt(5), rs.getString(6), rs.getDouble(7), rs.getDouble(8), rs.getString(9), rs.getBoolean(10), rs.getString(11), rs.getBoolean(12), rs.getString(13), rs.getBoolean(14), rs.getInt(15), rs.getTimestamp(16), rs.getTimestamp(17), rs.getTimestamp(18)));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;

    }

     public ArrayList<Product> getAllProductBySearching(String productName, String priceFrom, String priceTo, String type, User userAccount) {
        int paramIndex = 1;
        xSql = "SELECT * FROM `Product` p WHERE 1=1";

        if (!productName.isEmpty()) {
            xSql += " AND p.name LIKE ?";
        }

        if (!priceFrom.isEmpty()) {
            xSql += " AND p.price >= ?";
        }

        if (!priceTo.isEmpty()) {
            xSql += " AND p.price <= ?";
        }

        if (!type.isEmpty()) {
            xSql += " AND p.type = ?";
        }

         xSql += " AND not exists (select 1 from Correspond c where c.pId = p.id)";
         xSql += " AND p.createdBy <> ?";
        try {

            ps = con.prepareStatement(xSql);
            if (!productName.isEmpty()) {
                ps.setString(paramIndex, '%' + productName + '%');
                paramIndex++;
            }

            if (!priceFrom.isEmpty()) {
                Double priceFromDouble = Double.parseDouble(priceFrom);
                ps.setDouble(paramIndex, priceFromDouble);
                paramIndex++;
            }

            if (!priceTo.isEmpty()) {
                Double priceToDouble = Double.parseDouble(priceTo);
                ps.setDouble(paramIndex, priceToDouble);
                paramIndex++;
            }
            if (!type.isEmpty()) {
                System.out.println(paramIndex);
                ps.setString(paramIndex, type);
                paramIndex++;
            }
            ps.setInt(paramIndex, userAccount.getUserId());
            
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getBoolean(4), rs.getInt(5), rs.getString(6), rs.getDouble(7), rs.getDouble(8), rs.getString(9), rs.getBoolean(10), rs.getString(11), rs.getBoolean(12), rs.getString(13), rs.getBoolean(14), rs.getInt(15), rs.getTimestamp(16), rs.getTimestamp(17), rs.getTimestamp(18)));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;

    }

    public static void main(String[] args) {
        ProductDAO dao = new ProductDAO();
//        ArrayList<Product> pdList = dao.getAllProduct("1", 100);
            UserDAO userdao = new UserDAO();
        User user = userdao.getUserbyId(1);
        ArrayList<Product> pdList = dao.getAllProductBySpecificType("Tài khoản", user);
//        ArrayList<Product> pdList = dao.getAllProduct();
        for (Product product : pdList) {
            System.out.println(product);
        }
//        Product pd = dao.getProductInformation("1");
//        System.out.println(pd);

//    OrderDAO orderdao = new OrderDAO();
//    int status = 2; //Đã thanh toán, "Chờ xác nhận" từ phía người mua
//        orderdao.createNewBuyOrder(user, pd, "benmua7", status);//chèn bản ghi vào bảng order và correspond
//
//        Order newestOrder = orderdao.getLastestBuyOrder(user);
//        System.out.println(newestOrder);
    }

}
