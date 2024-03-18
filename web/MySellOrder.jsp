
<%-- 
    Document   : MySellOrder
    Created on : Feb 17, 2024, 11:02:54 PM
    Author     : HP
--%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Đơn bán của tôi</title>
        <link rel="icon" href="./logo_icon_blabla/ITS_logo_4.jpg">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css"/>
        <!--<link rel="stylesheet" href="./style_CSS/publicMarket.css">-->
        <link rel="stylesheet" href="./style_CSS/homePage.css">
        <link rel="stylesheet" href="./style_CSS/mysellorder.css">
        <script src="https://cdn.tiny.cloud/1/bx3vwiu5lz8ije9a243zzdi3n6s24zrhj5lz4omwryza2mai/tinymce/6/tinymce.min.js" referrerpolicy="origin"></script>
        <style>
            .position-relative{
                margin-bottom: 20px
            }
        </style>

        <script>
            tinymce.init({
                selector: 'p'
            });
        </script>
    </head>
    <body>
        <jsp:include page="header.jsp"></jsp:include>
            <!-- Header -->
            <div class=" row d-flex mt-5 mx-5 mb-4" style="margin: auto" >
                <div class="col">
                    <h3>Đơn bán của tôi</h3>
                </div>
                <div class="col-md-3 text-center">
                    <button type="button" class="btn btn-outline-success" data-bs-toggle="modal" data-bs-target="#addProductModal" >Thêm mới</button>
                </div>
            </div>
            <div class="container-fluid" style="margin: auto">
                <table class="table table-responsive table-bordered table-hover">
                    <thead class="text-center">
                        <tr>
                            <th scope="col" >Mã trung gian</th>
                            <th scope="col" >Chủ đề trung gian</th>
                            <th scope="col" >Trạng thái</th>
                            <th scope="col">Người mua</th>
                            <th scope="col" >Phương thức liên hệ</th>
                            <th scope="col">Công khai/Riêng tư</th>
                            <th scope="col" >Giá tiền</th>
                            <th scope="col" >Bên chịu phí</th>                 
                            <th scope="col" >Loại sản phẩm</th>                 
                            <th scope="col" >Hành động</th>          
                        </tr>
                    </thead>
                    <tbody id="tablebody">
                        <!--                        <tr>
                                                    <td></td>
                                                    <td></td>
                                                    <td></td>
                                                    <td></td>
                                                    <td></td>
                                                    <td></td>
                                                    <td></td>
                                                    <td></td>
                                                    <td></td>                
                                                </tr>                    -->
                    <%--<c:forEach items="${order}" let="o">--%>
                    <!--                        <tr>
                                                <td>${o.id}</td>
                                                <td>${o.name}</td>
                                                <td>${o.status}</td>
                                                <td>${o.createdBy}</td>
                                                <td>${o.contact}</td>
                                                <td>${o.isPrivate}</td>
                                                <td>${o.price}</td>
                                                <td>${o.type}</td>
                                                <td>
                                                    <div class="d-flex justify-content-center">
                                                        <button class="btn btn-success btn-circle mx-2 " data-bs-toggle="modal" data-bs-target="#detailModal">
                                                            <i class="fas fa-eye"></i>
                                                        </button>
                                                        <button class="btn btn-dark btn-circle mx-2 " data-bs-toggle="modal" data-bs-target="#historyModal">
                                                            <i class="fas fa-history"></i>
                                                        </button>
                                                    </div>
                                                </td>
                                            </tr>-->
                    <%--</c:forEach>--%>
                </tbody>
            </table>
        </div>

        <!--        <nav class="mt-4 "id="nav-pagination" style="" >
                    <ul class="pagination justify-content-center">
                        <li class="page-item"><a id="preButton" class="page-link " onclick=""><</a></li>
                        <li class="page-item"><a id="currentPage"class="page-link point">2</a></li>
                        <li class="page-item"><a id="nextButton" class="page-link point" onclick="Load()">></a></li>
                    </ul>
                </nav>-->
        <nav class="mt-4" id="nav-pagination">
            <!--mặc định là để display none cho pagination vì lúc này chưa hiển thị bản ghi-->
            <ul class="pagination justify-content-center">
                <!-- Nút "Previous" -->
                <li class="page-item">
                    <a id="preButton" class="page-link " style="display: none"  onclick="updateDirection('previous')"><</a>
                </li>
                <li class="page-item"><a id="currentPage" class="page-link button-fake">1</a></li>
                <!-- Nút "Next" -->
                <li class="page-item ">
                    <a id="nextButton" class="page-link " onclick="updateDirection('next')">></a>
                </li>
            </ul>
        </nav>

        <div id="addProductModal" class="modal" tabindex="-1">
            <div class="modal-dialog modal-dialog-scrollable modal-lg">
                <div class="modal-content">
                    <div class="modal-body" id="productDetail">
                        <div class="row">
                            <div class="col-md-12">
                                <div class="card-group">
                                    <div class="card">
                                        <div class="card-header">
                                            <h3 class="mb-0">Thông tin mặt hàng trung gian</h3>
                                        </div>
                                        <div class="card-body">
                                            <div class="position-relative row form-group">
                                                <div class="form-label-horizontal col-md-3">
                                                    <label><b>Chủ đề trung gian</b></label>
                                                </div>
                                                <div class="col-md-9">
                                                    <input id="name" rows="2" class="form-control"/>
                                                </div>
                                            </div>
                                            <div class="position-relative row form-group">
                                                <div class="form-label-horizontal col-md-3">
                                                    <label><b>Giá tiền</b></label>
                                                </div>
                                                <div class="col-md-9">
                                                    <input id="price" type="text" class="form-control" value="">
                                                </div>
                                            </div>
                                            <div class="position-relative row form-group">
                                                <div class="form-label-horizontal col-md-3">
                                                    <label><b>Bên chịu phí trung gian</b></label>
                                                </div>
                                                <div class="col-md-9">
                                                    <button id="buttonBenBan" type="button" value="0"  class="btn btn-secondary">BÊN BÁN</button>
                                                    <button id="buttonBenMua" type="button" value="1"  class="btn btn-secondary">BÊN MUA</button>
                                                </div>
                                            </div>
                                            <div class="position-relative row form-group">
                                                <div class="form-label-horizontal col-md-3">
                                                    <label><b>Loại sản phẩm</b></label>
                                                </div>
                                                <div class="col-md-9">
                                                    <select class="form-select" id="type">
                                                        <option selected>Chọn loại sản phẩm muốn đăng</option>
                                                        <option value="tailieu">Tài liệu</option>
                                                        <option value="taikhoan">Tài khoản</option>
                                                        <option value="phanmem">Phần mềm</option>
                                                        <option value="khac">Khác</option>
                                                    </select>
                                                </div>
                                            </div>
                                            <div class="position-relative row form-group">
                                                <div class="form-label-horizontal col-md-3">
                                                    <label><b>Mô tả</b></label>
                                                </div>
                                                <div class="col-md-9">
                                                    <textarea id="description" rows="2"  class="form-control"  ></textarea>
                                                </div>
                                            </div>
                                            <div class="position-relative row form-group">
                                                <div class="form-label-horizontal col-md-3">
                                                    <label><b>Nội dung ẩn (chỉ hiển thị khi khi đã có người mua sản phẩm)</b></label>
                                                </div>
                                                <div class="col-md-9">
                                                    <textarea id="hiddenField" rows="2"  class="form-control"  ></textarea>
                                                </div>
                                            </div>
                                            <div class="position-relative row form-group">
                                                <div class="form-label-horizontal col-md-3">
                                                    <label><b>Phương thức liên hệ</b></label>
                                                </div>
                                                <div class="col-md-9">
                                                    <input id="contact" type="text" class="form-control overflow-auto" placeholder="Số điện thoại/Zalo/Facebook/Telegram/Discord..." value="" >
                                                </div>
                                            </div>
                                            <div class="position-relative row form-group">
                                                <div class="form-label-horizontal col-md-3">
                                                    <label><b>Hiện công khai</b></label>
                                                </div>
                                                <div class="col-md-9">
                                                    <button id="privateButton" type="button" value="1"  class="btn btn-secondary">Chỉ ai có link mới xem được</button>
                                                    <button id="publicButton" type="button" value="0"  class="btn btn-secondary">Công khai</button>
                                                </div>
                                            </div>
                                        </div>
                                        <div class="modal-footer">
                                            <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Hủy</button>
                                            <button type="button" class="btn btn-success" id="addNewProduct" onclick="">Thêm</button>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        <script>

            let isBenBanSelected = false;
            let isPublicSelected = false;
