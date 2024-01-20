/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import javax.mail.*;
import javax.mail.internet.*;
import java.util.Properties;

/**
 *
 * @author ADMIN
 */
public class SendEmail {

    public static void sendOTP(String toEmail, String otp) {
        // Thông tin tài khoản email
        // account: intermediaryssytem1755@gmail.com
        // password: dhml xuky bjle gfzx
        String username = "intermediarysystem1755@gmail.com";
        String password = "dhml xuky bjle gfzx";

        // Cấu hình properties cho việc gửi email qua SMTP
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        // Tạo phiên gửi email
//        Session session = Session.getInstance(props, new Authenticator() {
//            @Override
//            protected PasswordAuthentication getPasswordAuthentication() {
//                return new PasswordAuthentication(username, password);
//            }
//        });
        
       Authenticator auth = new Authenticator(){
           protected PasswordAuthentication getPasswordAuthentication(){
               return new PasswordAuthentication(username, password);
           }
       };
           Session session = Session.getInstance(props, auth);

        try {
            // Tạo đối tượng MimeMessage
            Message message = new MimeMessage(session);

            // Thiết lập thông tin người gửi, người nhận, và nội dung email
            message.setFrom(new InternetAddress(username));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail,false));
            message.setSubject("Xác thực tài khoản tại hệ thống giao dịch trung gian TTSSG6");
            message.setText("Chào mừng bạn đến với bước đầu tiên trong việc đăng ký thành một thành viên mới. Đầu tiên bạn cần "
                    + "kích hoạt tài khoản của mình. Vui lòng không chia sẻ mã này với bất kỳ ai.\n"
                    + "Mã OTP của bạn là: " + otp);

            // Gửi email
            Transport.send(message);

            System.out.println("Email sent successfully!");

        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
      
}

