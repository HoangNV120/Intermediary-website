<%-- 
    Document   : PublicMarket.jsp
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
        <link rel="stylesheet" href="Pagination.js/pagination.css">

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
            .position-relative{
                margin-bottom: 20px
            }
        </style>
    </head>
    <body>
        <jsp:include page="header.jsp"></jsp:include>

            <div class="container mt-5">
                <div class="container d-flex justify-content-around justify-content-center mt-4 mb-4">
                    <div class="row" style="gap: 1rem 1rem">
                        <form class="col" onsubmit=" search();  return false">
                            <div class="d-flex justify-content-center align-items-center gap-select-search" style="margin: auto">
                                <input id="nameProduct" class="select-input form-control" name="nameProduct" placeholder="Tên sản phẩm" type="text">
                                <select id="optionProductType" name="optionProductType" class="select-input form-control">
                                    <option value="">-- Loại sản phẩm --</option>
                                    <option value="Tài khoản">Tài khoản</option>
                                    <option value="Tài liệu">Tài liệu</option>
                                    <option value="Phần mềm">Phần mềm</option>
                                    <option value="Khác">Khác</option>
                                </select>
                                <input id="priceProductFrom" class="select-input form-control" style="width: 6.3rem;" placeholder="Giá SP từ" pattern="^[0-9]+(\.[0-9]+)?$" name="priceProductFrom">
                                <input id="priceProductTo" class="select-input form-control" style="width: 6.3rem;" placeholder="Giá SP đến" pattern="^[0-9]+(\.[0-9]+)?$" name="priceProductTo">
                                <button class="btn btn-outline-success">Tìm</button>
                            </div>
                        </form>
                        <!------------------- Tìm kiếm sản phẩm theo tên ----------------------------->
                        <!--                        <form class="col" onsubmit="searchValidation1(); search(); return false">  
                                                    return false: ngăn chặn sự kiện submit mặc định. Chỉ khi "searchValidation1(); search();" thành công
                                                    <div class="d-flex justify-content-center align-items-center gap-select-search" style="margin: auto">
                                                        <input id="nameProduct" class="select-input form-control" name="nameProduct" placeholder="Tên sản phẩm" type="text">
                                                        <button class="btn btn-outline-success">Tìm</button>
                                                    </div>
                                                </form>
                        
                                                ----------------- Tìm kiếm sản phẩm theo thể loại ---------------------------
                                                <form class="col" onsubmit="searchValidation2(); search(); return false">
                                                    return false: ngăn chặn sự kiện submit mặc định. Chỉ khi "searchValidation1(); search();" thành công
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
                                                ----------------- Tìm kiếm sản phẩm theo mức giá ---------------------------
                                                <form class="col" onsubmit="searchValidation3(); search(); return false">
                                                    return false: ngăn chặn sự kiện submit mặc định. Chỉ khi "searchValidation1(); search();" thành công
                                                    <div class="d-flex justify-content-center align-items-center gap-select-search" style="margin: auto">
                                                        <input id="priceProductFrom" class="select-input form-control" style="width: 6.3rem;" placeholder="Giá SP từ" pattern="^[0-9]+(\.[0-9]+)?$" name="priceProductFrom">
                                                        <input id="priceProductTo" class="select-input form-control" style="width: 6.3rem;" placeholder="Giá SP đến" pattern="^[0-9]+(\.[0-9]+)?$" name="priceProductTo">
                                                        <button class="btn btn-outline-success">Tìm</button>
                                                    </div>
                                                </form>-->
                    </div>
                    <div class="row">
                        <div class="col d-flex justify-content-center align-items-center gap-select-search" style="gap: 1rem 1rem">
                            <button style="height: 100%" class="btn btn-outline-success" onclick="clearFilter();">Bỏ lọc</button>
                        </div>

                    </div>
                </div>

                <div class="row" id="data-container"> 
                    <!--hiển thị phần dữ liệu (product) được phản hồi từ servlet sau khi gửi yêu cầu ajax thành công tới servlet từ jsp-->

                </div>
                <h5 id="notification" class="text-center mt-3 mb-3"></h5>
            </div>
            <!--            <nav class="mt-4" id="nav-pagination" style="display: none">
                            mặc định là để display none cho pagination vì lúc này chưa hiển thị bản ghi
                            <ul class="pagination justify-content-center">
                                 Nút "Previous" 
                                <li class="page-item">
                                    <a id="preButton" class="page-link button-fake" onclick="updateDirection('previous')">Previous</a>
                                </li>
                                <li class="page-item"><a id="currentPage" class="page-link button-fake">1</a></li>
                                 Nút "Next" 
                                <li class="page-item">
                                    <a id="nextButton" class="page-link button-fake" onclick="updateDirection('next')">Next</a>
                                </li>
                            </ul>
                        </nav>-->

            <div class="d-flex">
                <div class="mt-3 mx-auto" id="pagination-container"></div>
            </div>
            <div id="openProductDetail" class="modal" tabindex="-1">
                <div class="modal-dialog modal-dialog-scrollable modal-lg">
                    <div class="modal-content">

                        <div class="modal-body" id="productDetail">
                            <!--                        <div class="modal-footer">
                                                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Hủy</button>
                                                        <button type="button" class="btn btn-success" id="">Mua</button>
                                                    </div>-->
                        </div>
                    </div>
                </div>
            </div>
            <script src="Pagination.js/pagination.js"></script>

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
                                function searchValidation() {
                                    let nameProduct = document.getElementById("nameProduct").value;
                                    let optionProductType = document.getElementById("optionProductType").value;
                                    let priceProductFrom = document.getElementById('priceProductFrom').value;
                                    let priceProductTo = document.getElementById('priceProductTo').value;
                                    if (nameProduct === "") {
                                        alert('Vui lòng nhập tên sản phẩm.');
                                        return;
                                    } else if (optionProductType === "") {
                                        alert('Vui lòng chọn loại sản phẩm.');
                                        return;
                                    } else if (priceProductFrom === "" || priceProductTo === "") {
                                        alert('Vui lòng nhập đầy đủ giá sản phẩm.');
                                        return;
                                    }
                                }
