<%-- 

<%-- 
    Document   : MySellOrder
    Created on : Feb 17, 2024, 11:02:54 PM
    Author     : HP
--%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<c:if test="${sessionScope.account == null}">
    <c:redirect url="login"/> <!-- Chuyển hướng đến trang login nếu session không tồn tại -->
</c:if>      

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Quản lý khiếu nại</title>
        <link rel="icon" href="./logo_icon_blabla/ITS_logo_4.jpg">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css"/>
        <!--<link rel="stylesheet" href="./style_CSS/publicMarket.css">-->
        <link rel="stylesheet" href="./style_CSS/homePage.css">
        <script src="https://cdn.tiny.cloud/1/bx3vwiu5lz8ije9a243zzdi3n6s24zrhj5lz4omwryza2mai/tinymce/6/tinymce.min.js" referrerpolicy="origin"></script>
        <style>
            .position-relative{
                margin-bottom: 20px
            }
        </style>

        <script>
            tinymce.init({
                selector: 'p'
            });
        </script>
    </head>
    <body>
        <jsp:include page="header.jsp"></jsp:include>
            <!-- Header -->
            <div class=" row d-flex mt-5 mx-5 mb-4" style="margin: auto" >
                <div class="col">
                    <h3>Quản lý khiếu nại</h3>
                </div>

            </div>
            <div class="container-fluid" style="margin: auto">
                <table class="table table-responsive table-bordered table-hover">
                    <thead class="text-center">
                        <tr>
                            <th scope="col" >ID</th>
                            <th scope="col" >Người khiếu nại</th>
                            <th scope="col" >Id sản phẩm</th>
                            <th scope="col" >Id người mua</th>
                            <th scope="col" >Id người bán</th>
                            <th scope="col" >Trạng thái xử lý</th>
                            <th scope="col" >Trạng thái người mua</th>
                            <th scope="col" >Trạng thái người bán</th>
                            <th scope="col" >Mô tả</th>
                            <th scope="col" >Thời gian tạo</th>
                            <th scope="col" >Hành động</th>          
                        </tr>
                    </thead>
                    <tbody id="tablebody">

                    </tbody>
                </table>
            </div>
        <jsp:include page="footer.jsp"></jsp:include>
        <script>
        </script> 
    </body>
</html>
