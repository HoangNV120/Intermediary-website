<%-- 
    Document   : MyPurchaseOrder
    Created on : Feb 17, 2024, 10:48:34 PM
    Author     : HP
--%>

<%@page import = "DAO.OrderDAO" %>
<%@page import = "DAO.CorrespondDAO" %>
<%@page import = "DAO.TransactionDAO" %>
<%@page import = "DAO.ProductDAO" %>
<%@page import = "DAO.UserDAO" %>
<%@page import = "Model.Order" %>
<%@page import = "Model.Product" %>
<%@page import = "Model.User" %>
<%@page import = "Model.Correspond" %>

<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<c:if test="${sessionScope.accountSession == null}">
    <c:redirect url="login"/> <!-- Chuyển hướng đến trang login nếu session không tồn tại -->
</c:if>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Đơn mua của tôi</title>
        <link rel="icon" href="./logo_icon_blabla/ITS_logo_4.jpg">
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css"/>
        <!--<link rel="stylesheet" href="./style_CSS/publicMarket.css">-->
        <link rel="stylesheet" href="./style_CSS/homePage.css">
    </head>
    <body>
        <jsp:include page="header.jsp"></jsp:include>
            <!-- Header -->
            <div class="d-flex mt-5 mx-5 mb-4">
                <h3>Đơn mua của tôi</h3>
            </div>

            <div class="container-fluid" >
                <table class="table table-responsive table-bordered table-hover ">
                    <thead>
                        <tr>
                            <th scope="col">Mã trung gian</th>
                            <th scope="col">Chủ đề trung gian</th>
                            <th scope="col">Nội dung ẩn</th>
                            <!--<th scope="col">Loại sản phẩm</th>--> <!-- xem "Chi tiết" để biết thêm thông tin --> 
                            <th scope="col">Trạng thái</th>
                            <th scope="col">Người bán</th>
                            <!--<th scope="col">Phương thức liên hệ</th>--> <!-- xem "Chi tiết" để biết thêm thông tin --> 
                            <!--<th scope="col">Công khai/Riêng tư</th>--> <!-- xem "Chi tiết" để biết thêm thông tin --> 
                            <th scope="col">Giá tiền</th>
                            <th scope="col">Bên chịu phí</th>
                            <!--<th scope="col">Phí giao dịch</th>-->  <!-- xem "Chi tiết" để biết thêm thông tin --> 
                            <th scope="col">Tổng tiền bên mua đã thanh toán</th>
                            <th scope="col">Tổng tiền bên bán thực nhận</th>
                            <!--<th scope="col">Thời gian tạo</th>--> <!-- xem "Chi tiết" để biết thêm thông tin --> 
                            <!--<th scope="col">Cập nhật cuối</th>--> <!-- xem "Chi tiết" để biết thêm thông tin --> 
                            <th scope="col">Hành động</th>   
                        </tr>
                    </thead>
                    <tbody id="tableBody">
                        <!--hiển thị phần dữ liệu được phản hồi từ servlet sau khi gửi yêu cầu ajax thành công tới servlet từ jsp-->
                    </tbody>
                </table>

                <h5 id="notification" class="text-center mt-3 mb-3"></h5>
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
            </div>
            <script>
                document.addEventListener("DOMContentLoaded", function () {
                    search();
                });

            <% 
                //được gửi từ IntermediateOrderInformation.jsp trong trường hợp user không xác nhận trước đó => Vào trang MyPurchasedOrder.jsp để xác nhận
                    String sellerReceivedTrueMoney = (String) session.getAttribute("sellerTrueMoney");
                    String productId = (String) session.getAttribute("productId");
            %>
                let sellerReceivedTrueMoneyGlobal = <%=sellerReceivedTrueMoney%>;
                let productIdGlobal = <%=productId%>;
                console.log("sellerTrueMoney: "+sellerReceivedTrueMoneyGlobal);
                console.log("productId: "+productIdGlobal);
