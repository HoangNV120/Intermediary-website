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
        <div class="sticky">
            <div class="header header-top d-flex bg-secondary">
                <div class="header-left">
                    <!--                    <div class="logo-home-page">
                                             <i class="fas fa-balance-scale"></i> 
                                            <img src="./logo_icon_blabla/ITS_logo_4.jpg" alt="..." width="100px" />
                                        </div>-->
                </div>
                <div class="header-center">
                    <h1>Giao dịch trung gian - ITS</h1>
                </div>
                <div class="header-right">
                    <c:if test="${sessionScope.accountSession == 1}">
                        <!--                        <div class="dropdown">                           
                                                    <div class="profile-icon">
                                                                                                                        <a class="btn btn-primary" href="#">Logo profile</a>
                                                        <i id="iconuser" class="fa-solid fa-user"></i> 
                                                        <span id="iconuser" class="dropdown-toggle "></span>
                                                    </div>
                                                    <div class="dropdown-content">
                                                        <a href="#"> Hồ sơ cá nhân</a>
                                                        <a  href="logout">Đăng xuất</a>   
                                                    </div>                    
                                                </div>-->
                        <div class="dropdown">
                            <a href="#" class="d-flex align-items-center text-white text-decoration-none dropdown-toggle" data-bs-toggle="dropdown" aria-expanded="false">
                                <img src="./logo_icon_blabla/meme_meow_1.jpg" alt="" width="32" height="32" class="rounded-circle me-2">                  
                            </a>
                            <ul class="dropdown-menu dropdown-menu-dark text-small shadow">
                                <li><a class="dropdown-item" href="#">Hồ Sơ</a></li>
                                <li><hr class="dropdown-divider"></li>
                                <li><a class="dropdown-item" href="logout">Sign out</a></li>
                            </ul>
                        </div>
                    </c:if>
                    <c:if test="${sessionScope.accountSession == 0}">
                        <div class="dropdown">
                            <a href="#" class="d-flex align-items-center text-white text-decoration-none dropdown-toggle" data-bs-toggle="dropdown" aria-expanded="false">
                                <img src="./logo_icon_blabla/meme_meow_1.jpg" alt="" width="32" height="32" class="rounded-circle me-2">                               
                            </a>
                            <ul class="dropdown-menu dropdown-menu-dark text-small shadow">
                                <li><a class="dropdown-item" href="#">Hồ Sơ</a></li>
                                <li><hr class="dropdown-divider"></li>
                                <li><a class="dropdown-item" href="LoginPage.jsp">Sign out</a></li>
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
            <div class="header-bottom">
                <div class="header-bottom-center">
                    <nav class="nav nav-pills nav-fill">
                        <a class="nav-link active" aria-current="page" href="#">Trang chủ</a>
                        <a class="nav-link" href="#">Đơn hàng</a>
                        <a class="nav-link" href="#">Giao dịch</a>
                        <a class="nav-link disabled" aria-disabled="true">Quản lý thanh toán</a>
                    </nav>
                </div>
            </div>
        </div>

        <div id="carouselExampleCaptions" class="carousel slide">
            <div class="carousel-indicators">
                <button
                    type="button"
                    data-bs-target="#carouselExampleCaptions"
                    data-bs-slide-to="0"
                    class="active"
                    aria-current="true"
                    aria-label="Slide 1"
                    ></button>
                <button
                    type="button"
                    data-bs-target="#carouselExampleCaptions"
                    data-bs-slide-to="1"
                    aria-label="Slide 2"
                    ></button>
                <button
                    type="button"
                    data-bs-target="#carouselExampleCaptions"
                    data-bs-slide-to="2"
                    aria-label="Slide 3"
                    ></button>
            </div>
            <div class="carousel-inner">
                <div class="carousel-item active">
                    <img src="./logo_icon_blabla/wallpaper4k_dawn.jpg" class="d-block w-100" alt="..." />

                    <div class="carousel-caption d-none d-md-block"> 
                        <div class="d-flex" style="gap: 5%">
                            <div class="card card-item" style="width: 15rem">
                                <img
                                    src="./logo_icon_blabla/wallpaper4k_universe.jpg"
                                    class="card-img-top"
                                    alt="..."
                                    />
                                <div class="card-body">
                                    <h5 class="card-title">Card-title</h5>
                                    <p class="card-text">
                                        Lorem, ipsum dolor sit amet consectetur adipisicing elit.
                                    </p>
                                    <a href="#" class="btn btn-primary">Click</a>
                                </div>
                            </div>
                            <div class="card card-item" style="width: 15rem">
                                <img
                                    src="./logo_icon_blabla/wallpaper4k_nature.jpg"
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
                            <div class="card card-item" style="width: 15rem">
                                <img
                                    src="./logo_icon_blabla/wallpaper4k_dawn.jpg"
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
                            <div class="card card-item" style="width: 15rem">
                                <img
                                    src="./logo_icon_blabla/wallpaper4k.jpg"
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
                        <div class="d-flex" style="gap: 5%">
                            <div class="card card-item" style="width: 15rem">
                                <img
                                    src="./logo_icon_blabla/wallpaper4k_universe.jpg"
                                    class="card-img-top"
                                    alt="..."
                                    />
                                <div class="card-body">
                                    <h5 class="card-title">Card-title</h5>
                                    <p class="card-text">
                                        Lorem, ipsum dolor sit amet consectetur adipisicing elit.
                                    </p>
                                    <a href="#" class="btn btn-primary">Click</a>
                                </div>
                            </div>
                            <div class="card card-item" style="width: 15rem">
                                <img
                                    src="./logo_icon_blabla/wallpaper4k_nature.jpg"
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
                            <div class="card card-item" style="width: 15rem">
                                <img
                                    src="./logo_icon_blabla/wallpaper4k_dawn.jpg"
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
                            <div class="card card-item" style="width: 15rem">
                                <img
                                    src="./logo_icon_blabla/wallpaper4k.jpg"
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
                <div class="carousel-item">
                    <img src="./logo_icon_blabla/wallpaper4k_dawn.jpg" class="d-block w-100" alt="..." />
                    <div class="carousel-caption d-none d-md-block">
                        <div class="d-flex" style="gap: 5%">
                            <div class="card card-item" style="width: 15rem">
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
                            <div class="card card-item" style="width: 15rem">
                                <img
                                    src="./logo_icon_blabla/wallpaper4k_nature.jpg"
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
                            <div class="card card-item" style="width: 15rem">
                                <img
                                    src="./logo_icon_blabla/wallpaper4k_dawn.jpg"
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
                            <div class="card card-item" style="width: 15rem">
                                <img
                                    src="./logo_icon_blabla/wallpaper4k.jpg"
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
                        <div class="d-flex" style="gap: 5%">
                            <div class="card card-item" style="width: 15rem">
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
                            <div class="card card-item" style="width: 15rem">
                                <img
                                    src="./logo_icon_blabla/wallpaper4k_nature.jpg"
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
                            <div class="card card-item" style="width: 15rem">
                                <img
                                    src="./logo_icon_blabla/wallpaper4k_dawn.jpg"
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
                            <div class="card card-item" style="width: 15rem">
                                <img
                                    src="./logo_icon_blabla/wallpaper4k.jpg"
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
                <div class="carousel-item">
                    <img
                        src="./wallpaper4k_universe.jpg"
                        class="d-block w-100"
                        alt="..."
                        />
                    <div class="carousel-caption d-none d-md-block">
                        <div class="d-flex" style="gap: 5%">
                            <div class="card card-item" style="width: 15rem">
                                <img
                                    src="./wallpaper4k_dawn.jpg"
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
                            <div class="card card-item" style="width: 15rem">
                                <img
                                    src="./wallpaper4k_nature.jpg"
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
                            <div class="card card-item" style="width: 15rem">
                                <img
                                    src="./wallpaper4k_universe.jpg"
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
                            <div class="card card-item" style="width: 15rem">
                                <img
                                    src="./wallpaper4k.jpg"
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
                        <div class="d-flex" style="gap: 5%">
                            <div class="card card-item" style="width: 15rem">
                                <img
                                    src="./wallpaper4k_dawn.jpg"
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
                            <div class="card card-item" style="width: 15rem">
                                <img
                                    src="./wallpaper4k_nature.jpg"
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
                            <div class="card card-item" style="width: 15rem">
                                <img
                                    src="./wallpaper4k_universe.jpg"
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
                            <div class="card card-item" style="width: 15rem">
                                <img
                                    src="./wallpaper4k.jpg"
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
            <button
                class="carousel-control-prev"
                type="button"
                data-bs-target="#carouselExampleCaptions"
                data-bs-slide="prev"
                >
                <span class="carousel-control-prev-icon" aria-hidden="true"></span>
                <span class="visually-hidden">Previous</span>
            </button>
            <button
                class="carousel-control-next"
                type="button"
                data-bs-target="#carouselExampleCaptions"
                data-bs-slide="next"
                >
                <span class="carousel-control-next-icon" aria-hidden="true"></span>
                <span class="visually-hidden">Next</span>
            </button>
        </div>
        <script
            src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"
            integrity="sha384-C6RzsynM9kWDrMNeT87bh95OGNyZPhcTNXj1NW7RuBCsyN/o0jlpcV8Qyq46cDfL"
            crossorigin="anonymous"
        ></script>
    </body>
</html>
