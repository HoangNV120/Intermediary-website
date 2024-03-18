/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import DAO.UserDAO;
import Model.User;
import java.util.HashMap;

/**
 *
 * @author User
 */
public class UserWalletMap {
    public HashMap<String, Double> walletMap = new HashMap<>();
    
    public void updateUserWalletMapByUsername(String username, double newBalance){
        walletMap.put(username, newBalance);
    }
    
    public HashMap<String, Double> getUserWalletMap(User user){
        //lay tu database
        UserDAO userDao = new UserDAO();
        double balance = userDao.getUserWalletByUsername(user.getUserName());
        walletMap.put(user.getUserName(), balance);
        return walletMap;
    }
}
