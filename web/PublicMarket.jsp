<%-- 
    Document   : PublicMarket
    Created on : Feb 5, 2024, 4:02:55 PM
    Author     : User
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Chợ công khai</title>
        <link rel="icon" href="./logo_icon_blabla/ITS_logo_4.jpg">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-T3c6CoIi6uLrA9TneNEoa7RxnatzjcDSCmG1MXxSR1GAsXEV/Dwwykc2MPK8M2HN" crossorigin="anonymous"/>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css"/>
        <link rel="stylesheet" href="./style_CSS/publicMarket.css">
    </head>
    <body>

        <jsp:include page="header.jsp"></jsp:include>

            <div class="container mt-5">
                <div class="row">
                <c:forEach var="product" items="${requestScope.pdList}" varStatus="loop">
                    <div class="col-md-3 mb-4">
                        <div class="card" style="height: 100%">
                            <c:if test="${product.type.equals('Phần mềm')}">
                                <img style="height: 65%" src="./logo_icon_blabla/software.jpg" class="card-img-left img-fluid" alt="...">
                            </c:if>
                            <c:if test="${product.type.equals('Tài liệu')}">
                                <img style="height: 65%" src="./logo_icon_blabla/document.jpg" class="card-img-left img-fluid" alt="...">
                            </c:if>
                            <c:if test="${product.type.equals('Tài khoản')}">
                                <img style="height: 65%" src="./logo_icon_blabla/account.jpg" class="card-img-left img-fluid" alt="...">
                            </c:if>
                            <c:if test="${product.type.equals('Khác')}">
                                <img style="height: 65%" src="./logo_icon_blabla/other.jpg" class="card-img-left img-fluid" alt="...">
                            </c:if>
                            <div class="card-body">
                                <h5 class="card-title">Tên sản phẩm: ${product.name}</h5>
                                <p class="card-text">Người bán: ${product.createdBy}</p>
                                <p class="card-text product-description" id="productDescription_${loop.index}">Mô tả: ${product.description}</p>
                                <p class="card-text">Giá: ${product.price}</p>
                                <a href="#" class="btn btn-primary d-block text-center">Chi tiết</a>
                            </div>
                        </div>

                    </div>

                    <!-- Đóng row và bắt đầu row mới sau mỗi 4 sản phẩm -->
                    <c:if test="${loop.index % 4 == 3}">
                    </div><div class="row">
                    </c:if>
                </c:forEach>
            </div>
        </div>
        <nav class="mt-4">
            <ul class="pagination justify-content-center">
                <li class="page-item">
                    <a class="page-link" href="#" tabindex="-1" aria-disabled="true">Previous</a>
                </li>
                <li class="page-item"><a class="page-link" href="#">1</a></li>
                <li class="page-item"><a class="page-link" href="#">2</a></li>
                <li class="page-item"><a class="page-link" href="#">3</a></li>
                <li class="page-item">
                    <a class="page-link" href="#">Next</a>
                </li>
            </ul>
        </nav>

        <script src="https://code.jquery.com/jquery-3.2.1.slim.min.js"></script>
        <script src="https://cdnjs.cloudflare.com/ajax/libs/popper.js/1.12.9/umd/popper.min.js"></script>
        <script src="https://maxcdn.bootstrapcdn.com/bootstrap/4.0.0/js/bootstrap.min.js"></script>
        <script>
            //hiển thị độ dài kí tự tối đa cho phần mô tả sản phẩm: 100 kí tự
            document.addEventListener("DOMContentLoaded", function () {
                var maxDescriptionLength = 100; // Số ký tự tối đa 

                var descriptions = document.querySelectorAll('.product-description');

                descriptions.forEach(function (description) {
                    var text = description.innerText;

                    if (text.length > maxDescriptionLength) {
                        var shortenedText = text.substring(0, maxDescriptionLength - 3) + '...';
                        description.innerHTML = shortenedText;
                    }
                });
            });
        </script>

    </body>
</html>
