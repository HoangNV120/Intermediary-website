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
        <title>TRANG CHỦ</title>
        <link
            href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
            rel="stylesheet"
            integrity="sha384-T3c6CoIi6uLrA9TneNEoa7RxnatzjcDSCmG1MXxSR1GAsXEV/Dwwykc2MPK8M2HN"
            crossorigin="anonymous"
            />
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css"/>
        <link rel="stylesheet" href="./style_CSS/homePage.css">
    </head>
    <body>
        <div class="container header-top d-flex">
            <div class="header-bottom-left">
                <!----------------logo home page---------------->
                <div class="logo-home-page">
                    <i class="fas fa-balance-scale"></i>
                </div>
            </div>
            <h3 class="text-center">
                Chào mừng bạn đến với website giao dịch trung gian!
            </h3>

            <c:if test="${sessionScope.accountSession != null}">
                <div class="header-bottom-right">
                    <a href="#">Logo Profile</a>
                </div>
                <div class="header-bottom-right">
                    <a href="logoutController" class="btn btn-secondary">Đăng xuất</a>
                </div>
            </c:if>
            <c:if test="${sessionScope.accountSession == null}">
                <div class="header-bottom-right">
                    <a href="loginPageController" id="login-button" class="btn btn-primary">Đăng nhập</a>
                </div>
            </c:if>
        </div>

        <!-----------------------------add carousel - to transparent to other slide--------------------->
        <div id="carouselExampleCaptions" class="carousel slide">
            <div class="carousel-indicators">
                <button type="button" data-bs-target="#carouselExampleCaptions" data-bs-slide-to="0" class="active" aria-current="true" aria-label="Slide 1"></button>
                <button type="button" data-bs-target="#carouselExampleCaptions" data-bs-slide-to="1" aria-label="Slide 2"></button>
                <button type="button" data-bs-target="#carouselExampleCaptions" data-bs-slide-to="2" aria-label="Slide 3"></button>
            </div>
            <div class="carousel-inner container">
                <div class="carousel-item active">
                    <img src="./logo_icon_blabla/wallpaper4k_dawn.jpg" class="d-block w-100" alt="...">
                    <div class="carousel-caption d-none d-md-block">
                        <div class="container header-bottom">
                            <div class="header-bottom-center">
                                    <c:if test="${sessionScope.accountSession != null}">
                                        <!-----------------nav-bar----------------->
                                        <nav class="nav nav-pills nav-fill">
                                            <a class="nav-link active" aria-current="page" href="#">Trang chủ</a>
                                            <a class="nav-link" href="#">Đơn hàng</a>
                                            <a class="nav-link" href="#">Giao dịch</a>
                                            <a class="nav-link disabled" aria-disabled="true">Disabled</a>
                                        </nav>
                                    </c:if>
                                    <c:if test="${sessionScope.accountSession == null}">
                                        <!-----------------nav-bar----------------->
                                        <nav class="nav nav-pills nav-fill">
                                            <a class="nav-link active" aria-current="page" href="#">Trang chủ</a>
