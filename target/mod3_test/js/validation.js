function validateMatBangForm() {
    var maMB = document.getElementById("maMB").value;
    var dienTich = parseFloat(document.getElementById("dienTich").value);
    var giaTien = parseFloat(document.getElementById("giaTien").value);
    var ngayBatDau = document.getElementById("ngayBatDau").value;
    var ngayKetThuc = document.getElementById("ngayKetThuc").value;

    var maMBRegex = /^[A-Z0-9]{3}-[A-Z0-9]{2}-[A-Z0-9]{2}$/;
    if (!maMBRegex.test(maMB)) {
        alert("Mã mặt bằng phải có định dạng XXX-XX-XX (X là chữ hoa hoặc số)");
        return false;
    }

    if (isNaN(dienTich) || dienTich <= 20) {
        alert("Diện tích phải lớn hơn 20 m²");
        return false;
    }

    if (isNaN(giaTien) || giaTien <= 1000000) {
        alert("Giá tiền phải lớn hơn 1.000.000 VNĐ");
        return false;
    }

    var dateRegex = /^(\d{2})\/(\d{2})\/(\d{4})$/;
    if (!dateRegex.test(ngayBatDau)) {
        alert("Ngày bắt đầu không đúng định dạng dd/MM/yyyy");
        return false;
    }
    if (!dateRegex.test(ngayKetThuc)) {
        alert("Ngày kết thúc không đúng định dạng dd/MM/yyyy");
        return false;
    }

    var parts1 = ngayBatDau.split("/");
    var parts2 = ngayKetThuc.split("/");
    var date1 = new Date(parts1[2], parts1[1]-1, parts1[0]);
    var date2 = new Date(parts2[2], parts2[1]-1, parts2[0]);
    if (isNaN(date1.getTime()) || isNaN(date2.getTime())) {
        alert("Ngày không hợp lệ (ví dụ 31/02/2024)");
        return false;
    }
    if (date1 >= date2) {
        alert("Ngày bắt đầu phải nhỏ hơn ngày kết thúc");
        return false;
    }

    return true;
}