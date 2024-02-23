<%-- 
    Document   : IntermediateOrderInformation
    Created on : Feb 23, 2024, 11:40:53 PM
    Author     : User
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Thông tin đơn trung gian</title>
        <link rel="icon" href="./logo_icon_blabla/ITS_logo_4.jpg">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css"/>
        <!--<link rel="stylesheet" href="./style_CSS/publicMarket.css">-->
        <link rel="stylesheet" href="./style_CSS/homePage.css">
    </head>
    <body>
        <jsp:include page="header.jsp"></jsp:include>
        <div class="d-flex mt-5 mx-5 mb-4" style="margin: auto" >
            <h1>Thông tin đơn trung gian</h1>
        </div>
        <div class="container-fluid" >
            <table class="table table-responsive table-bordered table-hover">
            <c:forEach items="${newestOrder}" var="o">
                    <tr>
                        <td>Mã giao dịch</td>
                        <td>${o.transactionNo}</td>
                    </tr>
                    <tr>
                        <td>Chủ đề trung gian</td>
                        <td>${o.productname}</td>
                    </tr>
                    <tr>
                        <td>Trạng thái</td>
                        <td>${o.status}</td>
                    </tr>
                    <tr>
                        <td>Người bán</td>
                        <td>${o.createdBy}</td>
                    </tr>
                    <tr>
                        <td>Phương thức liên hệ</td>
                        <td>${o.productcontact}</td>
                    </tr>
                    <tr>
                        <td>Công khai/Riêng tư</td>
                        <td>${o.isPrivate}</td>
                    </tr>
                    <tr>
                        <td>Giá tiền</td>
                        <td>${o.productprice}</td>
                    </tr>
                    <tr>
                        <td>Bên chịu phí</td>
                        <td>${o.feePayer}</td>
                    </tr>
                    <tr>
                        <td>Phí giao dịch</td>
                        <td>${o.transactionfee}</td>
                    </tr>
                    <tr>
                        <td>Tổng phí đã thanh toán</td>
                        <td>${o.totalPrice}</td>
                    </tr>
                    <tr>
                        <td>Loại sản phẩm</td>
                        <td>${o.type}</td>
                    </tr>
                    <tr>
                        <td>Thời gian tạo</td>
                        <td>${o.createdAt}</td>
                    </tr>
                    <tr>
                        <td>Cập nhật cuối</td>
                        <td>${o.updatedAt}</td>
                    </tr>
                </c:forEach>
            </table>
            
        </div>
    </body>
</html>
