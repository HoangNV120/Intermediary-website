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
        <link rel="stylesheet" href="./style_CSS/homePage.css">
        <style>
            .position-relative{
                margin-top: 20px;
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
                                    <table class="table table-responsive table-bordered table-hover">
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
                                            </tr>
                                        </thead>
                                        <tbody id="tablebody">
                                        <c:forEach items="${withdrawList}" var="x">
                                            <tr>
                                                <td>${x.id}</td>
                                                <td>${x.status}</td>
                                                <td>${x.withdrawAmount}</td>
                                                <td>${x.bankAccountNumber}</td>
                                                <td>${x.bankAccountName}</td>
                                                <td>${x.bankName}</td>
                                                <td>${x.response}</td>
                                                <td>${x.createdAt}</td>
                                                <td>${x.updatedAt}</td>
                                            </tr>
                                        </c:forEach>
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

        <link href="https://pay.vnpay.vn/lib/vnpay/vnpay.css" rel="stylesheet" />
        <script src="https://pay.vnpay.vn/lib/vnpay/vnpay.min.js"></script>
        <script
            src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"
            integrity="sha384-C6RzsynM9kWDrMNeT87bh95OGNyZPhcTNXj1NW7RuBCsyN/o0jlpcV8Qyq46cDfL"
            crossorigin="anonymous"
        ></script>
        <script>
            function formatCurrency(input) {
                // Xóa tất cả các dấu chấm trước khi định dạng
                let value = input.value.replace(/\,/g, '');

                // Định dạng lại số tiền thành chuỗi có dấu chấm phân cách hàng nghìn
                value = value.replace(/\D/g, "").replace(/\B(?=(\d{3})+(?!\d))/g, ",");

                // Gán giá trị đã định dạng trở lại vào trường input
                input.value = value;
            }
        </script>       
    </body>
</html>