<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ page isELIgnored="false" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Danh sách mặt bằng cho thuê</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-4">
    <h2 class="text-primary">Danh sách mặt bằng - TComplex</h2>

    <!-- Form tìm kiếm -->
    <div class="card mt-3 mb-4">
        <div class="card-header bg-light">Tìm kiếm nâng cao</div>
        <div class="card-body">
            <form action="matbang" method="get" class="row g-3">
                <input type="hidden" name="action" value="search">

                <div class="col-md-3">
                    <label for="loaiMB" class="form-label">Loại mặt bằng</label>
                    <select class="form-select" id="loaiMB" name="loaiMB">
                        <option value="">Tất cả</option>
                        <option value="Văn phòng chia sẻ">Văn phòng chia sẻ</option>
                        <option value="Văn phòng trọn gói">Văn phòng trọn gói</option>
                    </select>
                </div>

                <div class="col-md-3">
                    <label for="giaTu" class="form-label">Giá từ (VNĐ)</label>
                    <input type="number" class="form-control" id="giaTu" name="giaTu" step="100000" min="0">
                </div>
                <div class="col-md-3">
                    <label for="giaDen" class="form-label">Giá đến (VNĐ)</label>
                    <input type="number" class="form-control" id="giaDen" name="giaDen" step="100000" min="0">
                </div>
                <div class="col-md-2">
                    <label for="tang" class="form-label">Tầng</label>
                    <input type="number" class="form-control" id="tang" name="tang" min="1" max="15">
                </div>
                <div class="col-md-1 d-flex align-items-end">
                    <button type="submit" class="btn btn-primary w-100">Tìm</button>
                </div>
            </form>
            <div class="mt-2">
                <a href="matbang?action=list" class="btn btn-secondary btn-sm">Xem toàn bộ</a>
            </div>
        </div>
    </div>

    <!-- Thông báo lỗi -->
    <c:if test="${not empty error}">
        <div class="alert alert-danger alert-dismissible fade show" role="alert">
            ${error}
            <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
        </div>
    </c:if>

    <!-- Bảng danh sách -->
    <div class="table-responsive">
        <table class="table table-bordered table-striped table-hover">
            <thead class="table-dark">
                <tr>
                    <th>Mã MB</th><th>Trạng thái</th><th>Diện tích (m²)</th><th>Tầng</th>
                    <th>Loại MB</th><th>Giá (VNĐ)</th><th>Ngày bắt đầu</th><th>Ngày kết thúc</th><th>Xóa</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="mb" items="${matBangList}">
                    <tr>
                        <td>${mb.maMB}</td>
                        <td>${mb.trangThai}</td>
                        <td>${mb.dienTich}</td>
                        <td>${mb.tang}</td>
                        <td>${mb.loaiMB}</td>
                        <td class="text-end">${String.format("%,.0f", mb.giaTien)}</td>
                        <td>${mb.ngayBatDau}</td>
                        <td>${mb.ngayKetThuc}</td>
                        <td class="text-center">
                            <a href="#" class="btn btn-danger btn-sm" onclick="confirmDelete('${mb.maMB}')">Xóa</a>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty matBangList}">
                    <tr><td colspan="9" class="text-center">Không có dữ liệu mặt bằng nào.</td></tr>
                </c:if>
            </tbody>
        </table>
    </div>

    <div class="mt-3">
        <a href="matbang?action=add" class="btn btn-success">+ Thêm mới mặt bằng</a>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
<script src="js/confirm.js"></script>
</body>
</html>