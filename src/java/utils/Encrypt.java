/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import java.util.Random;

/**
 *
 * @author ADMIN
 */
public class Encrypt {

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