//                                function searchValidation1() {
//                                    let nameProduct = document.getElementById("nameProduct").value;
//                                    if (nameProduct === "") {
//                                        alert('Vui lòng nhập tên sản phẩm.');
//                                        return;
//                                    }
//                                }
//
//                                function searchValidation2() {
//                                    let optionProductType = document.getElementById("optionProductType").value;
//                                    if (optionProductType === "") {
//                                        alert('Vui lòng chọn loại sản phẩm.');
//                                        return;
//                                    }
//                                }
//                                function searchValidation3() {
//                                    let priceProductFrom = document.getElementById('priceProductFrom').value;
//                                    let priceProductTo = document.getElementById('priceProductTo').value;
//                                    if (priceProductFrom === "" || priceProductTo === "") {
//                                        alert('Vui lòng nhập đầy đủ giá sản phẩm.');
//                                        return;
//                                    }
//                                }
//                                function searchValidation4() {
//                                    let productOwner = document.getElementById('productOwner').value;
//                                    if (productOwner === "") {
//                                        alert('Vui lòng chọn người sở hữu.');
//                                        return;
//                                    }
//                                }


                                function getImageUrlByType(type) {
                                    switch (type) {
                                        case "Phần mềm":
                                            return  "./logo_icon_blabla/software.jpg";
                                        case "Tài liệu":
                                            return "./logo_icon_blabla/document.jpg";
                                        case "Tài khoản":
                                            return "./logo_icon_blabla/account.jpg";
                                        case "Khác":
                                            return "./logo_icon_blabla/other.jpg";
                                        default:
                                            return "";
                                    }
                                }

                                function search() {
                                    let nameProduct = document.getElementById("nameProduct").value;
                                    let optionProductType = document.getElementById("optionProductType").value;
                                    let priceProductFrom = document.getElementById('priceProductFrom').value;
                                    let priceProductTo = document.getElementById('priceProductTo').value;
                                    $.ajax({
                                        url: 'publicmarket',
                                        type: 'POST',
                                        data: {
                                            nameProduct: nameProduct,
                                            optionProductType: optionProductType,
                                            priceProductFrom: priceProductFrom,
                                            priceProductTo: priceProductTo,
                                        },
                                        success: function (listProduct) {
                                            console.log('Khong co loi gi');
                                            // Xóa nội dung cũ trong bảng trước khi hiển thị dữ liệu mới
                                            initializePagination(listProduct);
                                        },
                                        error: function () {
                                            console.log("Error in Ajax request");
                                        }
                                    });
                                }

                                function initializePagination(data) {
                                    $('#pagination-container').pagination({
                                        dataSource: data,
                                        pageSize: 8,
                                        callback: function (data, pagination) {
                                            $('#data-container').empty();
                                            if (data.length === 0) {
                                                $('#data-container').html('<div class="text-center" role="alert">--- Không còn bản ghi phù hợp ---</div>');
                                                return;
                                            }
                                            $.each(data, function (index, product) {
                                                let user = product.user;
                                                let imageUrl = getImageUrlByType(product.type);
                                                let tableHtml = '';
                                                tableHtml += '<div class="col-md-3 mb-4">';
                                                tableHtml += '<div class="card" style="height: 100%">';
                                                tableHtml += '<img style="height: 65%" src="' + imageUrl + '" class="card-img-left img-fluid" alt="...">';
                                                tableHtml += '<div class="card-body">';
                                                tableHtml += '<h5 class="card-title">Tên sản phẩm:' + product.name + ' </h5>';
                                                tableHtml += '<p class="card-text">Người bán: ' + user.fullName + '</p>';
                                                tableHtml += '<p class="card-text product-description" id="productDescription_' + product.id + '"> Mô tả:' + product.description + '</p>';
                                                tableHtml += '<p class="card-text">Giá:' + product.price + ' </p>';
                                                tableHtml += '<button type="button" value="' + product.id + '" class=\"btn btn-outline-success d-block text-center product-detail\" data-bs-toggle=\"modal\" data-bs-target=\"#openProductDetail\">Chi tiết</button>';
                                                tableHtml += '</div>';
                                                tableHtml += '</div>';
                                                tableHtml += '</div>';
                                                $('#data-container').append(tableHtml);
                                            });
                                        }
                                    });
                                }

                                function searchAgain() {
                                    let nameProduct = document.getElementById("nameProduct").value;
                                    let optionProductType = document.getElementById("optionProductType").value;
                                    let priceProductFrom = document.getElementById('priceProductFrom').value;
                                    let priceProductTo = document.getElementById('priceProductTo').value;
                                    $.ajax({
                                        url: 'publicmarket',
                                        type: 'POST',
                                        data: {
                                            nameProduct: nameProduct,
                                            optionProductType: optionProductType,
                                            priceProductFrom: priceProductFrom,
                                            priceProductTo: priceProductTo
                                        },
                                        success: function (product) {
                                            initializePagination(product);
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
                                    searchAgain();

                                }

                                // lấy id của sản phẩm và show ra thông tin của sản phẩm đó
                                $(document).on('click', '.product-detail', function () {
                                    let pid = $(this).val();
                                    $.ajax({
                                        url: 'productdetail',
                                        type: 'GET',
                                        data: {
                                            pid: pid
                                        },
                                        success: function (product) {
                                            let user = product.user;
                                            let detail = document.getElementById('productDetail');
                                            let detailHtml = '';
                                            if (product !== null) {

                                                detailHtml += '<div class="row">';
                                                detailHtml += '<div class="col-md-12">';
                                                detailHtml += '<div class="card-group">';
                                                detailHtml += '<div class="card">';
                                                detailHtml += '<div class="card-header">';
                                                detailHtml += '<h3 class="mb-0">Thông tin mặt hàng trung gian</h3>';
                                                detailHtml += '</div>';
                                                detailHtml += '<div class="card-body">';
                                                // Thêm các thông tin chi tiết của sản phẩm
                                                detailHtml += '<div class="position-relative row form-group">';
                                                detailHtml += '<div class="form-label-horizontal col-md-3">';
                                                detailHtml += '<label><b>Mã sản phẩm</b></label>';
                                                detailHtml += '</div>';
                                                detailHtml += '<div class="col-md-9">';
                                                detailHtml += '<input type="text" class="form-control" disabled value="' + product.id + '">';
                                                detailHtml += '</div>';
                                                detailHtml += '</div>';
                                                //
                                                detailHtml += '<div class="position-relative row form-group">';
                                                detailHtml += '<div class="form-label-horizontal col-md-3">';
                                                detailHtml += '<label><b>Người bán</b></label>';
                                                detailHtml += '</div>';
                                                detailHtml += '<div class="col-md-9">';
                                                detailHtml += '<input type="text" class="form-control" disabled value="' + user.fullName + '">';
                                                detailHtml += '</div>';
                                                detailHtml += '</div>';
                                                //
                                                detailHtml += '<div class="position-relative row form-group">';
                                                detailHtml += '<div class="form-label-horizontal col-md-3">';
                                                detailHtml += '<label><b>Chủ đề trung gian</b></label>';
                                                detailHtml += '</div>';
                                                detailHtml += '<div class="col-md-9">';
                                                detailHtml += '<textarea rows="2" class="form-control" disabled >' + product.name + '</textarea>';
                                                detailHtml += '</div>';
                                                detailHtml += '</div>';
                                                //
                                                detailHtml += '<div class="position-relative row form-group">';
                                                detailHtml += '<div class="form-label-horizontal col-md-3">';
                                                detailHtml += '<label><b>Giá tiền</b></label>';
                                                detailHtml += '</div>';
                                                detailHtml += '<div class="col-md-9">';
                                                detailHtml += '<input id="productPrice" type="text" class="form-control" disabled value="' + product.price + '">';
                                                detailHtml += '</div>';
                                                detailHtml += '</div>';
                                                //
                                                detailHtml += '<div class="position-relative row form-group">';
                                                detailHtml += '<div class="form-label-horizontal col-md-3">';
                                                detailHtml += '<label><b>Bên chịu phí trung gian</b></label>';
                                                detailHtml += '</div>';
                                                detailHtml += '<div class="col-md-9">';
                                                detailHtml += '<button type="button" disabled id="buttonBenBanNo' + product.id + '"  class="' + (product.feePayer === false ? 'btn btn-success' : 'btn btn-secondary') + '">BÊN BÁN</button>';
                                                detailHtml += '<button type="button" disabled id="buttonBenMuaNo' + product.id + '"  class="' + (product.feePayer !== false ? 'btn btn-success' : 'btn btn-secondary') + '">BÊN MUA</button>';
                                                detailHtml += '</div>';
                                                detailHtml += '</div>';
                                                //
                                                detailHtml += '<div class="position-relative row form-group">';
                                                detailHtml += '<div class="form-label-horizontal col-md-3">';
                                                detailHtml += '<label><b>Phí trung gian</b></label>';
                                                detailHtml += '</div>';
                                                detailHtml += '<div class="col-md-9">';
                                                detailHtml += '<input type="text" class="form-control" disabled value="' + (product.price * 5 / 100) + '">';
                                                detailHtml += '</div>';
                                                detailHtml += '</div>';
                                                // 
                                                detailHtml += '<div class="position-relative row form-group">';
                                                detailHtml += '<div class="form-label-horizontal col-md-3">';
                                                detailHtml += '<label><b>Tổng tiền cần thanh toán</b></label>';
                                                detailHtml += '</div>';
                                                detailHtml += '<div class="col-md-9">';

                                                detailHtml += '<input id="totalNeededAmount" type="text" class="form-control totalNeededAmount" disabled>';
                                                detailHtml += '</div>';
                                                detailHtml += '</div>';
                                                // 
                                                detailHtml += '<div class="position-relative row form-group">';
                                                detailHtml += '<div class="form-label-horizontal col-md-3">';
                                                detailHtml += '<label><b>Mô tả</b></label>';
                                                detailHtml += '</div>';
                                                detailHtml += '<div class="col-md-9">';
                                                detailHtml += '<input type="text" class="form-control overflow-auto" value="' + product.description + '" disabled>';
                                                detailHtml += '</div>';
                                                detailHtml += '</div>';
                                                //
                                                detailHtml += '<div class="position-relative row form-group">';
                                                detailHtml += '<div class="form-label-horizontal col-md-3">';
                                                detailHtml += '<label><b>Phương thức liên hệ</b></label>';
                                                detailHtml += '</div>';
                                                detailHtml += '<div class="col-md-9">';
                                                detailHtml += '<textarea rows="2" placeholder="Số điện thoại/Zalo/Facebook/Telegram/Discord..." class="form-control" disabled >' + product.contact + '</textarea>';
                                                detailHtml += '</div>';
                                                detailHtml += '</div>';
                                                //
                                                detailHtml += '<div class="position-relative row form-group">';
                                                detailHtml += '<div class="form-label-horizontal col-md-3">';
                                                detailHtml += '<label><b>Thời gian tạo</b></label>';
                                                detailHtml += '</div>';
                                                detailHtml += '<div class="col-md-9">';
                                                detailHtml += '<input type="text" class="form-control" value="' + product.createdAt + '" disabled>';
                                                detailHtml += '</div>';
                                                detailHtml += '</div>';
                                                //
                                                detailHtml += '<div class="position-relative row form-group">';
                                                detailHtml += '<div class="form-label-horizontal col-md-3">';
                                                detailHtml += '<label><b>Cập nhật lần cuối</b></label>';
                                                detailHtml += '</div>';
                                                detailHtml += '<div class="col-md-9">';
                                                detailHtml += '<input type="text" class="form-control" value="' + product.updatedAt + '" disabled>';
                                                detailHtml += '</div>';
                                                detailHtml += '</div>';
                                                //
                                                detailHtml += '<div class="position-relative row form-group">';
                                                detailHtml += '<div class="form-label-horizontal col-md-3">';
                                                detailHtml += '<label><b>Link của đơn trung gian (dùng khi ở đơn ở trạng thái riêng tư)</b></label>';
                                                detailHtml += '</div>';
                                                detailHtml += '<div class="col-md-9">';
                                                detailHtml += '<input type="text" class="form-control" value=>';
                                                detailHtml += '</div>';
                                                detailHtml += '</div>';
                                                detailHtml += '</div>'; // Kết thúc card-body

                                                detailHtml += '<div class="modal-footer">';
                                                detailHtml += '<button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Hủy</button>';
                                                detailHtml += '<button type="button" class="btn btn-success" id="productNo' + product.id + '" onclick="buyProduct(' + product.id + ')">Mua</button>';
                                                detailHtml += '</div>';

                                                detailHtml += '</div>'; // Kết thúc card
                                                detailHtml += '</div>'; // Kết thúc card-group
                                                detailHtml += '</div>'; // Kết thúc col-md-12
                                                detailHtml += '</div>'; // Kết thúc row

                                            }
                                            console.log(product.name);
                                            // Đặt nội dung HTML vào phần tử detail
                                            $('#productDetail').html(detailHtml);

                                            // Delay the processing to allow the modal to render
//                            setTimeout(async function () {
                                            // Your asynchronous logic for "Tổng tiền cần thanh toán" here
//                                await 
                                            processTotalAmount(product);
//                            }, 500); // Adjust the delay time as needed
                                        },
                                        error: function () {
                                            console.log("Error in Ajax");
                                        }
                                    });
                                }
                                );

                                function processTotalAmount(product) {
                                    // Your logic to calculate and update "Tổng tiền cần thanh toán"
                                    let totalNeededPrice = product.price;
                                    let buttonClassBenBan = $('#buttonBenBanNo' + product.id).attr('class');
                                    let buttonClassBenMua = $('#buttonBenMuaNo' + product.id).attr('class');

                                    console.log(buttonClassBenBan);
                                    console.log(buttonClassBenMua);

                                    if (buttonClassBenBan && buttonClassBenBan.includes('btn-success')) {
                                        $('#productDetail #totalNeededAmount').val(totalNeededPrice);
                                    }

                                    if (buttonClassBenMua && buttonClassBenMua.includes('btn-success')) {
                                        totalNeededPrice = product.price + (product.price * 5 / 100);
                                        $('#productDetail #totalNeededAmount').val(totalNeededPrice);
                                    }
                                }

                                function buyProduct(productId) {
                                    let benChiuPhi;

                                    let totalNeededPrice = $('#productDetail #totalNeededAmount').val(); //xác định rõ số tiền cần thanh toán

                                    let buttonClassBenBan = document.getElementById('buttonBenBanNo' + productId).className;
                                    if (buttonClassBenBan.includes('btn-success')) {
                                        benChiuPhi = "benban" + productId;
                                        console.log(benChiuPhi);
                                        console.log(totalNeededPrice);
                                    }

                                    let buttonClassBenMua = document.getElementById('buttonBenMuaNo' + productId).className;
                                    if (buttonClassBenMua.includes('btn-success')) {
                                        benChiuPhi = "benmua" + productId;
                                        console.log(benChiuPhi);
                                        console.log(totalNeededPrice);
                                    }

                                    let confirmed = confirm('Xác nhận mua sản phẩm?');
                                    if (confirmed) {
                                        window.location.href = "IntermediateOrderInformation.jsp?productId=" + productId + "&benChiuPhi=" + benChiuPhi + "&totalPrice=" + totalNeededPrice;
                                    }
                                }
        </script>
    </body>
</html>