<!--                                            <a class="nav-link" href="#">Đơn hàng</a>
                                            <a class="nav-link" href="#">Giao dịch</a>
                                            <a class="nav-link disabled" aria-disabled="true">Disabled</a>-->
                                        </nav>
                                    </c:if>
                            </div>
                        </div>
                        <div class="d-flex container" style="">
                            <div class="card card-item" style="width: 15rem;">
                                <img src="./logo_icon_blabla/wallpaper4k.jpg" class="card-img-top" alt="Đây là gì á?">
                                <div class="card-body">
                                    <h5 class="card-title">Card-title</h5>
                                    <p class="card-text">Lorem ipsum dolor sit amet consectetur adipisicing elit. Velit vero, repellat omnis rerum deleniti nostrum facilis iste eos laboriosam et cupiditate consequatur, tenetur ab temporibus adipisci dolorum eius beatae. A!</p>
                                    <a href="#" class="btn btn-primary">Click vào đi</a>
                                </div>
                            </div>
                            <div class="card card-item" style="width: 15rem;">
                                <img src="./logo_icon_blabla/wallpaper4k.jpg" class="card-img-top" alt="Đây là gì á?">
                                <div class="card-body">
                                    <h5 class="card-title">Card-title</h5>
                                    <p class="card-text">Lorem ipsum dolor sit amet consectetur adipisicing elit. Velit vero, repellat omnis rerum deleniti nostrum facilis iste eos laboriosam et cupiditate consequatur, tenetur ab temporibus adipisci dolorum eius beatae. A!</p>
                                    <a href="#" class="btn btn-primary">Click vào đi</a>
                                </div>
                            </div>
                            <div class="card card-item" style="width: 15rem;">
                                <img src="./logo_icon_blabla/wallpaper4k.jpg" class="card-img-top" alt="Đây là gì á?">
                                <div class="card-body">
                                    <h5 class="card-title">Card-title</h5>
                                    <p class="card-text">Lorem ipsum dolor sit amet consectetur adipisicing elit. Velit vero, repellat omnis rerum deleniti nostrum facilis iste eos laboriosam et cupiditate consequatur, tenetur ab temporibus adipisci dolorum eius beatae. A!</p>
                                    <a href="#" class="btn btn-primary">Click vào đi</a>
                                </div>
                            </div>
                            <div class="card card-item" style="width: 15rem;">
                                <img src="./logo_icon_blabla/wallpaper4k.jpg" class="card-img-top" alt="Đây là gì á?">
                                <div class="card-body">
                                    <h5 class="card-title">Card-title</h5>
                                    <p class="card-text">Lorem ipsum dolor sit amet consectetur adipisicing elit. Velit vero, repellat omnis rerum deleniti nostrum facilis iste eos laboriosam et cupiditate consequatur, tenetur ab temporibus adipisci dolorum eius beatae. A!</p>
                                    <a href="#" class="btn btn-primary">Click vào đi</a>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
                <div class="carousel-item">
                    <img src="./logo_icon_blabla/wallpaper4k_nature.jpg" class="d-block w-100" alt="...">
                    <div class="carousel-caption d-none d-md-block">
                        <div class="container header-bottom">
                            <div class="header-bottom-center">
                                    <c:if test="${sessionScope.accountSession != null}">
                                        <!-----------------nav-bar----------------->
                                        <nav class="nav nav-pills nav-fill">
                                            <a class="nav-link active" aria-current="page" href="#">Trang chủ</a>
                                            <a class="nav-link" href="#">Đơn hàng</a>
                                            <a class="nav-link" href="#">Giao dịch</a>
                                            <a class="nav-link disabled" aria-disabled="true">Disabled</a>
                                        </nav>
                                    </c:if>
                                    <c:if test="${sessionScope.accountSession == null}">
                                        <!-----------------nav-bar----------------->
                                        <nav class="nav nav-pills nav-fill">
                                            <a class="nav-link active" aria-current="page" href="#">Trang chủ</a>
<!--                                            <a class="nav-link" href="#">Đơn hàng</a>
                                            <a class="nav-link" href="#">Giao dịch</a>
                                            <a class="nav-link disabled" aria-disabled="true">Disabled</a>-->
                                        </nav>
                                    </c:if>
                            </div>
                        </div>
                        <div class="d-flex" style="">
                            <div class="card card-item" style="width: 15rem;">
                                <img src="./logo_icon_blabla/wallpaper4k.jpg" class="card-img-top" alt="Đây là gì á?">
                                <div class="card-body">
                                    <h5 class="card-title">Card-title</h5>
                                    <p class="card-text">Lorem ipsum dolor sit amet consectetur adipisicing elit. Velit vero, repellat omnis rerum deleniti nostrum facilis iste eos laboriosam et cupiditate consequatur, tenetur ab temporibus adipisci dolorum eius beatae. A!</p>
                                    <a href="#" class="btn btn-primary">Click vào đi</a>
                                </div>
                            </div>
                            <div class="card card-item" style="width: 15rem;">
                                <img src="./logo_icon_blabla/wallpaper4k.jpg" class="card-img-top" alt="Đây là gì á?">
                                <div class="card-body">
                                    <h5 class="card-title">Card-title</h5>
                                    <p class="card-text">Lorem ipsum dolor sit amet consectetur adipisicing elit. Velit vero, repellat omnis rerum deleniti nostrum facilis iste eos laboriosam et cupiditate consequatur, tenetur ab temporibus adipisci dolorum eius beatae. A!</p>
                                    <a href="#" class="btn btn-primary">Click vào đi</a>
                                </div>
                            </div>
                            <div class="card card-item" style="width: 15rem;">
                                <img src="./logo_icon_blabla/wallpaper4k.jpg" class="card-img-top" alt="Đây là gì á?">
                                <div class="card-body">
                                    <h5 class="card-title">Card-title</h5>
                                    <p class="card-text">Lorem ipsum dolor sit amet consectetur adipisicing elit. Velit vero, repellat omnis rerum deleniti nostrum facilis iste eos laboriosam et cupiditate consequatur, tenetur ab temporibus adipisci dolorum eius beatae. A!</p>
                                    <a href="#" class="btn btn-primary">Click vào đi</a>
                                </div>
                            </div>
                            <div class="card card-item" style="width: 15rem;">
                                <img src="./logo_icon_blabla/wallpaper4k.jpg" class="card-img-top" alt="Đây là gì á?">
                                <div class="card-body">
                                    <h5 class="card-title">Card-title</h5>
                                    <p class="card-text">Lorem ipsum dolor sit amet consectetur adipisicing elit. Velit vero, repellat omnis rerum deleniti nostrum facilis iste eos laboriosam et cupiditate consequatur, tenetur ab temporibus adipisci dolorum eius beatae. A!</p>
                                    <a href="#" class="btn btn-primary">Click vào đi</a>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
                <div class="carousel-item">
                    <img src="./logo_icon_blabla/wallpaper4k_universe.jpg" class="d-block w-100" alt="...">
                    <div class="carousel-caption d-none d-md-block">
                        <div class="container header-bottom">
                            <div class="header-bottom-center">
                                    <c:if test="${sessionScope.accountSession != null}">
                                        <!-----------------nav-bar----------------->
                                        <nav class="nav nav-pills nav-fill">
                                            <a class="nav-link active" aria-current="page" href="#">Trang chủ</a>
                                            <a class="nav-link" href="#">Đơn hàng</a>
                                            <a class="nav-link" href="#">Giao dịch</a>
                                            <a class="nav-link disabled" aria-disabled="true">Disabled</a>
                                        </nav>
                                    </c:if>
                                    <c:if test="${sessionScope.accountSession == null}">
                                        <!-----------------nav-bar----------------->
                                        <nav class="nav nav-pills nav-fill">
                                            <a class="nav-link active" aria-current="page" href="#">Trang chủ</a>