//                Trường hợp dữ liệu trên ở session == null => tức là không có thông tin bắt nguồn từ trang "Thông tin đơn trung gian" - "IntermediateOrderInformation.jsp"
//                Thì phải lấy dữ liệu trực tiếp từ trang này (MyPurchaseOrder.jsp) để gửi ajax 
                if (sellerReceivedTrueMoneyGlobal === null || productIdGlobal === null) {
                    $(document).on("click", "[id^=button-exampleModal]", function (event) {
                        let clickedButtonId = event.target.id;
//                    // In ra console để kiểm tra
                        console.log("Clicked button with id: " + clickedButtonId + " at onclick");

                        let orderIdString = clickedButtonId.replace(/\D/g, '');

                        $.ajax({
                            url: 'updateorderstatusnsellerwallet',
                            type: 'POST',
                            data: {
                                orderId: orderIdString
                            },
                            success: function (productId) {
                                productIdGlobal = productId;
                                console.log("Ajax successfully!");
                            },
                            error: function () {
                                console.log("Error when get data from servlet updateorderstatusnsellerwallet POST");
                            }
                        });
                    });
                    $(document).on('shown.bs.modal', '[id^=exampleModal]', function (event) {
                        modalId = event.target.id;
                        // In ra console để kiểm tra
                        console.log("Modal showed with id: " + modalId + " at onclick");
                        // Đoạn mã xử lý sau khi modal được hiển thị
                        console.log('Modal is shown!');

                        // Lấy thông tin từ thẻ <td> với id="truemoneysellergot"
                        let trueMoneySellerGot = $("#" + modalId + " [id^=truemoneysellergot]").text();//trỏ tới truemoneysellergot thông qua id của modal
                        console.log("True Money Seller Got: " + trueMoneySellerGot);
                        sellerReceivedTrueMoneyGlobal = trueMoneySellerGot;
                    });
                }

                function search() {
//                let nameProduct = document.getElementById("nameProduct").value;
//                let optionProductType = document.getElementById("optionProductType").value;
//                let priceProductFrom = document.getElementById('priceProductFrom').value;
//                let priceProductTo = document.getElementById('priceProductTo').value;
                    let currentPage = document.getElementById('currentPage').innerHTML;
                    let notifications = document.getElementById('notification');

                    $.ajax({
                        url: 'purchase',
                        type: 'GET',
                        data: {
//                        nameProduct: nameProduct,
//                        optionProductType: optionProductType,
//                        priceProductFrom: priceProductFrom,
//                        priceProductTo: priceProductTo,
                            currentPage: currentPage
                        },
                        success: function (product) {
                            console.log('Khong co loi gi');
                            // Xóa nội dung cũ trong bảng trước khi hiển thị dữ liệu mới
                            let row = document.getElementById("tableBody");
                            row.innerHTML = "";
                            if (product !== null && product.trim() !== "") {//nếu có dữ liệu phản hồi từ servlet 
                                // Thêm dữ liệu mới vào bảng
                                row.innerHTML = product;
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

                $(document).on("click", "[id^='confirm-information-ok']", function () {
                    confirmOrder();
                });

                //Xác nhận đơn hàng bằng cách click vào button "Xác nhận" ở trang MyPurchasedOrder.jsp
                function confirmOrder() {
                    if (productIdGlobal !== null && sellerReceivedTrueMoneyGlobal !== null) {
                        $.ajax({
                            url: 'updateorderstatusnsellerwallet',
                            type: 'GET',
                            data: {
                                productId: productIdGlobal,
                                sellerReceivedTrueMoney: sellerReceivedTrueMoneyGlobal
                            },
                            success: function (response) {
                                console.log("Ajax updating order status and seller wallet successfully!");
//                                search();
                            },
                            error: function () {
                                console.log("Error in updating order status");
                            }
                        });
                    }
                }
        </script>
    </body>
</html>
