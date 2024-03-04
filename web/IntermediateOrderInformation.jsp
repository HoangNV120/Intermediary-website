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
        <div id="title-page" class="d-flex mt-5 mx-5 mb-4 justify-content-center" style="margin: auto" >
                <h1>Thông tin đơn trung gian</h1>
            </div>
            <div class="container-fluid" >
                <table class="table table-responsive table-bordered table-hover" id="tableBody">
                
            </table>

        </div>
        <script>
            <% 
                String productId = request.getParameter("productId");
                String benChiuPhi = request.getParameter("benChiuPhi");
                String totalPrice = request.getParameter("totalPrice");
            %>
            document.addEventListener("DOMContentLoaded", function () {
                $.ajax({
                    url: 'ordercreated',
                    type: 'GET',
                    data: {
                        productId: '<%=productId%>',
                        benChiuPhi: '<%=benChiuPhi%>',
                        totalPrice: '<%=totalPrice%>'
                    },
                    success: function (response) {
                        if(response.includes("productNotEnoughId") || response.includes("productProcessedId")){
                            $('#title-page').hide();
                            window.location.href = response;
                        }else{
                            console.log('Khong co loi gi');
                            let row = document.getElementById("tableBody");
                            // Thêm dữ liệu mới vào bảng
                            row.innerHTML = response;
                            console.log('respone not null');
                        }
                    },
                    error: function () {
                        console.log("Error in Ajax request");
                    }
                });
            });


        </script>
    </body>
</html>