<!--                                            <a class="nav-link" href="#">Đơn hàng</a>
                                            <a class="nav-link" href="#">Giao dịch</a>
                                            <a class="nav-link disabled" aria-disabled="true">Disabled</a>-->
                                        </nav>
                                    </c:if>
                            </div>
                        </div>
                        <div class="d-flex" style="">
                            <div class="card card-item" style="width: 15rem;">
                                <img src="./logo_icon_blabla/wallpaper4k.jpg" class="card-img-top" alt="Đây là gì á?">
                                <div class="card-body">
                                    <h5 class="card-title">Card-title</h5>
                                    <p class="card-text">Lorem ipsum dolor sit amet consectetur adipisicing elit. Velit vero, repellat omnis rerum deleniti nostrum facilis iste eos laboriosam et cupiditate consequatur, tenetur ab temporibus adipisci dolorum eius beatae. A!</p>
                                    <a href="#" class="btn btn-primary">Click vào đi</a>
                                </div>
                            </div>
                            <div class="card card-item" style="width: 15rem;">
                                <img src="./logo_icon_blabla/wallpaper4k.jpg" class="card-img-top" alt="Đây là gì á?">
                                <div class="card-body">
                                    <h5 class="card-title">Card-title</h5>
                                    <p class="card-text">Lorem ipsum dolor sit amet consectetur adipisicing elit. Velit vero, repellat omnis rerum deleniti nostrum facilis iste eos laboriosam et cupiditate consequatur, tenetur ab temporibus adipisci dolorum eius beatae. A!</p>
                                    <a href="#" class="btn btn-primary">Click vào đi</a>
                                </div>
                            </div>
                            <div class="card card-item" style="width: 15rem;">
                                <img src="./logo_icon_blabla/wallpaper4k.jpg" class="card-img-top" alt="Đây là gì á?">
                                <div class="card-body">
                                    <h5 class="card-title">Card-title</h5>
                                    <p class="card-text">Lorem ipsum dolor sit amet consectetur adipisicing elit. Velit vero, repellat omnis rerum deleniti nostrum facilis iste eos laboriosam et cupiditate consequatur, tenetur ab temporibus adipisci dolorum eius beatae. A!</p>
                                    <a href="#" class="btn btn-primary">Click vào đi</a>
                                </div>
                            </div>
                            <div class="card card-item" style="width: 15rem;">
                                <img src="./logo_icon_blabla/wallpaper4k.jpg" class="card-img-top" alt="Đây là gì á?">
                                <div class="card-body">
                                    <h5 class="card-title">Card-title</h5>
                                    <p class="card-text">Lorem ipsum dolor sit amet consectetur adipisicing elit. Velit vero, repellat omnis rerum deleniti nostrum facilis iste eos laboriosam et cupiditate consequatur, tenetur ab temporibus adipisci dolorum eius beatae. A!</p>
                                    <a href="#" class="btn btn-primary">Click vào đi</a>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
            <button class="carousel-control-prev" type="button" data-bs-target="#carouselExampleCaptions" data-bs-slide="prev">
                <span class="carousel-control-prev-icon" aria-hidden="true"></span>
                <span class="visually-hidden">Previous</span>
            </button>
            <button class="carousel-control-next" type="button" data-bs-target="#carouselExampleCaptions" data-bs-slide="next">
                <span class="carousel-control-next-icon" aria-hidden="true"></span>
                <span class="visually-hidden">Next</span>
            </button>
        </div>
        <!---------------------------------------------------------------------------------->

        <script
            src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"
            integrity="sha384-C6RzsynM9kWDrMNeT87bh95OGNyZPhcTNXj1NW7RuBCsyN/o0jlpcV8Qyq46cDfL"
            crossorigin="anonymous"
        ></script>
        <script>

        </script>
    </body>
</html>
