/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.User;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public class UserDAO extends DBContext{
    PreparedStatement stm;
    ResultSet rs;
    ArrayList<User> list = new ArrayList<>();
    
    public User login(String accountName, String password) {
        try {
            String queryStatment = "SELECT * FROM User where User.username = ? and User.password = ?";
            stm = connect.prepareStatement(queryStatment);
            stm.setString(1, accountName);
            stm.setString(2, password);
            rs = stm.executeQuery();
            while(rs.next()){
                return new User(rs.getInt(1), rs.getTimestamp(2), rs.getTimestamp(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8), rs.getString(9), rs.getDouble(10), rs.getString(11), rs.getString(12), rs.getTimestamp(13));
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e);
        }
        return null;
    }
    
    public ArrayList<User> getAllUser(){
        String queryStatment = "SELECT * FROM User";
        try {
            stm = connect.prepareStatement(queryStatment);
            rs = stm.executeQuery();
            while (rs.next()) {
                list.add(new User(rs.getInt(1), rs.getTimestamp(2), rs.getTimestamp(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8), rs.getString(9), rs.getDouble(10), rs.getString(11), rs.getString(12), rs.getTimestamp(13)));
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e);
        }
        return list;
    }
    
    public boolean checkUserNameExist(String accountName){
        String queryStatment = "SELECT * FROM User where User.username = ?";
        try {
            stm = connect.prepareStatement(queryStatment);
            stm.setString(1, accountName);
            rs = stm.executeQuery();
            while (rs.next()) {
                return true;
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e);
        }
        return false;
    }
    
    public User getUser(String name, String pass){
        String Query = "select * from user where username = ? and password = ?";
        User user;
        try {
            stm = connect.prepareStatement(Query);
            stm.setString(1, name);
            stm.setString(2, pass);
            rs = stm.executeQuery();
            if(rs.next()){
                user = new User(rs.getInt(1),rs.getTimestamp(2), rs.getTimestamp(3), rs.getString(4),rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8), rs.getString(9), rs.getDouble(10), rs.getString(11), rs.getString(12),rs.getTimestamp(13));
                return user;
            }
        } catch (SQLException e) {
        }
        return null;
    }
    
    public static void main(String[] args) {
        UserDAO dao = new UserDAO();
//        ArrayList<User> userList = dao.getAllUser();
//        for (User obj : userList) {
//            System.out.println(obj);
//        }
        
//        User anUser = dao.login("u", "123");
//        System.out.println(anUser);
        User user = dao.getUser("johnwick","123123");
        System.out.println(user);
//        boolean checkUserNameExist = dao.checkUserNameExist("xx");
//        System.out.println(checkUserNameExist);
    }
    
    

}
