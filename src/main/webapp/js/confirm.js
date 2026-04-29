    function confirmDelete(maMB) {
        if (confirm("Bạn có chắc chắn muốn xóa mặt bằng với mã số " + maMB + " không?")) {
            window.location.href = "matbang?action=delete&maMB=" + maMB + "&confirm=yes";
        } else {
            window.location.href = "matbang?action=list";
        }
    }