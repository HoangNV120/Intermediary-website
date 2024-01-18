<%-- 
    Document   : loginPage
    Created on : Jan 3, 2024, 12:47:59 AM
    Author     : User
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>TRANG ĐĂNG NHẬP</title>
        <link
            href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
            rel="stylesheet"
            integrity="sha384-T3c6CoIi6uLrA9TneNEoa7RxnatzjcDSCmG1MXxSR1GAsXEV/Dwwykc2MPK8M2HN"
            crossorigin="anonymous"
            />
        <link rel="stylesheet" href="./style_CSS/loginPage.css"/>
    </head>
    <body>


        <form action="loginPageController" method="post" onsubmit="return validateCaptcha()">
            <h1>Đăng nhập</h1>
            <p>${mess}</p>
            <div class="mb-3">
                <label for="exampleInputEmail1" class="form-label">Email address</label>
                <input type="text" name="username" class="form-control" value="${userNameValue}" id="exampleInputEmail1" aria-describedby="emailHelp">
                <div id="emailHelp" class="form-text">We'll never share your email with anyone else.</div>
            </div>
            <div class="mb-3">
                <label for="exampleInputPassword1" class="form-label">Password</label>
                <input type="password" name="password" class="form-control" value="${passwordValue}" id="exampleInputPassword1">
            </div>
            <div id="captcha"></div>
            Nhập mã trên <input type="text" name="captcha_input"><br>
            <button type="submit" class="btn btn-primary">Submit</button>
            <div>
                <button>Đăng ký</button>
                <button>Quên mật khẩu</button>
            </div>
        </form>
        <script>
            // Hàm tạo mã Captcha
            function generateCaptcha() {
                var captcha = '';
                var characters = 'ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789';
                for (var i = 0; i < 6; i++) {
                    captcha += characters.charAt(Math.floor(Math.random() * characters.length));
                }
                document.getElementById('captcha').textContent = captcha;
            }

            // Gọi hàm tạo captcha khi trang được load
            window.onload = generateCaptcha;

            // Hàm kiểm tra Captcha trước khi submit
            function validateCaptcha() {
                var captchaInput = document.getElementsByName('captcha_input')[0].value;
                var captchaCode = document.getElementById('captcha').textContent;

                if (captchaInput === captchaCode) {
                    // Mã captcha chính xác
                    return true;
                } else {
                    // Mã captcha không chính xác
                    alert("Mã captcha không đúng. Vui lòng thử lại.");
                    generateCaptcha(); // Tạo lại mã captcha mới
                    return false;
                }
            }
        </script>
        <script
            src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"
            integrity="sha384-C6RzsynM9kWDrMNeT87bh95OGNyZPhcTNXj1NW7RuBCsyN/o0jlpcV8Qyq46cDfL"
            crossorigin="anonymous"
        ></script>
    </body>
</html>
