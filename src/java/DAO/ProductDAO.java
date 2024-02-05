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
public class ProductDAO extends MyDAO{
    ArrayList<Product> list = new ArrayList<>();
    
    public ArrayList<Product> getAllProduct() {
        xSql = "select * from `Product`";
        try {
            ps = con.prepareStatement(xSql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getBoolean(5), rs.getInt(6), rs.getString(7), rs.getDouble(8), rs.getString(9), rs.getString(10), rs.getBoolean(11), rs.getInt(12), rs.getTimestamp(13), rs.getTimestamp(14), rs.getTimestamp(15)));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return list;
    }
    
    public static void main(String[] args) {
        ProductDAO dao = new ProductDAO();
        ArrayList<Product> pdList = dao.getAllProduct();
        for (Product product : pdList) {
            System.out.println(product);
        }
    }
}
