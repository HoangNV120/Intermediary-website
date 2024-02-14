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
        <link rel="stylesheet" href="./style_CSS/transactionManagement.css">
    </head>
    <body>

        <jsp:include page="header.jsp"></jsp:include>

            <div class="container mt-5">
                <div class="container d-flex justify-content-around justify-content-center mt-4 mb-4">
                    <div class="row">
                        <!-------------------  ----------------------------->
                        <form class="col" onsubmit="searchValidation1(); search(); return false">  
                            <!--return false: ngăn chặn sự kiện submit mặc định. Chỉ khi "searchValidation1(); search();" thành công-->
                            <div class="d-flex justify-content-center align-items-center gap-select-search" style="margin: auto">
                                <input id="productName" class="select-input form-control" name="productName" placeholder="Tên sản phẩm" type="text">
                                <button class="btn btn-outline-success">Tìm</button>
                            </div>
                        </form>
                        <!-------------------  ----------------------------->
                        <form class="col" onsubmit="searchValidation2(); search(); return false">
                            <!--return false: ngăn chặn sự kiện submit mặc định. Chỉ khi "searchValidation1(); search();" thành công-->
                            <div class="d-flex justify-content-center align-items-center gap-select-search" style="margin: auto">
                                <input id="productName" class="select-input form-control" name="productName" placeholder="Tên sản phẩm" type="text">
                                <button class="btn btn-outline-success">Tìm</button>
                            </div>
                        </form>
                    </div>
                    <div class="row">
                        <!-------------------  ----------------------------->
                        <form class="col" onsubmit="searchValidation3(); search(); return false">
                            <!--return false: ngăn chặn sự kiện submit mặc định. Chỉ khi "searchValidation1(); search();" thành công-->
                            <div class="d-flex justify-content-center align-items-center gap-select-search" style="margin: auto">
                                <input id="productName" class="select-input form-control" name="productName" placeholder="Tên sản phẩm" type="text">
                                <button class="btn btn-outline-success">Tìm</button>
                            </div>
                        </form>
                        <!------------------- ----------------------------->
                        <form class="col" onsubmit="searchValidation4(); search(); return false">
                            <!--return false: ngăn chặn sự kiện submit mặc định. Chỉ khi "searchValidation1(); search();" thành công-->
                            <div class="d-flex justify-content-center align-items-center gap-select-search" style="margin: auto">
                                <input id="productName" class="select-input form-control" name="productName" placeholder="Tên sản phẩm" type="text">
                                <button class="btn btn-outline-success">Tìm</button>
                            </div>
                        </form>
                    </div>
                    <div class="row">
                        <button class="btn btn-outline-success" onclick="clearFilter();">Bỏ lọc</button>
                    </div>
                </div>
                <table> 

                    <!--Lưu ý: Nếu đã gửi yêu cầu ajax từ jsp tới servlet, thì việc sử dụng form - tức là gửi yêu cầu từ jsp tới servlet theo cách truyền thống, sẽ không có tác dụng-->                   

                    <div class="row" id="tableBody"> <!--có thể là để id tableBody ở đây hoặc chỗ khác -->
                        <!--dùng để hiển thị phần dữ liệu (response) được phản hồi từ servlet sau khi gửi yêu cầu ajax thành công tới servlet từ jsp-->

                        <!--đống dưới này sẽ cần được convert sang mã java (viết ở bên trang servlet - tương tự như trang transaction management 
                        với những điều kiện như if else, để phục vụ cho việc tạo các thẻ html (từ servlet) 
                        sau đó mới phản hồi lại jsp khi yêu cầu ajax thành công-->

                        <!--và đương nhiên là sẽ cần xoá đoạn mã trong id="tableBody" này vì nó sẽ không có tác động gì sau khi đã có ajax-->

                        <!--                        việc cần làm là copy đoạn mã này sang phần println("") của mã java, và nó sẽ tự viết hầu hết những phần html đã có => thành mã java
                                                sau đó những đoạn liên quan tới jsp, jstl thì cần kết hợp mã java để thực hiện...-->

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
                                    <a href="#" class="btn btn-success d-block text-center">Chi tiết</a>
                                </div>
                            </div>

                        </div>

                        <!-- Đóng row và bắt đầu row mới sau mỗi 4 sản phẩm -->
                        <c:if test="${loop.index % 4 == 3}">
                        </div><div class="row">
                        </c:if>
                    </c:forEach>
                </div>
            </table>
        </div>
        <!--        <nav class="mt-4">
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
                </nav>-->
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
                        function searchValidation1() {
//                            let optionType = document.getElementById("optionType").value;
//                            if (optionType === "") {
//                                alert('Vui lòng chọn loại sản phẩm.');
//                                return;
//                            }
                        }
                        function searchValidation2() {
//                            let priceFrom = document.getElementById('input-valid-price-from').value;
//                            let priceTo = document.getElementById('input-valid-price-to').value;
//                            if (priceFrom === "" || priceTo === "") {
//                                alert('Vui lòng nhập đầy đủ giá sản phẩm.');
//                                return;
//                            }
                        }
                        function searchValidation3() {
//                            let transactionType = document.getElementById('transactionType').value;
//                            if (transactionType === "") {
//                                alert('Vui lòng chọn loại giao dịch.');
//                                return;
//                            }
                        }
                        function searchValidation4() {
//                            let productName = document.getElementById('productName').value;
//                            if (productName === "") {
//                                alert('Vui lòng nhập tên sản phẩm.');
//                                return;
//                            }
                        }

                        function search() {
//                            let optionType = document.getElementById("optionType").value;
//                            let priceFrom = document.getElementById('input-valid-price-from').value;
//                            let priceTo = document.getElementById('input-valid-price-to').value;
//                            let transactionType = document.getElementById('transactionType').value;
//                            let productName = document.getElementById('productName').value;
                            let currentPage = document.getElementById('currentPage').innerHTML;
//                            let notifications = document.getElementById('notification');

                            $.ajax({
                                url: 'publicmarket',
                                type: 'POST',
                                data: {//key - value
                                    ////key: tên/tham số - parameter - được gửi từ jsp tới servlet thông qua yêu cầu ajax => request.getParameter(tham số đó);
                                    // //value: giá trị của 1 phần tử nào đó trong trang jsp
//                                    optionType: optionType,  
//                                    priceFrom: priceFrom,    
//                                    priceTo: priceTo,       
//                                    optionTransactionType: transactionType,
//                                    productName: productName,
                                    currentPage: currentPage
                                },
                                success: function (response) {
                                    // Xóa nội dung cũ trong bảng trước khi hiển thị dữ liệu mới
                                    let row = document.getElementById("tableBody");
                                    row.innerHTML = "";
                                    if (response !== null && response.trim() !== "") {//nếu có dữ liệu phản hồi từ servlet 
                                        // Thêm dữ liệu mới vào bảng
                                        row.innerHTML += response;
                                        document.getElementById("nav-pagination").style.display = 'block';
                                        notifications.innerHTML = "";
                                    } else {//hết dữ liệu để hiển thị

                                        notifications.innerHTML = "--- Không còn bản ghi phù hợp ---";
                                        document.getElementById("nextButton").style.display = 'none';
                                    }
                                    // Ẩn nút "Previous" khi ở trang đầu tiên
//                            JavaScript có khả năng truy cập các biến toàn cục (global variables) từ bất kỳ hàm nào, 
//                            kể cả khi biến đó được khai báo bên ngoài hoặc trong một hàm khác.
//                            Ở đây preButton đã được gọi thông qua câu lệnh document.getElementById("preButton")
//                              Vì vậy có thể trỏ tới nó bằng id "preButton" mà không cần khai báo lại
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
                            window.location.href = "publicmarket";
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
