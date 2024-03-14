/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import java.util.HashMap;
import Model.User;
import java.util.Map;

/**
 *
 * @author User
 */
public class UserTokenMap {

    public void putUserToTokenMap(User user, String jwt) {
        HashMap<String, String> userTokenMap = new HashMap<>();
        // Lưu thông tin phiên đăng nhập vào HashMap
        userTokenMap.put(user.getUserName(), jwt);
    }

    //mỗi lần cần hiển thị wallet của 1 user, thì cần trước tiên cần so sánh token hiện tại với token đã có trong map 
    //(cái này đã được chèn vào khi người dùng login: username - token)
    //Nếu token trùng khớp thì dựa vào username ứng với token đó, lấy wallet by username
    //Và đưa kết quả vào map 
    
    //(và đương nhiên cần check token đã hết hạn hay chưa => hết hạn coi như token đó không được lấy để check username nữa)
    
    
    
    public String getUsernameByToken(String jwtToken) {
        JwtGenerator jwtGenerate = new JwtGenerator();
        HashMap<String, String> userTokenMap = new HashMap<>();
        //kiem tra xem token da het han chua
        boolean isTokenExp = jwtGenerate.isTokenExpired(jwtToken);
        if(isTokenExp){
            return null;
        }
        // Tìm username bằng jwtToken
        for (Map.Entry<String, String> entry : userTokenMap.entrySet()) {
            if (entry.getValue().equals(jwtToken)) {
                return entry.getKey(); // Trả về username khi tìm thấy jwtToken
            }
        }
        return null;
    }
    
//    public static void main(String[] args) {
//        UserTokenMap map = new UserTokenMap();
////        String username = map.getUsernameByToken("");
//    }

//    trường hợp token hết hạn thì cần refresh / hoặc remove token cũ và thêm mới
}
