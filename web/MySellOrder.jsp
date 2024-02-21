<%-- 
    Document   : MySellOrder
    Created on : Feb 17, 2024, 11:02:54 PM
    Author     : HP
--%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Đơn bán của tôi</title>
        <link rel="icon" href="./logo_icon_blabla/ITS_logo_4.jpg">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css"/>
        <!--<link rel="stylesheet" href="./style_CSS/publicMarket.css">-->
        <link rel="stylesheet" href="./style_CSS/homePage.css">
        <link rel="stylesheet" href="./style_CSS/mysellorder.css">
    </head>
    <body>
        <jsp:include page="header.jsp"></jsp:include>
            <!-- Header -->
            <div class="d-flex mt-5 mx-5 mb-4" style="margin: auto" >
                <h3>Đơn bán của tôi</h3>
                <button id="add"type="button" class="btn btn-primary">Thêm mới</button>
            </div>
            <div class="container-fluid" >
                <table class="table table-responsive table-bordered table-hover">
                    <thead>
                        <tr>
                            <th scope="col">Mã trung gian</th>
                            <th scope="col">Chủ đề trung gian</th>
                            <th scope="col">Trạng thái</th>
                            <th scope="col">Người mua</th>
                            <th scope="col">Phương thức liên hệ</th>
                            <th scope="col">Công khai/Riêng tư</th>
                            <th scope="col">Giá tiền</th>
                            <th scope="col">Bên chịu phí</th>
                            <th scope="col">Phí giao dịch</th>
                            <th scope="col">Tổng phí thu người mua</th>
                            <th scope="col">Tiền thực nhận</th>
                            <th scope="col">Loại sản phẩm</th>                 
                            <th scope="col">Thời gian tạo</th>
                            <th scope="col">Cập nhật cuối</th>
                            <th scope="col">Hành động</th>          
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td></td>                
                        </tr>  
                    <c:forEach items="${listS}" var="x">
                        <tr>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td></td>                  
                        </tr>
                    </c:forEach>
                </tbody>

            </table>
        </div>
            <nav class="mt-4" id="nav-pagination" style="display: none">
            <!--mặc định là để display none cho pagination vì lúc này chưa hiển thị bản ghi-->
            <ul class="pagination justify-content-center>
                <!-- Nút "Previous" -->
                <li class="page-item">
                    <a id="preButton" class="page-link button-fake" onclick="updateDirection('previous')">Previous</a>
                </li>
                <li class="page-item"><a id="currentPage" class="page-link button-fake">1</a></li>
                <!-- Nút "Next" -->
                <li class="page-item">
                    <a id="nextButton" class="page-link button-fake" onclick="updateDirection('next')">Next</a>
                </li>
            </ul>
        </nav> 
        <script>
            function updateDirection(direction) {
                let currentPageElement = document.getElementById('currentPage');
                let currentPage = parseInt(currentPageElement.innerHTML);

                if (direction === 'previous') {
                    if (currentPage > 1) {
                        currentPage--;
                        document.getElementById("nextButton").style.display = 'block';
                    }
                } else {
                    currentPage++;
                }
                currentPageElement.innerHTML = currentPage.toString();

                // Gọi hàm search để thực hiện truy vấn với trang mới
                search();
            }
        </script> 
    </body>
</html>
