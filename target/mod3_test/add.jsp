<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ page isELIgnored="false" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Thêm mặt bằng cho thuê</title>
    <!-- Bootstrap 5 CDN -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .error { color: red; font-weight: bold; }
        .container { max-width: 600px; margin-top: 30px; }
    </style>
</head>
<body>
<div class="container">
    <h2 class="text-primary">Thêm mới mặt bằng</h2>

    <c:if test="${not empty error}">
        <div class="alert alert-danger error" role="alert">${error}</div>
    </c:if>

    <form action="matbang" method="post" class="mt-3">
        <input type="hidden" name="action" value="add">

        <div class="mb-3">
            <label for="maMB" class="form-label">Mã mặt bằng <span class="text-danger">*</span></label>
            <input type="text" class="form-control" id="maMB" name="maMB" required
                   pattern="[A-Z0-9]{3}-[A-Z0-9]{2}-[A-Z0-9]{2}"
                   title="Định dạng XXX-XX-XX, X là chữ hoa hoặc số" placeholder="VD: A12-34-56">
            <small class="form-text text-muted">Định dạng: XXX-XX-XX (X là chữ hoa hoặc số)</small>
        </div>

        <div class="mb-3">
            <label for="trangThai" class="form-label">Trạng thái</label>
            <select class="form-select" id="trangThai" name="trangThai" required>
                <option value="Trống">Trống</option>
                <option value="Hạ tầng">Hạ tầng</option>
                <option value="Đầy đủ">Đầy đủ</option>
            </select>
        </div>

        <div class="mb-3">
            <label for="dienTich" class="form-label">Diện tích (m²) <span class="text-danger">*</span></label>
            <input type="number" class="form-control" id="dienTich" name="dienTich" step="0.1" min="20" required>
            <small class="form-text text-muted">Lớn hơn 20 m²</small>
        </div>

        <div class="mb-3">
            <label for="tang" class="form-label">Tầng <span class="text-danger">*</span></label>
            <input type="number" class="form-control" id="tang" name="tang" min="1" max="15" required>
            <small class="form-text text-muted">Từ tầng 1 đến 15</small>
        </div>

        <div class="mb-3">
            <label for="loaiMB" class="form-label">Loại mặt bằng</label>
            <select class="form-select" id="loaiMB" name="loaiMB" required>
                <option value="Văn phòng chia sẻ">Văn phòng chia sẻ</option>
                <option value="Văn phòng trọn gói">Văn phòng trọn gói</option>
            </select>
        </div>

        <div class="mb-3">
            <label for="giaTien" class="form-label">Giá tiền (VNĐ) <span class="text-danger">*</span></label>
            <input type="number" class="form-control" id="giaTien" name="giaTien" min="1000000" step="100000" required>
            <small class="form-text text-muted">Lớn hơn 1.000.000 VNĐ</small>
        </div>

        <div class="mb-3">
            <label for="ngayBatDau" class="form-label">Ngày bắt đầu (dd/MM/yyyy) <span class="text-danger">*</span></label>
            <input type="text" class="form-control" id="ngayBatDau" name="ngayBatDau" placeholder="dd/MM/yyyy" required>
        </div>

        <div class="mb-3">
            <label for="ngayKetThuc" class="form-label">Ngày kết thúc (dd/MM/yyyy) <span class="text-danger">*</span></label>
            <input type="text" class="form-control" id="ngayKetThuc" name="ngayKetThuc" placeholder="dd/MM/yyyy" required>
        </div>

        <div class="d-flex gap-2">
            <button type="submit" class="btn btn-primary">Thêm mới</button>
            <a href="matbang?action=list" class="btn btn-secondary">Hủy bỏ</a>
        </div>
    </form>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
<script src="js/validation.js"></script>
</body>
</html>