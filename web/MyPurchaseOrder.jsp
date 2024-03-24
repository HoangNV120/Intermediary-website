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
                    <c:forEach var="order" items="${orderList}">
                        <tr>
                            <td>${order.id}</td>
                            <td>${order.productname}</td>
                            <td>${order.hiddenField}</td>
                            <c:choose>
                                <c:when test="${order.status == 1}"><td>Sẵn sàng giao dịch</td></c:when>
                                <c:when test="${order.status == 2}"><td>Đang chờ người mua xác nhận</td></c:when>
                                <c:when test="${order.status == 3}"><td>Hoàn tất</td></c:when>
                                <c:when test="${order.status == 4}"><td>Bên mua khiếu nại sản phẩm không đúng mô tả</td></c:when>
                                <c:when test="${order.status == 5}"><td>Bên bán xác nhận sản phẩm đúng mô tả</td></c:when>
                                <c:when test="${order.status == 6}"><td>Huỷ đơn hàng - Bên bán xác nhận thông tin đơn hàng không chính xác</td></c:when>
                            </c:choose>
                            <td>${order.sellerName}</td>
                            <td>${order.productprice}</td>
                            <td>${order.feePayer ? 'Bên mua' : 'Bên bán'}</td>
                            <td>${order.totalPrice}</td>
                            <td>${order.sellerReceivedTrueMoney}</td>
                            <td>
                                <button type="button" id="button-exampleModal${order.id}" class="btn btn-outline-success" data-bs-toggle="modal" data-bs-target="#exampleModal${order.id}">Chi tiết</button>
                                <div class="modal fade" id="exampleModal${order.id}" tabindex="-1" aria-labelledby="exampleModalLabel${order.id}" aria-hidden="true">
                                    <div class="modal-dialog modal-lg">
                                        <div class="modal-content">
                                            <div class="modal-header">
                                                <h1 class="modal-title fs-5" id="exampleModalLabel${order.id}">Thông tin đơn trung gian</h1>
                                                <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Đóng"></button>
                                            </div>
                                            <div class="modal-body">
                                                <div class="d-flex justify-content-end">
                                                    <c:if test="${order.status == 5}"><button type="button" class="btn btn-danger mb-3" id="reportAdmin${order.id}">Yêu cầu Admin giải quyết</button></c:if>
                                                </div>
                                                <table class="table table-responsive table-bordered table-hover">
                                                    <tbody>
                                                        <tr>
                                                            <td>Mã trung gian</td>
                                                            <td id="o${order.id}">${order.id}</td>
                                                        </tr>
                                                        <tr>
                                                            <td>Chủ đề trung gian</td>
                                                            <td>${order.productname}</td>
                                                        </tr>
                                                        <tr>
                                                            <td>Nội dung ẩn</td>
                                                            <td>${order.hiddenField}</td>
                                                        </tr>
                                                        <tr>
                                                            <td>Loại sản phẩm</td>
                                                            <td>${order.type}</td>
                                                        </tr>
                                                        <tr>
                                                            <td>Trạng thái</td>
                                                             <td>
                                                            <c:choose>
                                                                <c:when test="${order.status == 1}">Sẵn sàng giao dịch</c:when>
                                                                <c:when test="${order.status == 2}">Đang chờ người mua xác nhận</c:when>
                                                                <c:when test="${order.status == 3}">Hoàn tất</c:when>
                                                                <c:when test="${order.status == 4}">Bên mua khiếu nại sản phẩm không đúng mô tả</c:when>
                                                                <c:when test="${order.status == 5}">Bên bán xác nhận sản phẩm đúng mô tả</c:when>
                                                                <c:when test="${order.status == 6}">Huỷ đơn hàng - Bên bán xác nhận thông tin đơn hàng không chính xác</c:when>
                                                            </c:choose>
                                                        </td>
                                                        </tr>
                                                        <tr>
                                                            <td>Người bán</td>
                                                            <td>${order.sellerName}</td>
                                                        </tr>
                                                        <tr>
                                                            <td>Phương thức liên hệ</td>
                                                            <td>${order.productcontact}</td>
                                                        </tr>

                                                        <tr>
                                                            <td>Phạm vi</td>
                                                            <td>
        <c:choose>
            <c:when test="${order.isPrivate == 0}">Công khai</c:when>
            <c:otherwise>Riêng tư</c:otherwise>
        </c:choose>
    </td>
                                                        </tr>

                                                        <tr>
                                                            <td>Giá tiền</td>
                                                            <td>${order.productprice}</td>
                                                        </tr>

                                                        <tr>
                                                            <td>Phí trung gian</td>
                                                            <td>${order.transactionfee}</td>
                                                        </tr>
                                                        <tr>
                                                            <td>Bên chịu phí trung gian</td>
                                                             <td>
        <c:choose>
            <c:when test="${!order.feePayer}">Bên bán</c:when>
            <c:otherwise>Bên mua</c:otherwise>
        </c:choose>
    </td>
                                                        </tr>
                                                        <tr>
                                                            <td>Tổng tiền bên mua đã thanh toán</td>
                                                            <td>${order.totalPrice}</td>
                                                        </tr>
                                                        <tr>
                                                            <td>Tổng tiền bên bán thực nhận</td>
                                                            <td id="truemoneysellergot${order.id}">${order.sellerReceivedTrueMoney}</td>
                                                        </tr>
                                                        <tr>
                                                            <td>Thời gian tạo</td>
                                                            <td>${order.createdAt}</td>
                                                        </tr>
                                                        <tr>
                                                            <td>Cập nhật cuối</td>
                                                            <td>${order.updatedAt}</td>
                                                        </tr>
                                                    </tbody>
                                                </table>
                                                <!-- First Nested Modal - Xác nhận thông tin đơn hàng -->
                                                
                                                
                                                <c:choose>
                                                <c:when test="${order.status==2}">
                                                    <div class="row justify-content-center mb-3 mt-3">
                                                        <div id="button-report" class="col col-3 d-flex justify-content-center">
                                                            <button id="report-order${order.id}" type="button" class="btn d-block mx-auto" style="background-color: #ff3333; color: white">Khiếu nại</button>
                                                        </div>
                                                        <div id="button-confirm-info" class="col col-3 d-flex justify-content-center">
                                                            <button type="button" class="btn btn-success" data-bs-toggle="modal" data-bs-target="#confirmModal${order.id}">Xác nhận</button>
                                                        </div>
                                                    </div>
                                                </c:when>
                                                <c:when test="${order.status==5}">
                                                    <div class="row justify-content-center mb-3 mt-3">
                                                        <div id="button-confirm-info" class="col col-3 d-flex justify-content-center">
                                                            <button type="button" class="btn btn-success" data-bs-toggle="modal" data-bs-target="#confirmModalAfterCheckAgain">Xác nhận</button>
                                                        </div>
                                                    </div>
                                                </c:when>
                                            </c:choose>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                                <!-- Second Nested Modal - Hoàn tất giao dịch -->
                                <div class="modal fade" id="confirmModal${order.id}" tabindex="-1" aria-labelledby="confirmModalLabel${order.id}" aria-hidden="true">
                                    <div class="modal-dialog">
                                        <div class="modal-content">
                                            <div class="modal-header">
                                                <h1 class="modal-title fs-5" id="confirmModalLabel${order.id}">Xác nhận thông tin đơn hàng</h1>
                                                <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                                            </div>
                                            <div class="modal-body">
                                                <div>Bạn xác nhận rằng thông tin bên bán cung cấp là đúng mô tả?</div>
                                            </div>
                                            <div class="modal-footer">
                                                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Huỷ</button>
                                                <button id="confirm-information-ok${order.id}" type="button" class="btn btn-success" data-bs-toggle="modal" data-bs-target="#successModal${order.id}">Xác nhận</button>
                                            </div>
                                        </div>
                                    </div>
                                </div>

                                <!-- Third Nested Modal - Hoàn tất giao dịch -->
                                <div class="modal fade" id="successModal${order.id}" tabindex="-1" aria-labelledby="successLabel${order.id}" aria-hidden="true">
                                    <div class="modal-dialog">
                                        <div class="modal-content">
                                            <div class="modal-header">
                                                <h1 class="modal-title fs-5" id="successLabel${order.id}">Hoàn tất giao dịch</h1>
                                                <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                                            </div>
                                            <div class="modal-body">
                                                <div>Giao dịch của bạn đã được hoàn tất. Cảm ơn bạn đã sử dụng dịch vụ của chúng tôi!</div>
                                            </div>
                                            <div class="modal-footer">
                                                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Đóng</button>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                                <!-- End Third Nested Modal -->
                            </td>
                        </tr>
                    </c:forEach>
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
        <!--Modal Xác nhận khiếu nại-->
        <div class="modal fade" id="reportModal" tabindex="-1" aria-labelledby="reportLabel" aria-hidden="true">
            <div class="modal-dialog">
                <div class="modal-content">
                    <div class="modal-header">
                        <h1 class="modal-title fs-5" id="reportLabel">Khiếu nại thông tin đơn hàng</h1>
                        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                    </div>
                    <div class="modal-body">
                        <div>Bạn cho rằng thông tin đơn hàng của bên bán cung cấp không chính xác?</div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Đóng</button>
                        <button type="button" class="btn btn-success" id="confirmButtonReport">Xác nhận</button>
                    </div>
                </div>
            </div>
        </div>
        <!-- Modal "Hoàn tất khiếu nại" -->
        <div class="modal fade" id="acceptedConfirmReport" tabindex="-1" aria-labelledby="acceptLabel" aria-hidden="true">
            <div class="modal-dialog">
                <div class="modal-content">
                    <div class="modal-header">
                        <h1 class="modal-title fs-5" id="acceptLabel">Khiếu nại thông tin đơn hàng</h1>
                        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                    </div>
                    <div class="modal-body">
                        <div>Khiếu nại thành công và đang chờ người bán kiểm tra lại sản phẩm.</div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Đóng</button>
                    </div>
                </div>
            </div>
        </div>

        <!--Modal "Đã xác nhận rồi, không thể khiếu nại"-->
        <div class="modal fade" id="alreadyConfirmModal" tabindex="-1" aria-labelledby="c" aria-hidden="true">
            <div class="modal-dialog">
                <div class="modal-content">
                    <div class="modal-header">
                        <h1 class="modal-title fs-5" id="alreadyLabel">Xác nhận thông tin đơn hàng</h1>
                        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                    </div>
                    <div class="modal-body">
                        <div>Bạn đã xác nhận đơn hàng này trước đó và không thể khiếu nại.</div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Đóng</button>
                    </div>
                </div>
            </div>
        </div>
        <!--Modal--> 
        <div class="modal fade" id="confirmModalAfterCheckAgain" tabindex="-1" aria-labelledby="c" aria-hidden="true">
            <div class="modal-dialog">
                <div class="modal-content">
                    <div class="modal-header">
                        <h1 class="modal-title fs-5" id="confirmModalAfterCheckAgainLabel">Xác nhận thông tin đơn hàng</h1>
                        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                    </div>
                    <div class="modal-body">
                        <div>Bạn xác nhận rằng thông tin bên bán cung cấp là đúng mô tả?</div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Huỷ</button>
                        <button id="after-check-again" type="button" class="btn btn-success" data-bs-dismiss="modal">Xác nhận</button>
                    </div>
                </div>
            </div>
        </div>
        <!--Modal-->
        <div class="modal fade" id="successModalAfterCheckAgain" tabindex="-1" aria-labelledby="c" aria-hidden="true">
            <div class="modal-dialog">
                <div class="modal-content">
                    <div class="modal-header">
                        <h1 class="modal-title fs-5" id="successModalAfterCheckAgainLabel">Hoàn tất giao dịch</h1>
                        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                    </div>
                    <div class="modal-body">
                        <div>Giao dịch của bạn đã được hoàn tất. Cảm ơn bạn đã sử dụng dịch vụ của chúng tôi!</div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Đóng</button>
                    </div>
                </div>
            </div>
        </div>
        <script>
            //                document.addEventListener("DOMContentLoaded", function () {
            //                    search();
            //                });

            let productIdGlobal;
            console.log("productId: " + productIdGlobal);
            //                Trường hợp dữ liệu trên ở session == null => tức là không có thông tin bắt nguồn từ trang "Thông tin đơn trung gian" - "IntermediateOrderInformation.jsp"
            //                Thì phải lấy dữ liệu trực tiếp từ trang này (MyPurchaseOrder.jsp) để gửi ajax 
            $(document).on("click", "[id^=button-exampleModal]", function (event) {
                let clickedButtonId = event.target.id;
                //                    // In ra console để kiểm tra
                console.log("Clicked button with id: " + clickedButtonId + " at onclick");

                let orderIdString = clickedButtonId.replace(/\D/g, '');

                $.ajax({
                    url: 'updateorderstatusnsellerwallet',
                    type: 'POST',
                    data: {
                        orderId: orderIdString //lay orderId tu viec click vao 1 modal chi tiet bat ki cua 1 san pham cu the => lay ra productId by orderId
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

            });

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
                $.ajax({
                    url: 'updateorderstatusnsellerwallet',
                    type: 'GET',
                    data: {
                        productIdByOrderId: productIdGlobal
                    },
                    success: function (response) {
                        console.log("Ajax updating order status and seller wallet successfully!");
                    },
                    error: function () {
                        console.log("Error in updating order status");
                    }
                });
            }

            $(document).on('shown.bs.modal', '[id^=confirmModalAfterCheckAgain]', function (event) {
                $("[id^='exampleModal']").modal('hide');
                $(document).on("click", "[id^='after-check-again']", function () {
                    $("#confirmModalAfterCheckAgain").modal('hide');
                    console.log("productId after confirm one more time: " + productIdGlobal);
                    confirmOrderAfterBuyerCheckAgain();
                });
            });

            //Xác nhận đơn hàng sau khi kiểm tra lại lần 2 
            function confirmOrderAfterBuyerCheckAgain() {
                $.ajax({
                    url: 'updateorderstatusreport',
                    type: 'GET',
                    data: {
                        productIdByOrderId: productIdGlobal,
                        orderStt: 3
                    },
                    success: function (response) {
                        console.log("Ajax updating order status and seller wallet successfully!");
                        $("#successModalAfterCheckAgain").modal('show');
                    },
                    error: function () {
                        console.log("Error in updating order status");
                    }
                });
            }


            $(document).on("click", "[id^='report-order']", function () {
                $("[id^='exampleModal']").modal('hide');
                $('#reportModal').modal('show');
                // Khi button trong modal được click
                $(document).on('click', '#confirmButtonReport', function () {
                    $('#reportModal').modal('hide');
                    $('#acceptedConfirmReport').modal('show');
                    // Thực hiện AJAX request với productIdGlobal
                    let orderStt = 4;
                    $.ajax({
                        url: 'updateorderstatusreport',
                        type: 'GET',
                        data: {
                            productId: productIdGlobal,
                            orderStt: orderStt
                        },
                        success: function (response) {
                            console.log("Ajax successfully when sending request to update order status (4)!");
                        },
                        error: function () {
                            console.log("Error in updating order status");
                        }
                    });
                    $('#button-confirm').remove();
                    $('#button-report').remove();
                });
            });

        </script>
    </body>
</html>
