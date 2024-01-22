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
        <link rel="stylesheet" href="./style_CSS/homePage.css">
    </head>
    <body>
        <div class="sticky">
            <div class="container header-top d-flex">
                <div class="header-bottom-left">
                    <img src="./logo_ITS_files/4244482-200.png">
                </div>
                <h3 class="text-center">
                    Chào mừng bạn đến với website giao dịch trung gian!
                </h3>

                <c:if test="${sessionScope.accountSession == 1}">
                    <div class="header-bottom-right">
                        <div class="dropdown">
                            <span>Icon</span>
                            <div class="dropdown-content">                         
                                <a>Hồ sơ cá nhân</a> <br>
                                <a href="LoginPage.jsp">Đăng xuất</a>                           
                            </div>
                        </div>
                    </div>
                </c:if>
                <c:if test="${sessionScope.accountSession == 0}">
                    <div class="header-bottom-right">
                        <div class="dropdown">
                            <span>Icon</span>
                            <div class="dropdown-content">                         
                                <a>Hồ sơ cá nhân</a> <br>
                                <a href="LoginPage.jsp">Đăng xuất</a>                           
                            </div>
                        </div>
                    </div>
                </c:if>
                <c:if test="${sessionScope.accountSession == null}">
                    <div class="header-bottom-right">
                        <a href="login">Đăng nhập</a>
                    </div>
                </c:if>
            </div>
        
        <div class="container header-bottom">
            <!-- <div class="header-bottom-left">
              Logo của page
            </div> -->
            <div class="header-bottom-center">
                <nav class="main-nav">

                    <c:if test="${sessionScope.accountSession == 1}">
                        <ul class="horizontal-nav">
                            <li><a href="#">Trang chủ</a></li>
                            <li><a href="#">Đơn hàng</a></li> <!-- trong đơn hàng có đơn bán/đơn mua -->
                            <li><a href="#">Giao dịch</a></li> 
                            <li><a href="#"></a></li>
                        </ul>
                    </c:if>
                    <c:if test="${sessionScope.accountSession == 0}">
                        <ul class="horizontal-nav">
                            <li><a href="#">Trang chủ</a></li>
                            <li><a href="#">Đơn hàng</a></li> <!-- trong đơn hàng có đơn bán/đơn mua -->
                            <li><a href="#">Giao dịch</a></li> 
                            <li><a href="#"></a></li>
                        </ul>
                    </c:if>
                    <c:if test="${sessionScope.accountSession == null}">
                        <div>ALO AdsdsO ALO</div>
                    </c:if>
                </nav>
            </div>
        </div>
        </div>
        <div class="container d-flex">
            <div class="card card-item" style="width: 15rem;">
                <img src="./logo_icon_blabla/wallpaper4k.jpg" class="card-img-top" alt="Đây là gì á?">
                <div class="card-body">
                    <h5 class="card-title">Logo các thứ</h5>
                    <p class="card-text">Lorem ipsum dolor sit amet consectetur adipisicing elit. Velit vero, repellat omnis rerum deleniti nostrum facilis iste eos laboriosam et cupiditate consequatur, tenetur ab temporibus adipisci dolorum eius beatae. A!</p>
                    <a href="#" class="btn btn-primary">Click vào đi</a>
                </div>
            </div>
            <div class="card card-item" style="width: 15rem;">
                <img src="./logo_icon_blabla/wallpaper4k.jpg" class="card-img-top" alt="Đây là gì á?">
                <div class="card-body">
                    <h5 class="card-title">Logo các thứ</h5>
                    <p class="card-text">Lorem ipsum dolor sit amet consectetur adipisicing elit. Velit vero, repellat omnis rerum deleniti nostrum facilis iste eos laboriosam et cupiditate consequatur, tenetur ab temporibus adipisci dolorum eius beatae. A!</p>
                    <a href="#" class="btn btn-primary">Click vào đi</a>
                </div>
            </div>
            <div class="card card-item" style="width: 15rem;">
                <img src="./logo_icon_blabla/wallpaper4k.jpg" class="card-img-top" alt="Đây là gì á?">
                <div class="card-body">
                    <h5 class="card-title">Logo các thứ</h5>
                    <p class="card-text">Lorem ipsum dolor sit amet consectetur adipisicing elit. Velit vero, repellat omnis rerum deleniti nostrum facilis iste eos laboriosam et cupiditate consequatur, tenetur ab temporibus adipisci dolorum eius beatae. A!</p>
                    <a href="#" class="btn btn-primary">Click vào đi</a>
                </div>
            </div>
            <div class="card card-item" style="width: 15rem;">
                <img src="./logo_icon_blabla/wallpaper4k.jpg" class="card-img-top" alt="Đây là gì á?">
                <div class="card-body">
                    <h5 class="card-title">Logo các thứ</h5>
                    <p class="card-text">Lorem ipsum dolor sit amet consectetur adipisicing elit. Velit vero, repellat omnis rerum deleniti nostrum facilis iste eos laboriosam et cupiditate consequatur, tenetur ab temporibus adipisci dolorum eius beatae. A!</p>
                    <a href="#" class="btn btn-primary">Click vào đi</a>
                </div>
            </div>
            <div class="card card-item" style="width: 15rem;">
                <img src="./logo_icon_blabla/wallpaper4k.jpg" class="card-img-top" alt="Đây là gì á?">
                <div class="card-body">
                    <h5 class="card-title">Logo các thứ</h5>
                    <p class="card-text">Lorem ipsum dolor sit amet consectetur adipisicing elit. Velit vero, repellat omnis rerum deleniti nostrum facilis iste eos laboriosam et cupiditate consequatur, tenetur ab temporibus adipisci dolorum eius beatae. A!</p>
                    <a href="#" class="btn btn-primary">Click vào đi</a>
                </div>
            </div>
        </div>

        <!-- Footer -->
        <footer class="text-center text-lg-start bg-body-tertiary text-muted">
            <!-- Section: Social media -->
            <section class="d-flex justify-content-center justify-content-lg-between p-4 border-bottom">
                <!-- Left -->
                <div class="me-5 d-none d-lg-block">
                    <span>Get connected with us on social networks:</span>
                </div>
                <!-- Left -->

                <!-- Right -->
                <div>
                    <a href="" class="me-4 text-reset">
                        <i class="fab fa-facebook-f"></i>
                    </a>
                    <a href="" class="me-4 text-reset">
                        <i class="fab fa-twitter"></i>
                    </a>
                    <a href="" class="me-4 text-reset">
                        <i class="fab fa-google"></i>
                    </a>
                    <a href="" class="me-4 text-reset">
                        <i class="fab fa-instagram"></i>
                    </a>
                    <a href="" class="me-4 text-reset">
                        <i class="fab fa-linkedin"></i>
                    </a>
                    <a href="" class="me-4 text-reset">
                        <i class="fab fa-github"></i>
                    </a>
                </div>
                <!-- Right -->
            </section>
            <!-- Section: Social media -->

            <!-- Section: Links  -->
            <section>
                <div class="container text-center text-md-start mt-5">
                    <!-- Grid row -->
                    <div class="row mt-3">
                        <!-- Grid column -->
                        <div class="col-md-3 col-lg-4 col-xl-3 mx-auto mb-4">
                            <!-- Content -->
                            <h6 class="text-uppercase fw-bold mb-4">
                                <i class="fas fa-gem me-3"></i>Company name
                            </h6>
                            <p>
                                Here you can use rows and columns to organize your footer content. Lorem ipsum
                                dolor sit amet, consectetur adipisicing elit.
                            </p>
                        </div>
                        <!-- Grid column -->

                        <!-- Grid column -->
                        <div class="col-md-2 col-lg-2 col-xl-2 mx-auto mb-4">
                            <!-- Links -->
                            <h6 class="text-uppercase fw-bold mb-4">
                                Products
                            </h6>
                            <p>
                                <a href="#!" class="text-reset">Angular</a>
                            </p>
                            <p>
                                <a href="#!" class="text-reset">React</a>
                            </p>
                            <p>
                                <a href="#!" class="text-reset">Vue</a>
                            </p>
                            <p>
                                <a href="#!" class="text-reset">Laravel</a>
                            </p>
                        </div>
                        <!-- Grid column -->

                        <!-- Grid column -->
                        <div class="col-md-3 col-lg-2 col-xl-2 mx-auto mb-4">
                            <!-- Links -->
                            <h6 class="text-uppercase fw-bold mb-4">
                                Useful links
                            </h6>
                            <p>
                                <a href="#!" class="text-reset">Pricing</a>
                            </p>
                            <p>
                                <a href="#!" class="text-reset">Settings</a>
                            </p>
                            <p>
                                <a href="#!" class="text-reset">Orders</a>
                            </p>
                            <p>
                                <a href="#!" class="text-reset">Help</a>
                            </p>
                        </div>
                        <!-- Grid column -->

                        <!-- Grid column -->
                        <div class="col-md-4 col-lg-3 col-xl-3 mx-auto mb-md-0 mb-4">
                            <!-- Links -->
                            <h6 class="text-uppercase fw-bold mb-4">Contact</h6>
                            <p><i class="fas fa-home me-3"></i> New York, NY 10012, US</p>
                            <p>
                                <i class="fas fa-envelope me-3"></i>
                                info@example.com
                            </p>
                            <p><i class="fas fa-phone me-3"></i> + 01 234 567 88</p>
                            <p><i class="fas fa-print me-3"></i> + 01 234 567 89</p>
                        </div>
                        <!-- Grid column -->
                    </div>
                    <!-- Grid row -->
                </div>
            </section>
            <!-- Section: Links  -->

            <!-- Copyright -->
            <div class="text-center p-4" style="background-color: rgba(248, 56, 56, 0.05);">
                © 2024 Copyright:
                <a style="text-decoration: none;" class="text-reset fw-bold" href="#">...</a>
            </div>
            <!-- Copyright -->
        </footer>
        <!-- Footer -->
        <script
            src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"
            integrity="sha384-C6RzsynM9kWDrMNeT87bh95OGNyZPhcTNXj1NW7RuBCsyN/o0jlpcV8Qyq46cDfL"
            crossorigin="anonymous"
        ></script>
    </body>
</html>
