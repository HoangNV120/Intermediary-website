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
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css"/>
        <link rel="stylesheet" href="./style_CSS/publicMarket.css">
        <link rel="stylesheet" href="./style_CSS/homePage.css">
        <style>
            .select-input{
                width: 10rem;
            }
            .gap-select-search{
                gap: 0.5rem;
            }
            .font-size-icon{
                font-size: 1.5rem;
            }
            .button-fake{
                cursor: pointer;
            }
        </style>
    </head>
    <body>
        <jsp:include page="header.jsp"></jsp:include>

            <div class="container mt-5">
                <div class="container d-flex justify-content-around justify-content-center mt-4 mb-4">
                    <div class="row" style="gap: 1rem 1rem">
                        <!------------------- Tìm kiếm sản phẩm theo tên ----------------------------->
                        <form class="col" onsubmit="searchValidation1(); search(); return false">  
                            <!--return false: ngăn chặn sự kiện submit mặc định. Chỉ khi "searchValidation1(); search();" thành công-->
                            <div class="d-flex justify-content-center align-items-center gap-select-search" style="margin: auto">
                                <input id="nameProduct" class="select-input form-control" name="nameProduct" placeholder="Tên sản phẩm" type="text">
                                <button class="btn btn-outline-success">Tìm</button>
                            </div>
                        </form>

                        <!------------------- Tìm kiếm sản phẩm theo thể loại ----------------------------->
                        <form class="col" onsubmit="searchValidation2(); search(); return false">
                            <!--return false: ngăn chặn sự kiện submit mặc định. Chỉ khi "searchValidation1(); search();" thành công-->
                            <div class="d-flex justify-content-center align-items-center gap-select-search" style="margin: auto">
                                <select id="optionProductType" name="optionProductType" class="select-input form-control">
                                    <option value="">-- Loại sản phẩm --</option>
                                    <option value="Tài khoản">Tài khoản</option>
                                    <option value="Tài liệu">Tài liệu</option>
                                    <option value="Phần mềm">Phần mềm</option>
                                    <option value="Khác">Khác</option>
                                </select>
                                <button class="btn btn-outline-success">Tìm</button>
                            </div>
                        </form>
                        <!------------------- Tìm kiếm sản phẩm theo mức giá ----------------------------->
                        <form class="col" onsubmit="searchValidation3(); search(); return false">
                            <!--return false: ngăn chặn sự kiện submit mặc định. Chỉ khi "searchValidation1(); search();" thành công-->
                            <div class="d-flex justify-content-center align-items-center gap-select-search" style="margin: auto">
                                <input id="priceProductFrom" class="select-input form-control" style="width: 6.3rem;" placeholder="Giá SP từ" pattern="^[0-9]+(\.[0-9]+)?$" name="priceProductFrom">
                                <input id="priceProductTo" class="select-input form-control" style="width: 6.3rem;" placeholder="Giá SP đến" pattern="^[0-9]+(\.[0-9]+)?$" name="priceProductTo">
                                <button class="btn btn-outline-success">Tìm</button>
                            </div>
                        </form>
                    </div>
                    <!--<div class="row" style="gap: 1rem 1rem">-->



                    <div class="row">
                        <div class="col d-flex justify-content-center align-items-center gap-select-search" style="gap: 1rem 1rem">
                            <button style="height: 100%" class="btn btn-outline-success" onclick="clearFilter();">Bỏ lọc</button>
                        <c:if test="${sessionScope.accountSession != null}">
                            <button style="height: 100%" class="btn btn-outline-success" onclick="">Thêm mới</button>
                        </c:if>
                    </div>

                </div>
            </div>

            <div class="row" id="tableBody"> 
                <!--hiển thị phần dữ liệu (response) được phản hồi từ servlet sau khi gửi yêu cầu ajax thành công tới servlet từ jsp-->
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
                                <a href="#" class="btn btn-outline-success d-block text-center">Chi tiết</a>
                            </div>
                        </div>
                    </div>
                    <!-- Đóng row và bắt đầu row mới sau mỗi 4 sản phẩm -->
                    <c:if test="${loop.index % 4 == 3}">
                    </div><div class="row">
                    </c:if>
                </c:forEach>
            </div>
            <h5 id="notification" class="text-center mt-3 mb-3"></h5>
        </div>
        <nav class="mt-4" id="nav-pagination" style="display: none">
            <!--mặc định là để display none cho pagination vì lúc này chưa hiển thị bản ghi-->
            <ul class="pagination justify-content-center">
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
            
            <% String productType = request.getParameter("productType");%>
                let productType = '<%=productType%>';
            document.addEventListener("DOMContentLoaded", function () {
                var maxDescriptionLength = 100;
                var descriptions = document.querySelectorAll('.product-description');
                //hiển thị độ dài kí tự tối đa cho phần mô tả sản phẩm: 100 kí tự
                descriptions.forEach(function (description) {
                    var text = description.innerText;

                    if (text.length > maxDescriptionLength) {
                        var shortenedText = text.substring(0, maxDescriptionLength - 3) + '...';
                        description.innerHTML = shortenedText;
                    }
                });
                    search();
            });

            function searchValidation1() {
                let nameProduct = document.getElementById("nameProduct").value;
                if (nameProduct === "") {
                    alert('Vui lòng nhập tên sản phẩm.');
                    return;
                }
            }

            function searchValidation2() {
                let optionProductType = document.getElementById("optionProductType").value;
                if (optionProductType === "") {
                    alert('Vui lòng chọn loại sản phẩm.');
                    return;
                }
            }
            function searchValidation3() {
                let priceProductFrom = document.getElementById('priceProductFrom').value;
                let priceProductTo = document.getElementById('priceProductTo').value;
                if (priceProductFrom === "" || priceProductTo === "") {
                    alert('Vui lòng nhập đầy đủ giá sản phẩm.');
                    return;
                }
            }
            function searchValidation4() {
                let productOwner = document.getElementById('productOwner').value;
                if (productOwner === "") {
                    alert('Vui lòng chọn người sở hữu.');
                    return;
                }
            }

            function search() {
                let nameProduct = document.getElementById("nameProduct").value;
                let optionProductType = document.getElementById("optionProductType").value;
                let priceProductFrom = document.getElementById('priceProductFrom').value;
                let priceProductTo = document.getElementById('priceProductTo').value;
                let currentPage = document.getElementById('currentPage').innerHTML;
                let notifications = document.getElementById('notification');

                $.ajax({
                    url: 'publicmarket',
                    type: 'POST',
                    data: {
                        nameProduct: nameProduct,
                        optionProductType: optionProductType,
                        priceProductFrom: priceProductFrom,
                        priceProductTo: priceProductTo,
                        currentPage: currentPage
                    },
                    success: function (response) {
                        console.log('Khong co loi gi');
                        // Xóa nội dung cũ trong bảng trước khi hiển thị dữ liệu mới
                        let row = document.getElementById("tableBody");
                        row.innerHTML = "";
                        if (response !== null && response.trim() !== "") {//nếu có dữ liệu phản hồi từ servlet 
                            // Thêm dữ liệu mới vào bảng
                            row.innerHTML = response;
                            document.getElementById("nav-pagination").style.display = 'block';
                            notifications.innerHTML = "";
                             console.log('respone not null');
                        } else {//hết dữ liệu để hiển thị
                            notifications.innerHTML = "--- Không còn bản ghi phù hợp ---";
                            document.getElementById("nextButton").style.display = 'none';
                            console.log('respone null');
                        }
                        if (currentPage === "1") {
                            preButton.style.display = 'none';
                        } else {
                            preButton.style.display = 'block';
                        }
                        
                    },
                    error: function () {
                        console.log("Error in Ajax request");
                    }
                });
            }
            
            function searchAgain() {
                let nameProduct = document.getElementById("nameProduct").value;
                let optionProductType = document.getElementById("optionProductType").value;
                let priceProductFrom = document.getElementById('priceProductFrom').value;
                let priceProductTo = document.getElementById('priceProductTo').value;
                let currentPage = "1";//khi clear bộ lọc thì quay trở lại trang đầu tiên, hiển thị dữ liệu từ page 1
                let notifications = document.getElementById('notification');

                $.ajax({
                    url: 'publicmarket',
                    type: 'POST',
                    data: {
                        nameProduct: nameProduct,
                        optionProductType: optionProductType,
                        priceProductFrom: priceProductFrom,
                        priceProductTo: priceProductTo,
                        currentPage: currentPage
                    },
                    success: function (response) {
                        // Xóa nội dung cũ trong bảng trước khi hiển thị dữ liệu mới
                        let row = document.getElementById("tableBody");
                        row.innerHTML = "";
                        if (response !== null && response.trim() !== "") {//nếu có dữ liệu phản hồi từ servlet 
                            // Thêm dữ liệu mới vào bảng
                            row.innerHTML = response;
                            document.getElementById("nav-pagination").style.display = 'block';
                            notifications.innerHTML = "";
                        } else {//hết dữ liệu để hiển thị
                            notifications.innerHTML = "--- Không còn bản ghi phù hợp ---";
                            document.getElementById("nextButton").style.display = 'none';
                        }
                        if (currentPage === "1") {
                            preButton.style.display = 'none';
                        } else {
                            preButton.style.display = 'block';
                        }
                    },
                    error: function () {
                        console.log("Error in Ajax request");
                    }
                });

            }
            function clearFilter() {
                // Xóa giá trị của tất cả các ô input và select-option
                var allInputs = document.querySelectorAll("input, select");
                for (var i = 0; i < allInputs.length; i++) {
                    var currentInput = allInputs[i];
                    if (currentInput.tagName.toLowerCase() === "input" && currentInput.type === "text") {
                        currentInput.value = "";
                    } else if (currentInput.tagName.toLowerCase() === "select") {
                        currentInput.selectedIndex = 0; // Chọn lại option mặc định
                    }
                }

                // Đặt lại trang về trang đầu tiên
                document.getElementById("currentPage").innerHTML = "1";
                document.getElementById("nextButton").style.display = 'block';
                searchAgain();
            }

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