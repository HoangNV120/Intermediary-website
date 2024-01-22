<%-- 
    Document   : ConfirmSignupOTP
    Created on : Jan 21, 2024, 11:36:32 AM
    Author     : ADMIN
--%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Confirm your OTP</title>
    </head>
    <body>
        <form action="verification" method="post">
        <p> Chúng tôi đã tiến hành gửi mã OTP đến tài khoản email ${requestScope.emailValue}. <br/> 
            Bạn hãy kiểm tra và vui lòng xác nhận OTP ở trường bên dưới. <br/>
            <input type="text" name="otp" value="" required>
            <button type="submit" name="confirm">Confirm</button>
            <br/>
        <p> ${requestScope.message} </p>
        </form>
        <p>Hãy yêu cầu gửi lại tại <a href="verification">đây</a>
    </body>
</html>
