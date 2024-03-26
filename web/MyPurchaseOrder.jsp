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
        <script src="https://cdn.datatables.net/2.0.1/js/dataTables.min.js"></script>
        <script src="https://cdn.rawgit.com/alvaro-prieto/colResizable/master/colResizable-1.6.min.js"></script>
        <link rel="stylesheet" href="https://cdn.datatables.net/2.0.1/css/dataTables.dataTables.css">
        <!--<link rel="stylesheet" href="./style_CSS/publicMarket.css">-->
        <link rel="stylesheet" href="./style_CSS/homePage.css">
        <style>
            .position-relative{
                margin-top: 20px;
            }
            #example td {
                overflow: hidden;
                text-overflow: ellipsis;
                white-space: nowrap;
            }
            #example th {
                overflow: hidden;
                text-overflow: ellipsis;
                white-space: nowrap;
                text-align: center;
            }
        </style>
    </head>
    <body>
        <jsp:include page="header.jsp"></jsp:include>
        <!-- Header -->
        <div class="d-flex mt-5 mx-5 mb-4">
            <h3>Đơn mua của tôi</h3>
        </div>

        <div class="container-fluid" >
            <table class="table table-responsive table-bordered table-hover" id="example">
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

            var customLanguage = {
                "sLengthMenu": "Hiển thị _MENU_ bản ghi mỗi trang",
                "sInfo": "Hiển thị _START_ đến _END_ trong tổng số _TOTAL_ bản ghi",
                "sInfoEmpty": "Hiển thị từ 0 đến 0 trong tổng số 0 bản ghi",
                "sInfoFiltered": "(đã lọc từ tổng số _MAX_ bản ghi)",
                "sZeroRecords": "Không tìm thấy bản ghi phù hợp",
                "sSearch": "Tìm kiếm:"
            };
            
            $(document).ready(function () {
                var order = null;
                var table = $('#example').DataTable({
                    "dom": 'lrtip',
                    "processing": true,
                    "serverSide": true,
                    "lengthMenu": [[5, 10, 15, 20, 25], [5, 10, 15, 20, 25]],
                    "language": customLanguage,
                    "ajax": {
                        "url": "purchase",
                        "type": "POST",
                        "data": function (d) {
                            if (order !== null) {
                                var columnIndex = order[0][0];
                                var columnDirection = order[0][1];
                                d.columnIndex = columnIndex;
                                d.columnDirection = columnDirection;
                            }
                            return d;
                        }
                    },
                    "columns": [
                        {"data": "id"},
                        {"data": "productname"},
                        {"data": "hiddenField"},
                        {"data": "status",
                            "render": function (data, type, row) {
                                switch (data) {
                                    case 1:
                                        return "Sẵn sàng giao dịch";
                                    case 2:
                                        return "Đang chờ người mua xác nhận";
                                    case 3:
                                        return "Hoàn tất";
                                    case 4:
                                        return "Bên mua khiếu nại sản phẩm không đúng mô tả";
                                    case 5:
                                        return "Bên bán xác nhận sản phẩm đúng mô tả";
                                    case 6:
                                       return "Huỷ đơn hàng - Bên bán xác nhận thông tin đơn hàng không chính xác";
                                }
                            }
                        },
                        {"data": "sellerName"},
                        {"data": "productprice"},
                        {"data": "feePayer",
                            "render": function (data, type, row) {
                                if(data === true){
                                    return "Bên mua";
                                }else{
                                    return "Bên bán";
                                }
                            }
                        },
                        {"data": "totalPrice"},
                        {"data": "sellerReceivedTrueMoney"},
                        {
                            "data": "id",
                            "render": function (data, type, row) {
                                return '<button type="button" data-id="' + data + '" id="button-exampleModal' + data + '" class="btn btn-outline-success" data-bs-toggle="modal" data-bs-target="#exampleModal' + data + '">Chi tiết</button>';
                            
                            }
                        }
                        
                   
                      
                    ]
                });
                
                
                table.on('init.dt', function () {
                    order = table.order();
                });
                $("#example").colResizable({
                    liveDrag: true,
                    gripInnerHtml: "<div class='grip'></div>",
                    draggingClass: "dragging",
                    resizeMode: 'fit'
                });
                const detailModal = new bootstrap.Modal(document.getElementById('detailModal'));
                $(document).on('click', '#detailModal .btn-close', function () {
                    detailModal.hide();
                });
                $('#request .btn-success').click(function () {
                    // Lấy dữ liệu từ các trường input
                    var withdrawAmount = removeCommas($('#withdrawAmountInput').val());
                    var bankAccountNumber = $('#bankAccountNumberInput').val();
                    var bankAccountName = $('#bankAccountNameInput').val();
                    var bankName = $('#bankNameInput').val();

                    // Kiểm tra xem các trường thông tin có được điền đầy đủ hay không
                    if (withdrawAmount === '' || bankAccountNumber === '' || bankAccountName === '' || bankName === '') {
                        // Hiển thị thông báo lỗi nếu thông tin không đầy đủ
                        alert('Vui lòng điền đầy đủ thông tin.');
                        return;
                    }

                    // Kiểm tra xem số tiền nhập vào có phải là số không
                    if (isNaN(withdrawAmount)) {
                        // Hiển thị thông báo lỗi nếu số tiền không phải là số
                        alert('Số tiền phải là một số.');
                        return;
                    }

                    // Kiểm tra xem số tiền nhập vào có lớn hơn hoặc bằng 100,000 không
                    if (parseInt(withdrawAmount) < 100000) {
                        // Hiển thị thông báo lỗi nếu số tiền nhỏ hơn 100,000
                        alert('Số tiền phải lớn hơn hoặc bằng 100,000 đồng.');
                        return;
                    }

                    // Nếu thông tin hợp lệ, tiếp tục quá trình gửi yêu cầu
                    // Hiển thị giá trị số tiền rút vào modal xác nhận
                    $('#withdrawAmount').text(withdrawAmount);
                    // Cập nhật nội dung của phần body trong modal xác nhận
                    $('#confirmRequestModal .modal-body p').text('Bạn có chắc chắn muốn gửi yêu cầu rút tiền số tiền ' + withdrawAmount + ' vào tài khoản?');
                    // Hiển thị modal xác nhận trước khi gửi yêu cầu
                    $('#confirmRequestModal').modal('show');
                });
                // Xử lý sự kiện khi nhấn nút "Xác nhận" trong modal xác nhận
                $('#confirmRequestModal .btn-confirm').click(function () {
                    // Ẩn modal xác nhận
                    $('#confirmRequestModal').modal('hide');
                    // Hiển thị modal "Đang chờ xử lý"
                    // $('#processingModal').modal('show');
                    // Lấy dữ liệu từ các trường input
                    var withdrawAmount = removeCommas($('#withdrawAmountInput').val());
                    var bankAccountNumber = $('#bankAccountNumberInput').val();
                    var bankAccountName = $('#bankAccountNameInput').val();
                    var bankName = $('#bankNameInput').val();
                    // Thực hiện kiểm tra dữ liệu ở đây (ví dụ: kiểm tra xem các trường có rỗng không)

                    // Gửi dữ liệu đến máy chủ bằng AJAX
                    $.ajax({
                        url: 'createwithdraw', // Thay đổi thành URL của máy chủ của bạn
                        type: 'POST',
                        data: {
                            withdrawAmount: withdrawAmount,
                            bankAccountNumber: bankAccountNumber,
                            bankAccountName: bankAccountName,
                            bankName: bankName
                        },
                        dataType: 'json',
                        success: function (response) {
                            // $('#processingModal').modal('hide'); // Ẩn modal "Đang chờ xử lý"
                            // Kiểm tra giá trị của response.action
                            if (response.action === true) { // Kiểm tra là chuỗi "true"
                                $('#successModal').modal('show');
                            } else if (response.action === false) { // Kiểm tra là chuỗi "false"
                                $('#errorModal').modal('show');
                            } else {
                                // Nếu response.action không phải là chuỗi "true" hoặc "false"
                                console.error("Invalid value for response.action:", response.action);
                            }
                            // Đóng modal sau khi gửi dữ liệu thành công
                            $('#request').modal('hide');
                            // Làm mới bảng dữ liệu hoặc thực hiện các thao tác cần thiết khác
                            table.draw();
                        },
                        error: function (xhr, status, error) {
                            // Xử lý lỗi khi không thể gửi dữ liệu đến máy chủ
                            // Hiển thị modal thông báo thất bại
                            // $('#processingModal').modal('hide');
                            console.error(error);
                        }
                    });
                });
            });
            
            
            $('#example').on('click', '[id^=button-exampleModal]', function () {
                var id = $(this).data('id'); // Lấy ID từ thuộc tính data-id của nút
                // Gửi AJAX request để lấy dữ liệu
                $.ajax({
                    url: 'withdrawdetails',
                    type: 'POST',
                    data: {id: id}, // Gửi ID trong request
                    success: function (response) {
                        // Hiển thị dữ liệu trong modal
                        $('#detailModalBody').empty(); // Xóa nội dung cũ của modal body trước khi thêm mới
                        var detailHtml = '<div class="row">';
                        detailHtml += '<div class="col-md-12">';
                        detailHtml += '<div class="card-group">';
                        detailHtml += '<div class="card">';
                        detailHtml += '<div class="card-header">';
                        detailHtml += '<h3 class="mb-0"></h3>';
                        detailHtml += '</div>';
                        detailHtml += '<div class="card-body">';
// ID
                        detailHtml += '<div class="position-relative row form-group">';
                        detailHtml += '<div class="form-label-horizontal col-md-3">';
                        detailHtml += '<label><b>ID:</b></label>';
                        detailHtml += '</div>';
                        detailHtml += '<div class="col-md-9">';
                        detailHtml += '<input type="text" class="form-control" disabled value="' + response.id + '">';
                        detailHtml += '</div>';
                        detailHtml += '</div>';
// Status
                        detailHtml += '<div class="position-relative row form-group">';
                        detailHtml += '<div class="form-label-horizontal col-md-3">';
                        detailHtml += '<label><b>Trạng thái xử lý:</b></label>';
                        detailHtml += '</div>';
                        detailHtml += '<div class="col-md-9">';
                        let statusText = '';
                        switch (response.status) {
                            case 1:
                                statusText = 'Mới tạo';
                                break;
                            case 2:
                                statusText = 'Chờ chuyển khoản';
                                break;
                            case 3:
                                statusText = 'Hoàn thành';
                                break;
                            case 4:
                                statusText = 'Bị từ chối';
                                break;
                            case 5:
                                statusText = 'Bị lỗi';
                                break;
                            default:
                                statusText = response.status;
                        }
                        detailHtml += '<input type="text" class="form-control" disabled value="' + statusText + '">';
                        detailHtml += '</div>';
                        detailHtml += '</div>';
// Withdraw Amount
                        detailHtml += '<div class="position-relative row form-group">';
                        detailHtml += '<div class="form-label-horizontal col-md-3">';
                        detailHtml += '<label><b>Số tiền rút:</b></label>';
                        detailHtml += '</div>';
                        detailHtml += '<div class="col-md-9">';
                        detailHtml += '<input type="text" class="form-control" disabled value="' + response.withdrawAmount + '">';
                        detailHtml += '</div>';
                        detailHtml += '</div>';
// Bank Account Number
                        detailHtml += '<div class="position-relative row form-group">';
                        detailHtml += '<div class="form-label-horizontal col-md-3">';
                        detailHtml += '<label><b>Số tài khoản ngân hàng:</b></label>';
                        detailHtml += '</div>';
                        detailHtml += '<div class="col-md-9">';
                        detailHtml += '<input type="text" class="form-control" disabled value="' + response.bankAccountNumber + '">';
                        detailHtml += '</div>';
                        detailHtml += '</div>';
// Bank Account Name
                        detailHtml += '<div class="position-relative row form-group">';
                        detailHtml += '<div class="form-label-horizontal col-md-3">';
                        detailHtml += '<label><b>Tên chủ tài khoản:</b></label>';
                        detailHtml += '</div>';
                        detailHtml += '<div class="col-md-9">';
                        detailHtml += '<input type="text" class="form-control" disabled value="' + response.bankAccountName + '">';
                        detailHtml += '</div>';
                        detailHtml += '</div>';
// Bank Name
                        detailHtml += '<div class="position-relative row form-group">';
                        detailHtml += '<div class="form-label-horizontal col-md-3">';
                        detailHtml += '<label><b>Ngân hàng:</b></label>';
                        detailHtml += '</div>';
                        detailHtml += '<div class="col-md-9">';
                        detailHtml += '<input type="text" class="form-control" disabled value="' + response.bankName + '">';
                        detailHtml += '</div>';
                        detailHtml += '</div>';
// Response
                        detailHtml += '<div class="position-relative row form-group">';
                        detailHtml += '<div class="form-label-horizontal col-md-3">';
                        detailHtml += '<label><b>Phản hồi:</b></label>';
                        detailHtml += '</div>';
                        detailHtml += '<div class="col-md-9">';
                        detailHtml += '<input type="text" class="form-control" disabled value="' + response.response + '">';
                        detailHtml += '</div>';
                        detailHtml += '</div>';
// Created At
                        detailHtml += '<div class="position-relative row form-group">';
                        detailHtml += '<div class="form-label-horizontal col-md-3">';
                        detailHtml += '<label><b>Thời gian tạo:</b></label>';
                        detailHtml += '</div>';
                        detailHtml += '<div class="col-md-9">';
                        detailHtml += '<input type="text" class="form-control" disabled value="' + response.createdAt + '">';
                        detailHtml += '</div>';
                        detailHtml += '</div>';
// Updated At
                        detailHtml += '<div class="position-relative row form-group">';
                        detailHtml += '<div class="form-label-horizontal col-md-3">';
                        detailHtml += '<label><b>Cập nhật lần cuối:</b></label>';
                        detailHtml += '</div>';
                        detailHtml += '<div class="col-md-9">';
                        detailHtml += '<input type="text" class="form-control" disabled value="' + response.updatedAt + '">';
                        detailHtml += '</div>';
                        detailHtml += '</div>';
                        detailHtml += '</div>'; // Kết thúc card-body
                        detailHtml += '</div>'; // Kết thúc card
                        detailHtml += '</div>'; // Kết thúc card-group
                        detailHtml += '</div>'; // Kết thúc col-md-12
                        detailHtml += '</div>'; // Kết thúc row

                        $('#detailModalBody').append(detailHtml);
                        // Hiển thị modal
                        $('#detailModal').modal('show');
                    },
                    error: function (xhr, status, error) {
                        // Xử lý lỗi khi không thể lấy dữ liệu từ server
                        console.error(error);
                    }
                });
            });
            
            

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
