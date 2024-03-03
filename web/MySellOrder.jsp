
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
                selector: 'textarea'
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
                    <button type="button" class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#addProductModal" >Thêm mới</button>
                </div>
            </div>
            <div class="container-fluid" >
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
                            <th scope="col">Phí giao dịch</th>
                            <th scope="col" >Tổng phí thu người mua</th>
                            <th scope="col" >Tiền thực nhận</th>
                            <th scope="col" >Loại sản phẩm</th>                 
                            <th scope="col" >Thời gian tạo</th>
                            <th scope="col" >Cập nhật cuối</th>
                            <th scope="col" >Hành động</th>          
                        </tr>
                    </thead>
                    <tbody id="tablebody">
                        <tr>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td></td>
                            <td></td>                
                        </tr>                    
                    <c:forEach items="${order}" var="o">
                        <tr>
                            <td>${o.transactionNo}</td>
                            <td>${o.productname}</td>
                            <c:if test="${o.status == 1}">
                                <td>Trạng thái 1</td>
                            </c:if>
                            <c:if test="${o.status == 2}">
                                <td>Trạng thái 2</td>
                            </c:if>
                            <c:if test="${o.status == 3}">
                                <td>Trạng thái 3</td>
                            </c:if>
                            <c:if test="${o.status == 4}">
                                <td>Trạng thái 4</td>
                            </c:if>
                            <td>${o.sellername}</td>
                            <td>${o.productcontact}</td>
                            <c:if test="${o.isPrivate == 0}">
                                <td>Công khai</td>
                            </c:if>
                            <c:if test="${o.isPrivate == 1}">
                                <td>Riêng tư</td>
                            </c:if>
                            <td>${o.productprice}</td>
                            <c:if test="${o.feePayer}">
                                <td>Bên bán</td>
                            </c:if>
                            <c:if test="${!o.feePayer}">
                                <td>Bên mua</td>
                            </c:if>
                            <td>${o.transactionfee}</td>
                            <td>${o.totalPrice}</td>
                            <td>${o.truemoney}</td>
                            <td>${o.type}</td>
                            <td>${o.createdAt}</td>   
                            <td>${o.updatedAt}</td> 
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
                        </tr>                       
                    </c:forEach>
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
                                                        <textarea  id="name" rows="2" class="form-control"></textarea>
                                                    </div>
                                                </div>
                                                <div class="position-relative row form-group">
                                                    <div class="form-label-horizontal col-md-3">
                                                        <label><b>Giá tiền</b></label>
                                                    </div>
                                                    <div class="col-md-9">
                                                        <input id="price" type="text" class="form-control"  value="">
                                                    </div>
                                                </div>
                                                <div class="position-relative row form-group">
                                                    <div class="form-label-horizontal col-md-3">
                                                        <label><b>Bên chịu phí trung gian</b></label>
                                                    </div>
                                                    <div class="col-md-9">
                                                        <button id="buttonBenBan" type="button" value="benban"  class="btn btn-secondary">BÊN BÁN</button>
                                                        <button id="buttonBenMua" type="button" value="benmua"  class="btn btn-secondary">BÊN MUA</button>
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
                                                        <button id="privateButton" type="button" value="private"  class="btn btn-secondary">Chỉ ai có link mới xem được</button>
                                                        <button id="publicButton" type="button" value="public"  class="btn btn-secondary">Công khai</button>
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
            let totalPage = <%= session.getAttribute("totalPage") %>;
            let currentPage = document.getElementById('currentPage').innerHTML;
            
             var isBenBanSelected = false;
            var isPublicSelected = false;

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
                var productName = tinymce.get('name').getContent({format: 'text'});
                var productPrice = $('#price').val();
                var productDescription = tinymce.get('description').getContent({format: 'text'});
                var productHiddenField = tinymce.get('hiddenField').getContent({format: 'text'});
                var contact = $('#contact').val();
                var productType = $('#type').val();
                $.ajax({
                    url: 'newproduct',
                    type: 'POST',
                    data: {
                        productName: productName,
                        productPrice: productPrice,
                        productDescription: productDescription,
                        isBenBanSelected: isBenBanSelected,
                        productHiddenField: productHiddenField,
                        productContact: contact,
                        isPublicSelected: isPublicSelected,
                        productType: productType
                    },
                    success: function () {
                        console.log('Gui data ve thanh cong');
                        alert("Thêm đơn thành công");
                        $('#addProductModal').modal('hide');
                    },
                    error: function (xhr) {
                        console.log(xhr);
                    }
                });
            });

            
            
            function Load() {
                let currentPage = document.getElementById('currentPage').innerHTML;
                $.ajax({
                    url: 'sell',
                    type: 'POST',
                    data: {
                        currentPage: currentPage
                    },
                    success: function (data) {
                        console.log('Khong co loi gi');
                        let tablebody = document.getElementById("tablebody");
                        tablebody.innerHTML = data;
                        if (currentPage.toString() === "1") {
                            preButton.style.display = 'none';
                        } else {
                            preButton.style.display = 'block';
                        }
                        if (currentPage === totalPage.toString().trim()) {
                            nextButton.style.display = 'none';
                        } else {
                            nextButton.style.display = 'block';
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
                Load();
            }
        </script> 
    </body>
</html>
