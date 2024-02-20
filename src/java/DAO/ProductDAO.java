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
        int offset = (Integer.parseInt(page) - 1) * recordsPerPage;// xác định điểm bắt đầu của bản ghi tiếp theo
        //ví dụ: page hiện tại - page 1 => offset = 0 (bỏ qua 0 bản ghi đầu tiên) => hiển thị 10 bản ghi đầu ở page 1
        //       page hiện tại - page 2 => offset = 10 (bỏ qua 10 bản ghi đầu tiên) => hiển thị 10 bản ghi tiếp theo ở page 2 (tính từ bản ghi thứ 11)
        xSql = "select * from `Product` LIMIT ? OFFSET ?";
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

    public ArrayList<Product> getAllProductBySpecificType(String type, String page, int recordsPerPage) {
        int offset = (Integer.parseInt(page) - 1) * recordsPerPage;// xác định điểm bắt đầu của bản ghi tiếp theo
        //ví dụ: page hiện tại - page 1 => offset = 0 (bỏ qua 0 bản ghi đầu tiên) => hiển thị 10 bản ghi đầu ở page 1
        //       page hiện tại - page 2 => offset = 10 (bỏ qua 10 bản ghi đầu tiên) => hiển thị 10 bản ghi tiếp theo ở page 2 (tính từ bản ghi thứ 11)
        xSql = "select * from Product where Product.type = ? LIMIT ? OFFSET ?";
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

    public ArrayList<Product> getListProductOfAnUser() {
        xSql = "select user.id, user.username, user.fullname , user.wallet, product.pId, product.name, product.type, product.description \n"
                + "from user inner join product on user.id = product.createdBy\n"
                + "where user.id = ?;";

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
        return list;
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
        ArrayList<Product> pdList = dao.getAllProduct("2", 3);
        for (Product product : pdList) {
            System.out.println(product);
        }
    }
}
