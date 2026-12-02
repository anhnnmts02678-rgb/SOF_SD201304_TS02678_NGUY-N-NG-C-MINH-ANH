# Nhật ký AI: Phân tích Stack Trace & Debug Lỗi Hệ Thống (Y5 - Y6)

## 1. Ngữ cảnh & Mục tiêu

- **Dự án:** SOF309 - Assignment AI Driven Test Automation.
- **Giai đoạn:** Tuần 5 (Cấu hình CI/CD GitHub Actions `.github/workflows/test.yml` & Debug lỗi thực tế bằng AI).
- **Mục tiêu:**
  - Đưa các stack trace lỗi thực tế phát sinh khi chạy Selenium, Tomcat và CI/CD cho AI phân tích nguyên nhân gốc.
  - Khắc phục triệt để các lỗi cấu hình, database constraint và môi trường chạy Headless trên GitHub Actions.

## 2. Các lỗi thực tế đã đưa AI phân tích & Cách khắc phục

### Lỗi 1: `TimeoutException` khi mở trang đăng nhập (`By.name: username`)
- **Triệu chứng:** `Expected condition failed: waiting for visibility of element located by By.name: username (tried for 10 second(s))` trong `LoginPage.open()`.
- **Phân tích của AI:** Tomcat đang chạy ở cổng `8080`, nhưng WAR được deploy tại context path `/sof309-assignment-1.0-SNAPSHOT` thay vì `/sof309-assignment`, dẫn tới trình duyệt mở trang 404 Not Found.
- **Khắc phục:** Cập nhật `baseUrl` mặc định trong `BaseUiTest.java` thành `http://localhost:8080/sof309-assignment-1.0-SNAPSHOT`.

### Lỗi 2: `HTTP Status 500 - LogicalConnectionManagedImpl is closed` khi thêm sản phẩm
- **Stack trace:**
  ```text
  java.lang.IllegalStateException: org.hibernate.resource.jdbc.internal.LogicalConnectionManagedImpl is closed
      at org.hibernate.engine.transaction.internal.TransactionImpl.rollback(TransactionImpl.java:124)
      at nhom3.Dao.SanphamDao.insert(SanphamDao.java:181)
      at nhom3.Servlet.EmployeeSanphamServlet.handleSave(EmployeeSanphamServlet.java:294)
  ```
- **Phân tích của AI:** `SanphamDao.insert()` dùng `try (Session session = ...)` bọc ngoài khối `catch`, nên khi SQL Server ném exception, Java đóng `session` trước khi vào `catch` gọi `tx.rollback()`, gây lỗi `IllegalStateException` và che mất lỗi SQL gốc.
- **Khắc phục:** Đưa `try/catch` vào bên trong `try (Session session = ...)` trong `SanphamDao.insert()`. Sau khi sửa và xem log `catalina.log`, phát hiện lỗi SQL gốc là `FOREIGN KEY constraint "FK_SP_KM"` (do form mặc định `maKM = 0` không tồn tại trong bảng `KhuyenMai`). Đã bổ sung `selectFirstAvailablePromotionIfPresent()` trong `CrudPage.java` và `CrudTest.java`.

### Lỗi 3: Popup *"Change your password"* của Chrome che màn hình khi `CrudTest` đăng nhập
- **Triệu chứng:** Sau khi đăng nhập tài khoản nhân viên, Chrome bật hộp thoại cảnh báo mật khẩu bị rò rỉ chặn thao tác click trên trang quản lý sản phẩm.
- **Khắc phục:** Thêm cấu hình `prefs` (`credentials_enable_service = false`, `profile.password_manager_enabled = false`, `profile.password_manager_leak_detection = false`) và `--disable-features=PasswordLeakDetection` vào `ChromeOptions` trong `BaseUiTest.java`.

### Lỗi 4: Cấu hình GitHub Actions (`.github/workflows/test.yml`) cho JDK 25 & Chrome Headless
- **Phân tích của AI:** `pom.xml` khai báo `<maven.compiler.release>25</maven.compiler.release>` nhưng `.github/workflows/test.yml` ban đầu dùng `java-version: '17'`, dễ gây lỗi biên dịch trên CI. Ngoài ra cần cài đặt Chrome trên runner Ubuntu và upload cả `target/surefire-reports/` lẫn `screenshots/`.
- **Khắc phục:** Nâng `java-version` lên `'25'`, thêm `browser-actions/setup-chrome@v1`, chạy `mvn clean test` cho Unit Test Y3 và `mvn test -Ptestng` (`CI=true`, `continue-on-error: true`) cho Chrome Headless, đồng thời upload artifacts `test-reports-and-screenshots`.
