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

    public String getProductIdbyOrderId(String oId) {
        xSql = "		SELECT product.id\n"
                + "FROM `order`\n"
                + "JOIN correspond ON `order`.id = correspond.oId\n"
                + "JOIN product ON correspond.pId = product.id\n"
                + "where `order`.id = ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setString(1, oId);
            rs = ps.executeQuery();
            while (rs.next()) {
                return rs.getString(1);
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return null;
    }

    public ArrayList<Product> getAllProductByUserName(String username) {
        xSql = "SELECT * \n"
                + "FROM `Product` \n"
                + "WHERE `createdBy` = (SELECT `id` FROM `User` WHERE `username` = ?)";
        try {
            ps = con.prepareStatement(xSql);
            ps.setString(1, username);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getBoolean(4), rs.getInt(5), rs.getString(6), rs.getDouble(7), rs.getDouble(8), rs.getString(9), rs.getBoolean(10), rs.getString(11), rs.getBoolean(12), rs.getString(13), rs.getBoolean(14), rs.getInt(15), rs.getTimestamp(16), rs.getTimestamp(17), rs.getTimestamp(18)));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }

        return list;
    }

    public ArrayList<Product> getAllProduct() {
        xSql = "select * from `Product`";
        try {
            ps = con.prepareStatement(xSql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getBoolean(4), rs.getInt(5), rs.getString(6), rs.getDouble(7), rs.getString(8), rs.getString(9), rs.getBoolean(10), rs.getInt(11), rs.getTimestamp(12), rs.getTimestamp(13), rs.getTimestamp(14)));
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
                list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getBoolean(4), rs.getInt(5), rs.getString(6), rs.getDouble(7), rs.getString(8), rs.getString(9), rs.getBoolean(10), rs.getInt(11), rs.getTimestamp(12), rs.getTimestamp(13), rs.getTimestamp(14)));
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
                list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getBoolean(4), rs.getInt(5), rs.getString(6), rs.getDouble(7), rs.getString(8), rs.getString(9), rs.getBoolean(10), rs.getInt(11), rs.getTimestamp(12), rs.getTimestamp(13), rs.getTimestamp(14)));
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
                list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getBoolean(4), rs.getInt(5), rs.getString(6), rs.getDouble(7), rs.getString(8), rs.getString(9), rs.getBoolean(10), rs.getInt(11), rs.getTimestamp(12), rs.getTimestamp(13), rs.getTimestamp(14)));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;

    }

//    public void insertNewProduct(String name, String description, boolean feePayer,
//            boolean isPrivate, String hiddenField, double price, String contact, String type, boolean isDeleted, int createdBy) {
//        xSql = "INSERT INTO `Product` (`pId`, `name`, `description`, `feePayer`, `isPrivate`, `hiddenField`, `price`, `contact`, `type`, `isDeleted`, `createdBy`)\n"
//                + "values (?,  ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);";
//        try {
//            ps = con.prepareStatement(xSql);
//            ps.setString(1, uuidString.generateUUID());
//            ps.setString(2, name);
//            ps.setString(3, description);
//            ps.setBoolean(4, feePayer);
//            ps.setBoolean(5, isPrivate);
//            ps.setString(6, hiddenField);
//            ps.setDouble(7, price);
//            ps.setString(8, contact);
//            ps.setString(9, type);
//            ps.setBoolean(10, isDeleted);
//            ps.setInt(11, createdBy);
//            ps.executeUpdate();
//            ps.close();
//        } catch (Exception e) {
//            System.out.println(e);
//        }
//
//    }

    public void insertNewProduct(String name, double price, boolean benChiuPhi, String type, String description, String hiddenField, String contact, boolean isPrivate, int createdby, double fee) {
        xSql = "insert into product (id, name, price, feePayer, type, description, hiddenField, contact, isPrivate, createdBy,feeOnSuccess,isPurchased,updateable,isDeleted)\n"
                + "Value (\n"
                + "	?,?,?,?,?,?,?,?,?,?,?,?,?,?\n"
                + ")";
        try {
            ps = con.prepareStatement(xSql);
            ps.setString(1, uuidString.generateUUID());
            ps.setString(2, name);
            ps.setDouble(3, price);
            ps.setBoolean(4, benChiuPhi);
            ps.setString(5, type);
            ps.setString(6, description);
            ps.setString(7, hiddenField);
            ps.setString(8, contact);
            ps.setBoolean(9, isPrivate);
            ps.setInt(10, createdby);
            ps.setDouble(11, fee);
            ps.setString(12, "0");
            ps.setString(13, "1");
            ps.setString(14, "0");
            ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
        }
    }

    public ArrayList<Product> getAllSell(int id) {
        xSql = "select p.id,p.name,o.status,p.createdBy,p.contact,p.isPrivate,p.price,p.type from Product p\n"
                + "inner join correspond c on c.pId = p.id\n"
                + "inner join `Order` o on o.id = c.oId\n"
                + "where p.id = ?";

        try {
            ps = con.prepareStatement(xSql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Product(rs.getString(1), rs.getString(2), rs.getInt(6), rs.getDouble(7), rs.getString(5), rs.getString(8), rs.getInt(4), rs.getInt(3)));
            }
        } catch (Exception e) {
            System.out.println("error when query sell order: "+ e);
        }
        return list;
    }

    public static void main(String[] args) {
        ProductDAO dao = new ProductDAO();
//        ArrayList<Product> pdList = dao.getAllProduct("1", 100);
        UserDAO userdao = new UserDAO();
        User user = userdao.getUserbyId(1);
//        ArrayList<Product> pdList = dao.getAllProductBySpecificType("Tài khoản", user);
       Product pdList = dao.getProductInformation("11");
                   System.out.println(pdList);

        ArrayList<Product> l = dao.getAllSell(1);
        for (Product product : l) {
            System.out.println(product);
        }
//        ArrayList<Product> pdList = dao.getAllProduct();
//        for (Product product : pdList) {
//            System.out.println(product);
//        }
//        Product pd = dao.getProductInformation("1");
//        System.out.println(pd);

//    OrderDAO orderdao = new OrderDAO();
//    int status = 2; //Đã thanh toán, "Chờ xác nhận" từ phía người mua
//        orderdao.createNewBuyOrder(user, pd, "benmua7", status);//chèn bản ghi vào bảng order và correspond
//
//        Order newestOrder = orderdao.getLastestBuyOrder(user);

    }

}
