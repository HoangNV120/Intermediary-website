/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import java.security.MessageDigest;
import java.util.Random;
import org.apache.tomcat.util.codec.binary.Base64;

/**
 *
 * @author ADMIN
 */
public class Encrypt {
    
    public String toSHA1(String str) {
        String salt = "zdj?fkal29jdlf3ad@asd.d/a23";// Làm cho mật khẩu phức tap
        String result = null;

        str = str + salt;
        try {
            byte[] dataBytes = str.getBytes("UTF-8");
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            result = Base64.encodeBase64String(md.digest(dataBytes));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    public static String generateOTP() {
        int otpLength = 6;
        StringBuilder otp = new StringBuilder();

        Random r = new Random();
        for (int i = 0; i < otpLength; i++) {
            otp.append(r.nextInt(10));
        }
        
        return otp.toString();
    }
}
