<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="utf-8">
        <meta http-equiv="X-UA-Compatible" content="IE=edge">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <!-- The above 3 meta tags *must* come first in the head; any other head content must come *after* these tags -->
        <meta name="description" content="">
        <meta name="author" content="">
        <title>Yêu cầu rút tiền</title>
        <!-- Bootstrap core CSS -->
        <link href="/vnpay_jsp/assets/bootstrap.min.css" rel="stylesheet"/>
        <!-- Custom styles for this template -->
        <link href="/vnpay_jsp/assets/jumbotron-narrow.css" rel="stylesheet">      
        <script src="/vnpay_jsp/assets/jquery-1.11.3.min.js"></script>
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
        <link
            rel="stylesheet"
            href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css"
            />
        <link
            href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
            rel="stylesheet"
            integrity="sha384-T3c6CoIi6uLrA9TneNEoa7RxnatzjcDSCmG1MXxSR1GAsXEV/Dwwykc2MPK8M2HN"
            crossorigin="anonymous"
            />
        <script src="https://cdn.datatables.net/2.0.1/js/dataTables.min.js"></script>
        <script src="https://cdn.rawgit.com/alvaro-prieto/colResizable/master/colResizable-1.6.min.js"></script>
        <link rel="stylesheet" href="https://cdn.datatables.net/2.0.1/css/dataTables.dataTables.css">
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
            <div class="container mb-5">
                <div class="row">
                    <div class="col-md-12">
                        <div class="card-group mt-3">
                            <div class="card">
                                <div class="card-header">
                                    <div class="row">
                                        <div class="col">
                                            <h3>Yêu cầu Rút Tiền</h3>
                                        </div>
                                        <div class="col-md-3">
                                            <button class="btn btn-outline-success" data-bs-toggle="modal" data-bs-target="#request">Tạo yêu cầu rút tiền mới</button>
                                        </div>
                                    </div>
                                </div>
                                <div class="card-body">
                                    <table id="example" class="table table-responsive table-bordered table-hover">
                                        <thead class="text-center">
                                            <tr>
                                                <th scope="col" >Mã Yêu cầu</th>
                                                <th scope="col" >Trạng thái xử lý</th>
                                                <th scope="col" >Số tiền rút</th>`
                                                <th scope="col" >Số tài khoản</th>
                                                <th scope="col">Chủ tài khoản</th>
                                                <th scope="col" >Tên ngân hàng</th>
                                                <th scope="col" >Phản hồi</th>
                                                <th scope="col" >Thời gian tạo</th>                 
                                                <th scope="col" >Cập nhật cuối</th>   
                                                <th scope="col" >Hành động</th>    
                                            </tr>
                                        </thead>
                                        <tbody>
                                        </tbody>
                                    </table>
                                </div>
                            </div>
                        </div>         
                    </div>
                </div>
            </div>
        <jsp:include page="footer.jsp"></jsp:include>
        <!--Modal cho việc yêu cầu rút tiền-->
        <div id="request" class="modal" tabindex="-1">
            <div class="modal-dialog">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title">Yêu cầu rút tiền</h5>
                    </div>
                    <div class="modal-body">
                        <div autocomplete="off">
                            <div class="position-relative row form-group">
                                <div class="form-label-horizontal col-md-4">
                                    <label >
                                        <p>Số tiền rút (*) </p>
                                    </label>
                                </div>
                                <div class="col-md-8">
                                    <input id="withdrawAmountInput" type="text" class="form-control" value="" oninput="formatCurrency(this)">
                                    <div></div>
                                </div>
                            </div>
                            <div class="position-relative row form-group">
                                <div class="form-label-horizontal col-md-4">
                                    <label >
                                        <p>Số tài khoản (*) </p>
                                    </label>
                                </div>
                                <div class="col-md-8">
                                    <input type="text" class="form-control" value="" >
                                </div>
                            </div>
                            <div class="position-relative row form-group">
                                <div class="form-label-horizontal col-md-4">
                                    <label >
                                        <p>Chủ tài khoản (*) </p>
                                    </label>
                                </div>
                                <div class="col-md-8">
                                    <input type="text" class="form-control" value="" >
                                </div>
                            </div>
                            <div class="position-relative row form-group">
                                <div class="form-label-horizontal col-md-4">
                                    <label >
                                        <p>Tên ngân hàng (*) </p>
                                    </label>
                                </div>
                                <div class="col-md-8">
                                    <input type="text" class="form-control" value="" placeholder="Ex: MBBank(MB), VietcomBank(VCB)">
                                </div>
                            </div>
                        </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Hủy</button>
                        <button type="button" class="btn btn-success" >Xác nhận</button>
                    </div>
                </div>
            </div>
        </div>
        <!--Modal hiển thị chi tiết-->
        <div class="modal fade" id="detailModal" tabindex="-1" aria-labelledby="detailModalLabel" aria-hidden="true">
            <div class="modal-dialog">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title" id="detailModalLabel">Chi tiết Yêu cầu Rút Tiền</h5>
                        <button type="button" class="btn-close" data-dismiss="modal" aria-label="Close"></button>
                    </div>
                    <div class="modal-body" id="detailModalBody">
                        <!-- Thông tin chi tiết yêu cầu rút tiền sẽ được hiển thị ở đây -->
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Đóng</button>
                    </div>
                </div>
            </div>
        </div>


        <link href="https://pay.vnpay.vn/lib/vnpay/vnpay.css" rel="stylesheet" />
        <script src="https://pay.vnpay.vn/lib/vnpay/vnpay.min.js"></script>
        <script
            src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"
            integrity="sha384-C6RzsynM9kWDrMNeT87bh95OGNyZPhcTNXj1NW7RuBCsyN/o0jlpcV8Qyq46cDfL"
            crossorigin="anonymous"
        ></script>
        <script>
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
                        "url": "withdraw",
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
                        {"data": "status",
                            "render": function (data, type, row) {
                                switch (data) {
                                    case 1:
                                        return "Mới tạo";
                                    case 2:
                                        return "Chờ chuyển khoản";
                                    case 3:
                                        return "Hoàn thành";
                                    case 4:
                                        return "Bị từ chối";
                                    case 5:
                                        return "Bị lỗi";
                                }
                            }
                        },
                        {"data": "withdrawAmount"},
                        {"data": "bankAccountNumber"},
                        {"data": "bankAccountName"},
                        {"data": "bankName"},
                        {"data": "response"},
                        {"data": "createdAt"},
                        {"data": "updatedAt"},
                        {
                            "data": "id",
                            "render": function (data, type, row) {
                                return '<button class="btn btn-info btn-detail" data-id="' + data + '">Chi tiết</button>';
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
            });
            $('#example').on('click', '.btn-detail', function () {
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
            function formatCurrency(input) {
                // Xóa tất cả các dấu phẩy trước khi định dạng
                let value = input.value.replace(/\,/g, '');
                // Định dạng lại số tiền thành chuỗi có dấu phẩy phân cách hàng nghìn
                value = value.replace(/\D/g, "").replace(/\B(?=(\d{3})+(?!\d))/g, ",");
                // Gán giá trị đã định dạng trở lại vào trường input
                input.value = value;
            }

        </script>       
    </body>
</html>