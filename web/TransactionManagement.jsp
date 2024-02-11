<%-- 
    Document   : Transaction
    Created on : Feb 7, 2024, 3:01:00 PM
    Author     : User
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Quản lý giao dịch</title>
        <link rel="icon" href="./logo_icon_blabla/ITS_logo_4.jpg">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css"/>
        <link rel="stylesheet" href="./style_CSS/homePage.css">
        <link rel="stylesheet" href="./style_CSS/transactionManagement.css">
    </head>
    <body>
        <jsp:include page="header.jsp"></jsp:include>
        <h3 class="text-center mt-3 mb-3">Lịch sử giao dịch</h3>
        <div class="container" style="margin: auto">
            <div class="container d-flex justify-content-around justify-content-center">
                <div class="row">
                    <!------------------- Tìm lịch sử giao dịch theo loại sản phẩm ----------------------------->
                    <form class="col" onsubmit="searchValidation1(); search(); return false">
                        <div class="d-flex justify-content-center align-items-center gap-select-search" style="margin: auto">
                            <select id="optionType" name="optionType" class="select-input form-control">
                                <option value="">-- Loại sản phẩm --</option>
                                <option value="Tài khoản">Tài khoản</option>
                                <option value="Tài liệu">Tài liệu</option>
                                <option value="Phần mềm">Phần mềm</option>
                                <option value="Khác">Khác</option>
                            </select>
                            <button class="btn btn-primary">Tìm</button>
                        </div>
                    </form>
                    <!------------------- Tìm lịch sử giao dịch theo giá sản phẩm from - to ----------------------------->
                    <form class="col" onsubmit="searchValidation2(); search(); return false">
                        <div class="d-flex justify-content-center align-items-center gap-select-search" style="margin: auto">
                            <input id="input-valid-price-from" class="select-input form-control" style="width: 6.3rem;" placeholder="Giá SP từ" pattern="^[0-9]+(\.[0-9]+)?$" name="priceFrom">
                            <input id="input-valid-price-to" class="select-input form-control" style="width: 6.3rem;" placeholder="Giá SP đến" pattern="^[0-9]+(\.[0-9]+)?$" name="priceTo">
                            <button class="btn btn-primary">Tìm</button>
                        </div>
                    </form>
                </div>
                <div class="row">
                    <!------------------- Tìm lịch sử giao dịch theo loại giao dịch (+ hoặc -) ----------------------------->
                    <form class="col" onsubmit="searchValidation3(); search(); return false">
                        <div class="d-flex justify-content-center align-items-center gap-select-search" style="margin: auto">
                            <select id="transactionType" name="optionTransactionType" class="select-input form-control">
                                <option value="">-- Loại giao dịch --</option>
                                <option value="true">+</option>
                                <option value="false">-</option>
                            </select>
                            <button class="btn btn-primary">Tìm</button>
                        </div>
                    </form> 
                    <!------------------- Tìm lịch sử giao dịch theo tên sản phẩm ----------------------------->
                    <form class="col" onsubmit="searchValidation4(); search(); return false">
                        <div class="d-flex justify-content-center align-items-center gap-select-search" style="margin: auto">
                            <input id="productName" class="select-input form-control" name="productName" placeholder="Tên sản phẩm" type="text">
                            <button class="btn btn-primary">Tìm</button>
                        </div>
                    </form>
                </div>
                <div class="row">
                    <button class="btn btn-primary" onclick="clearFilter();">Bỏ lọc</button>
                </div>
            </div>
            <!-- Bảng hiển thị lịch sử giao dịch -->
            <table class="table table-responsive table-bordered table-hover mt-3">
                <thead class="text-center">
                <th>Mã giao dịch</th>
                <th>Số tiền</th>
                <th>Loại giao dịch</th>
                <th>Trạng thái xử lý</th>
                <th>Người tạo giao dịch</th>
                <th>Thời gian tạo</th>  
                <th>Cập nhật cuối</th>
                <th>Hành động</th>
                </thead>
                <tbody id="transactionTableBody">
                    <!----- Dữ liệu được phản hồi lại từ servlet sau khi gửi yêu cầu ajax ----->
                </tbody>
            </table>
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
        <script>
            function searchValidation1() {
                let optionType = document.getElementById("optionType").value;
                if (optionType === "") {
                    alert('Vui lòng chọn loại sản phẩm.');
                    return;
                }
            }
            function searchValidation2() {
                let priceFrom = document.getElementById('input-valid-price-from').value;
                let priceTo = document.getElementById('input-valid-price-to').value;
                if (priceFrom === "" || priceTo === "") {
                    alert('Vui lòng nhập đầy đủ giá sản phẩm.');
                    return;
                }
            }
            function searchValidation3() {
                let transactionType = document.getElementById('transactionType').value;
                if (transactionType === "") {
                    alert('Vui lòng chọn loại giao dịch.');
                    return;
                }
            }
            function searchValidation4() {
                let productName = document.getElementById('productName').value;
                if (productName === "") {
                    alert('Vui lòng nhập tên sản phẩm.');
                    return;
                }
            }

            function search() {
                let optionType = document.getElementById("optionType").value;
                let priceFrom = document.getElementById('input-valid-price-from').value;
                let priceTo = document.getElementById('input-valid-price-to').value;
                let transactionType = document.getElementById('transactionType').value;
                let productName = document.getElementById('productName').value;

                $.ajax({
                    url: 'transactionmanagement',
                    type: 'POST',
                    data: {
                        optionType: optionType,
                        priceFrom: priceFrom,
                        priceTo: priceTo,
                        optionTransactionType: transactionType,
                        productName: productName
                    },
                    success: function (response) {
                        // Xóa nội dung cũ trong bảng trước khi hiển thị dữ liệu mới
                        let row = document.getElementById("transactionTableBody");
                        row.innerHTML = "";

                        // Thêm dữ liệu mới vào bảng
                        row.innerHTML += response;
                    },
                    error: function () {
                        console.log("Error in Ajax request");
                    }
                });
            }
            function clearFilter() {
                document.getElementById("optionType").value = "";
                document.getElementById('input-valid-price-from').value = "";
                document.getElementById('input-valid-price-to').value = "";
                document.getElementById('transactionType').value = "";
                document.getElementById('productName').value = "";

                // Gọi lại hàm search để xoá bỏ dữ liệu trong bảng
                search();
            }
            function openModal(transactionNo) {
                // You can fetch additional details based on the transactionNo and update modal content here
                var modalBody = document.getElementById('modalBody');
                modalBody.innerHTML = 'Transaction details for ' + transactionNo;
            }
        </script>
    </body>
</html>