//            console.log('currentPage: ' + currentPage);

            document.addEventListener("DOMContentLoaded", function () {
                let currentPage = document.getElementById('currentPage').innerHTML;
                console.log(currentPage);
                search();
                console.log("loaded data");
            });

            // Lắng nghe sự kiện click trên nút "BÊN BÁN"
            $('#buttonBenBan').click(function () {
                isBenBanSelected = true;
                updateButtonStates();
            });

            // Lắng nghe sự kiện click trên nút "BÊN MUA"
            $('#buttonBenMua').click(function () {
                isBenBanSelected = false;
                updateButtonStates();
            });

            // Hàm cập nhật trạng thái của nút "BÊN BÁN" và "BÊN MUA"
            function updateButtonStates() {
                if (isBenBanSelected) {
                    $('#buttonBenBan').removeClass('btn-secondary').addClass('btn-success');
                    $('#buttonBenMua').removeClass('btn-success').addClass('btn-secondary');
                } else {
                    $('#buttonBenMua').removeClass('btn-secondary').addClass('btn-success');
                    $('#buttonBenBan').removeClass('btn-success').addClass('btn-secondary');
                }
            }

            $('#publicButton').click(function () {
                isPublicSelected = true;
                updateButtonStates1();
            });

            $('#privateButton').click(function () {
                isPublicSelected = false;
                updateButtonStates1();
            });

            function updateButtonStates1() {
                if (isPublicSelected) {
                    $('#publicButton').removeClass('btn-secondary').addClass('btn-success');
                    $('#privateButton').removeClass('btn-success').addClass('btn-secondary');
                } else {
                    $('#privateButton').removeClass('btn-secondary').addClass('btn-success');
                    $('#publicButton').removeClass('btn-success').addClass('btn-secondary');
                }
            }

            $('#addNewProduct').click(function () {
                let name = $('#name').val();
                console.log('Name: ' + name);
                let price = $('#price').val();
                console.log('price: ' + price);
                let benChiuPhi;
                if ($('#buttonBenBan').hasClass('btn-success')) {
                    benChiuPhi = $('#buttonBenBan').val();
                    console.log('benChiuPhi: ' + benChiuPhi);
                } else {
                    if ($('#buttonBenMua').hasClass('btn-success'))
                        benChiuPhi = $('#buttonBenMua').val();
                    console.log('benChiuPhi: ' + benChiuPhi);
                }
                let type = $('#type').val();
                console.log('type: '+type);
                let description = $('#description').val();
                console.log('description: '+description);
                let hiddenField = $('#hiddenField').val();
                console.log('hiddenField: '+hiddenField);
                let contact = $('#contact').val();
                console.log('contact: '+contact);
                let isPublic;
                if ($('#publicButton').hasClass('btn-success')) {
                    isPublic = $('#publicButton').val();
                    console.log('isPublic: '+isPublic);
                } else {
                    if ($('#privateButton').hasClass('btn-success'))
                        isPublic = $('#privateButton').val();
                    console.log('isPublic: '+isPublic);
                }
                $.ajax({
                    type: 'POST',
                    url: 'newproduct', // Thay đổi bằng URL của servlet
                    data: {
                        name: name,
                        price: price,
                        benChiuPhi: benChiuPhi,
                        type: type,
                        description: description,
                        hiddenField: hiddenField,
                        contact: contact,
                        isPublic: isPublic
                    },
                    success: function (response) {
                        // Xử lý kết quả trả về từ servlet
                        console.log("ko co loi");
//                        $('#addProductModal').modal('hide');
                    },
                    error: function (xhr, status, error) {
                        // Xử lý lỗi nếu có
                        console.log(error);
                    }
                });
            });

            function search() {
                let currentPage = document.getElementById('currentPage').innerHTML;
                console.log('currentPage: ' + currentPage);
                $.ajax({
                    url: 'sell',
                    type: 'GET',
                    data: {
                        currentPage: currentPage
                    },
                    success: function (data) {
                        console.log('Khong co loi gi');
                        let tablebody = document.getElementById("tablebody");
                        if (data !== null && data.trim() !== "") {//nếu có dữ liệu phản hồi từ servlet 
                            // Thêm dữ liệu mới vào bảng
                            tablebody.innerHTML = data;
                            document.getElementById("nav-pagination").style.display = 'block';
//                            notifications.innerHTML = "";
                            console.log('respone not null');
                        } else {//hết dữ liệu để hiển thị
//                            notifications.innerHTML = "--- Không còn bản ghi phù hợp ---";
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
        </script> 
    </body>
</html>
