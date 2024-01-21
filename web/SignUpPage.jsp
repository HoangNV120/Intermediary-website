<%-- 
    Document   : SignUpPage
    Created on : Jan 15, 2024, 11:13:38 PM
    Author     : User
--%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <meta http-equiv="X-UA-Compatible" content="IE=edge" />
        <meta name="viewport" content="width=device-width, initial-scale=1.0" />
        <meta name="author" content="Aldi Duzha" />
        <meta name="description" content="Free Bulma Login Template, part of Awesome Bulma Templates" />
        <meta name="keywords" content="bulma, login, page, website, template, free, awesome" />
        <link rel="canonical" href="https://aldi.github.io/bulma-login-template/" />
        <title>TRANG ĐĂNG KÝ</title>
        <link href="https://fonts.googleapis.com/css?family=Quicksand" rel="stylesheet" />
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bulma@0.9.0/css/bulma.min.css" />
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bulma-social@1/bin/bulma-social.min.css" />
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/@fortawesome/fontawesome-free@5.13.0/css/all.min.css" />
        <link
            href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
            rel="stylesheet"
            integrity="sha384-T3c6CoIi6uLrA9TneNEoa7RxnatzjcDSCmG1MXxSR1GAsXEV/Dwwykc2MPK8M2HN"
            crossorigin="anonymous"
            />
        <link rel="stylesheet" href="./style_CSS/signUp.css">
    </head>
    <body>
        <section class="hero is-fullheight">
            <div class="hero-body">
                <div class="container has-text-centered">
                    <div class="column is-4 is-offset-4">
                        <div class="box">
                            <p class="subtitle is-4"></p>
                            <form action="loginPageController" method="post" onsubmit="return validateCaptcha()">
                                <h1>Đăng nhập</h1>
                                <p>${mess}</p>
                                <div class="field">
                                    <p class="control has-icons-left has-icons-right">
                                        <input class="input is-medium" type="text" placeholder="Tên đăng nhập" name="username" value="${userNameValue}"/>
                                        <span class="icon is-medium is-left">
                                            <i class="fas fa-envelope"></i>
                                        </span>
                                        <span class="icon is-medium is-right">
                                            <i class="fas fa-check"></i>
                                        </span>
                                    </p>
                                </div>
                                <div class="field">
                                    <p class="control has-icons-left">
                                        <input class="input is-medium" type="password" placeholder="Mật khẩu" name="password" value="${passwordValue}"/>
                                        <span class="icon is-small is-left">
                                            <i class="fas fa-lock"></i>
                                        </span>
                                    </p>
                                </div>
                                <div class="field">
                                    <p class="control has-icons-left">
                                        <input class="input is-medium" type="password" placeholder="Nhập Lại Mật khẩu" name="re-password" value="${passwordValue}"/>
                                        <span class="icon is-small is-left">
                                            <i class="fas fa-lock"></i>
                                        </span>
                                    </p>

                                </div>
                                <div class="field">
                                    <p class="control has-icons-left">
                                        <input class="input is-medium" type="email" placeholder="Nhập Email" name="email" value=""/>
                                        <span class="icon is-small is-left">
                                            <i class="fas fa-envelope"></i>
                                        </span>
                                    </p>
                                </div>
                                <div class="container d-flex">
                                    <div class="container" id="captcha"></div>
                                    <div class="reloadCptch"> 
                                        <i class="fa-solid fa-rotate" id="reloadCaptcha"></i>
                                    </div>
                                </div> 
                                <div>
                                    <input class="input" id="captchaInput" type="text" name="captcha_input" placeholder="Nhập mã captcha">
                                </div>
                                <button class="button is-block is-info is-large is-fullwidth" type="submit">Đăng Ký</button><br/>
                                   
                                <div>Nếu đã có tài khoản, hãy đăng nhập tại <a href="LoginPage.jsp">đây</a></div>
                            </form>
                            <button id="signup">Đăng ký</button>
                            <button>Quên mật khẩu</button>  
                        </div>
                    </div>
                </div>
            </div>
        </section>

        <script>

//sự kiện khi click vào sign up button
            document.getElementById("signup").addEventListener('click', function () {
                window.location.href = 'signUpPageController';
            });

//setTimeOut (exp) cho captcha trên nếu người dùng không nhập captcha đó trong vòng 15 giây
            setTimeout(function () {//thay vì remove captcha cũ ở local thì đổi nó sang captcha mới, và hiển thị lại html
                refreshCaptcha();
            }, 10000);

// Sự kiện click vào nút reload captcha
            document.getElementById("reloadCaptcha").addEventListener('click', function () {
                refreshCaptcha();
            });

//lấy captcha từ servlet
            let captchaOrigin = '<%= session.getAttribute("captcha") %>';
            document.getElementById("captcha").innerHTML = captchaOrigin;

//đưa captcha trên vào localStorage
            localStorage.setItem('captchaLocal', captchaOrigin);

//refresh captcha và đồng thời đưa captcha đó (nhấn nút reload captcha) vào localStorage để đồng bộ
            function refreshCaptcha() {
                var captcha = "";
                var characters = "0ABCD2EFG8HI5JKL7MN6OP1QR4ST6UVW0XY7Za9bcdef3g8hijk1l9mno5p0qrs2tu4vwx3yz";
                for (var i = 0; i < 6; i++) {
                    captcha += characters.charAt(Math.floor(Math.random() * characters.length));
                }

//refresh:
// trước tiên set lại captcha ở localStorage
                localStorage.setItem('captchaLocal', captcha);

//sau khi cập nhật captcha ở local thì lấy ra và hiển thị lại ở html      
                document.getElementById("captcha").innerHTML = localStorage.getItem('captchaLocal');
            }

            function validateCaptcha() {
                var input = document.getElementById("captchaInput").value;
                var storedCaptcha = localStorage.getItem('captchaLocal');

                if (storedCaptcha && input === storedCaptcha) {
// Thực hiện xác nhận captcha bằng Ajax
                    var xhr = new XMLHttpRequest();
                    xhr.open("POST", "CaptchaValidationServlet", true);
                    xhr.setRequestHeader("Content-type", "application/x-www-form-urlencoded");
                    xhr.onreadystatechange = function () {
                        if (xhr.readyState === 4 && xhr.status === 200) {
                            var response = JSON.parse(xhr.responseText);
                            if (response.valid) {
// Xử lý khi captcha hợp lệ
//                                alert("Captcha hợp lệ!");
// Thực hiện các hành động khác sau khi captcha hợp lệ
                            } else {
                                refreshCaptcha();
                                alert("Captcha không hợp lệ!");
// Thực hiện các hành động khác khi captcha không hợp lệ
                            }
                        }
                    };
                    xhr.send("input=" + input);
                }

            }

        </script>
        <script>
            // Initialization for ES Users
            import { Input, Ripple, initMDB } from "mdb-ui-kit";

            initMDB({Input, Ripple});
        </script>
    </body>
</html>
