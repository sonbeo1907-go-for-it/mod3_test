# TComplex Rental Management – Hệ thống quản lý mặt bằng cho thuê

**Mô tả ngắn:**  
Hệ thống web quản lý mặt bằng cho thuê tại tòa nhà phức hợp TComplex (Đà Nẵng) sử dụng Java Servlet & JSP thuần, với cơ sở dữ liệu MySQL chạy trên Docker.

## Công nghệ sử dụng
- **Backend:** Java 17, Jakarta Servlet 6.0, JSP, JSTL, JDBC
- **Database:** MySQL 8.0 (chạy trong Docker container)
- **Frontend:** Bootstrap 5, HTML5, CSS, JavaScript (validation)
- **Build tool:** Maven
- **Server:** Apache Tomcat 10.1.x

## Chức năng chính (đáp ứng 100% yêu cầu đề bài)
1. **Thêm mới mặt bằng**  
   - Client‑side validation: định dạng mã, diện tích >20m², tầng 1‑15, giá >1.000.000đ, ngày dd/MM/yyyy, loại & trạng thái đúng giá trị.  
   - Server‑side: kiểm tra trùng mã mặt bằng, ngày kết thúc ≥ ngày bắt đầu +6 tháng.  
   - Lưu vào database (xóa mềm, `is_deleted`).

2. **Danh sách mặt bằng**  
   - Hiển thị bảng danh sách, sắp xếp tăng dần theo diện tích.  
   - Tìm kiếm kết hợp 3 tiêu chí: loại mặt bằng, khoảng giá tiền, tầng.

3. **Xóa mặt bằng**  
   - Xác nhận bằng JavaScript (thông báo “Bạn có chắc chắn muốn xóa mặt bằng với mã số XXX?”).  
   - Xóa mềm (update `is_deleted = 1`), danh sách tự động cập nhật.

## Cài đặt và chạy

### Yêu cầu
- JDK 17+
- Maven 3.8+
- Docker + container MySQL đang chạy
- Apache Tomcat 10.1.x (hoặc dùng plugin tomcat7‑maven)

### 1. Clone repository
```bash
git clone https://github.com/your-username/mod3_test.git
cd mod3_test
```

### 2. Tạo database (bên trong MySQL container)
```bash
docker exec -i <mysql_container> mysql -uroot -p < db/script.sql
```
### 3. Cấu hình kết nối DB
Sửa file src/main/java/com/tcomplex/util/DBConnection.java với đúng URL, username, password.

### 4. Build và deploy
```bash
mvn clean package
```
Lúc này một file war sẽ được tạo bên trong file target.
Copy file target/mod3_test.war vào webapps/ của Tomcat, khởi động Tomcat.

### 5. Truy cập
Danh sách mặt bằng:
http://localhost:8080/mod3_test/matbang?action=list

Thêm mặt bằng:
http://localhost:8080/mod3_test/matbang?action=add

## Cấu trúc thư mục chính
```bash
src/main/
├── java/com/tcomplex/
│   ├── model/        # MatBang.java
│   ├── dao/          # MatBangDAO interface & impl
│   ├── service/      # Business logic + validation
│   ├── controller/   # MatBangController (action parameter)
│   └── util/         # DBConnection, DateUtils
├── webapp/
│   ├── add.jsp, list.jsp, error.jsp
│   ├── js/validation.js, confirm.js
│   └── WEB-INF/web.xml (tối giản)
├── resources/
├── pom.xml
└── script.sql
```
