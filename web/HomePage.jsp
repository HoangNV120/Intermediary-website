<%-- 
    Document   : HomePage
    Created on : Jan 15, 2024, 10:41:45 PM
    Author     : User
--%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>ITS - Trang giao dịch trung gian</title>
        <link rel="icon" href="./logo_icon_blabla/ITS_logo_4.jpg">
        <link
            href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
            rel="stylesheet"
            integrity="sha384-T3c6CoIi6uLrA9TneNEoa7RxnatzjcDSCmG1MXxSR1GAsXEV/Dwwykc2MPK8M2HN"
            crossorigin="anonymous"
            />
        <link
            rel="stylesheet"
            href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css"
            />
        <link rel="stylesheet" href="./style_CSS/homePage.css">
    </head>
    <!------------------------------new body-------------------------------------->
    <body>
        <div class="header header-top d-flex bg-success">
            <div class="header-left">
                <div class="logo-home-page">
                    <a id="logo-homepage" class="fas fa-balance-scale" href="homepage" style="text-decoration: none; color: aqua">ITS</a> 
                </div>
            </div>
            <div class="header-center">
                <h1 class="text-white">GIAO DỊCH TRUNG GIAN</h1>
            </div>
            <div class="header-right">
                <c:if test="${sessionScope.accountSession == 1}">
                    <div class="dropdown">
                        <a href="#" class="d-flex align-items-center text-white text-decoration-none dropdown-toggle" data-bs-toggle="dropdown" aria-expanded="false">
                            <i id="iconuser" class="fa-solid fa-user"></i>
                        </a>
                        <ul class="dropdown-menu dropdown-menu-dark text-small shadow">
                            <li><a class="dropdown-item" href="#">Hồ Sơ</a></li>
                            <li><hr class="dropdown-divider"></li>
                            <li><a class="dropdown-item" href="logout">Đăng xuất</a></li>
                        </ul>
                    </div>
                </c:if>
                <c:if test="${sessionScope.accountSession == 0}">
                    <div class="dropdown">
                        <a href="#" class="d-flex align-items-center text-white text-decoration-none dropdown-toggle" data-bs-toggle="dropdown" aria-expanded="false">
                            <i id="iconuser" class="fa-solid fa-user"></i>
                        </a>
                        <ul class="dropdown-menu dropdown-menu-dark text-small shadow">
                            <li><a class="dropdown-item" href="profile">Hồ Sơ</a></li>
                            <li><hr class="dropdown-divider"></li>
                            <li><a class="dropdown-item" href="logout">Đăng xuất</a></li>
                        </ul>
                    </div>
                </c:if>
                <c:if test="${sessionScope.accountSession == null}">
                    <div class="login">
                        <a class="btn btn-primary" href="login">Đăng nhập</a>
                    </div>
                </c:if>
            </div>
        </div>
        <div class="header-bottom" style="border-radius: 0">
            <div class="header-bottom-center">
                <nav class="nav nav-pills nav-fill">
                    <a class="nav-link" href="#">Trang chủ</a>
                    <a class="nav-link" href="#">Đơn hàng</a>
                    <a class="nav-link" href="#">Giao dịch</a>
                    <a class="nav-link" href="#">Quản lý thanh toán</a>
                </nav>
            </div>
        </div>
        <div class="body-productlist container mb-3 mt-3">
            <div class="">
                <h3 class="text-center">Danh sách sản phẩm</h3>
                <div class="row">
                    <div class="col-md-3 col-6 d-flex justify-content-center">
                        <div class="card card-item">
                            <img
                                src="./logo_icon_blabla/wallpaper4k_universe.jpg"
                                class="card-img-top"
                                alt="..."
                                />
                            <div class="card-body">
                                <h5 class="card-title">Card-title</h5>
                                <p class="card-text">
                                    Lorem ipsum dolor sit amet consectetur adipisicing elit.
                                </p>
                                <a href="#" class="btn btn-primary">Click</a>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-3 col-6 d-flex justify-content-center">
                        <div class="card card-item">
                            <img
                                src="./logo_icon_blabla/wallpaper4k_universe.jpg"
                                class="card-img-top"
                                alt="..."
                                />
                            <div class="card-body">
                                <h5 class="card-title">Card-title</h5>
                                <p class="card-text">
                                    Lorem ipsum dolor sit amet consectetur adipisicing elit.
                                </p>
                                <a href="#" class="btn btn-primary">Click</a>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-3 col-6 d-flex justify-content-center">
                        <div class="card card-item">
                            <img
                                src="./logo_icon_blabla/wallpaper4k_universe.jpg"
                                class="card-img-top"
                                alt="..."
                                />
                            <div class="card-body">
                                <h5 class="card-title">Card-title</h5>
                                <p class="card-text">
                                    Lorem ipsum dolor sit amet consectetur adipisicing elit.
                                </p>
                                <a href="#" class="btn btn-primary">Click</a>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-3 col-6 d-flex justify-content-center">
                        <div class="card card-item">
                            <img
                                src="./logo_icon_blabla/wallpaper4k_universe.jpg"
                                class="card-img-top"
                                alt="..."
                                />
                            <div class="card-body">
                                <h5 class="card-title">Card-title</h5>
                                <p class="card-text">
                                    Lorem ipsum dolor sit amet consectetur adipisicing elit.
                                </p>
                                <a href="#" class="btn btn-primary">Click</a>
                            </div>
                        </div>
                    </div>
                </div>
                <div class="row">
                    <div class="col-md-3 col-6 d-flex justify-content-center">
                        <div class="card card-item">
                            <img
                                src="./logo_icon_blabla/wallpaper4k_universe.jpg"
                                class="card-img-top"
                                alt="..."
                                />
                            <div class="card-body">
                                <h5 class="card-title">Card-title</h5>
                                <p class="card-text">
                                    Lorem ipsum dolor sit amet consectetur adipisicing elit.
                                </p>
                                <a href="#" class="btn btn-primary">Click</a>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-3 col-6 d-flex justify-content-center">
                        <div class="card card-item">
                            <img
                                src="./logo_icon_blabla/wallpaper4k_universe.jpg"
                                class="card-img-top"
                                alt="..."
                                />
                            <div class="card-body">
                                <h5 class="card-title">Card-title</h5>
                                <p class="card-text">
                                    Lorem ipsum dolor sit amet consectetur adipisicing elit.
                                </p>
                                <a href="#" class="btn btn-primary">Click</a>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-3 col-6 d-flex justify-content-center">
                        <div class="card card-item">
                            <img
                                src="./logo_icon_blabla/wallpaper4k_universe.jpg"
                                class="card-img-top"
                                alt="..."
                                />
                            <div class="card-body">
                                <h5 class="card-title">Card-title</h5>
                                <p class="card-text">
                                    Lorem ipsum dolor sit amet consectetur adipisicing elit.
                                </p>
                                <a href="#" class="btn btn-primary">Click</a>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-3 col-6 d-flex justify-content-center">
                        <div class="card card-item">
                            <img
                                src="./logo_icon_blabla/wallpaper4k_universe.jpg"
                                class="card-img-top"
                                alt="..."
                                />
                            <div class="card-body">
                                <h5 class="card-title">Card-title</h5>
                                <p class="card-text">
                                    Lorem ipsum dolor sit amet consectetur adipisicing elit.
                                </p>
                                <a href="#" class="btn btn-primary">Click</a>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        <div class="footer container">
            <h6 class="text-center">Copyright <i class="fa-regular fa-copyright"></i> ITS 2024 | All Rights Reserved.</h6>
        </div>
        <script
            src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"
            integrity="sha384-C6RzsynM9kWDrMNeT87bh95OGNyZPhcTNXj1NW7RuBCsyN/o0jlpcV8Qyq46cDfL"
            crossorigin="anonymous"
        ></script>
        <script>
            document.addEventListener("DOMContentLoaded", function () {
                let navLinks = document.getElementsByClassName("nav-link");

                for (let i = 0; i < navLinks.length; i++) {
                    navLinks[i].addEventListener("click", function () {
                        // Xóa class "active" từ tất cả các phần tử có tên nav-link
                        for (let j = 0; j < navLinks.length; j++) {
                            navLinks[j].classList.remove("active");
                        }

                        // Thêm class "active" vào phần tử được nhấn
                        this.classList.add("active");
                    });
                }
            });

        </script>
    </body>
</html>