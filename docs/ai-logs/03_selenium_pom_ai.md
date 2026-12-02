# Nhật ký AI: Thiết kế Selenium Page Object Model (POM) & TestNG Framework

## 1. Ngữ cảnh & Mục tiêu

- **Dự án:** SOF309 - Assignment AI Driven Test Automation.
- **Giai đoạn:** Y4 - Phần 1 (Tuần 3: Selenium POM) & Y4 - Phần 2 (Tuần 4: TestNG Framework).
- **Đối tượng kiểm thử:** Giao diện web JSP chạy trên Tomcat local gồm:
  - Trang Đăng nhập (`src/main/webapp/login.jsp` -> `LoginServlet`)
  - Trang Đăng ký (`src/main/webapp/register.jsp` -> `RegisterServlet`)
  - Trang Quản lý sản phẩm CRUD (`src/main/webapp/employee/product.jsp` & `product_form.jsp` -> `EmployeeSanphamServlet`)
- **Mục tiêu:**
  - Tách biệt hoàn toàn **Locator & Thao tác DOM** (trong `ui/pages/`) khỏi **Kịch bản & Assertion** (trong `ui/tests/`).
  - Sử dụng `WebDriverWait` (`ExpectedConditions`) để chờ phần tử hiển thị/click được, tránh lỗi bất đồng bộ.
  - Nâng cấp sang **TestNG** với `groups = "smoke"`, `dependsOnMethods`, `@DataProvider`, `ITestListener` (`ScreenshotListener`) tự chụp ảnh lỗi vào `screenshots/` và file cấu hình `testng.xml`.

## 2. Câu lệnh đã gửi cho AI (Prompt)

### Prompt 1 (Y4 - P1): Đối chiếu JSP thực tế để chuẩn hóa Page Object Classes

> Hãy đọc các file `login.jsp`, `register.jsp`, `employee/product.jsp`, `employee/product_form.jsp` và `EmployeeSanphamServlet.java` trong dự án.
> Sau đó cập nhật/tạo các lớp Page Object trong `src/test/java/com/poly/sof309/ui/pages/` gồm `LoginPage.java`, `RegisterPage.java` và `CrudPage.java` (thay cho `CurdPage.java` sai chính tả).
> Yêu cầu:
> - Sử dụng `By` locator khớp 100% với `name`, `action`, CSS selector trong JSP thật.
> - Dùng `WebDriverWait` cho mọi thao tác nhập liệu, click và lấy thông báo lỗi.
> - Xử lý hộp thoại `confirm(...)` bằng `driver.switchTo().alert().accept()` khi xóa sản phẩm.

### Prompt 2 (Y4 - P2): Nâng cấp sang TestNG Framework, Data-Driven & Screenshot Listener

> Hãy nâng cấp bộ UI Test từ JUnit 5 sang **TestNG** trong `pom.xml` (tạo profile `testng` chạy `testng.xml` để không ảnh hưởng `mvn test` của Y3) và cập nhật các file test:
> - Gắn `groups = "smoke"` cho các test cốt lõi và `dependsOnMethods` cho luồng `CrudTest`.
> - Thêm `@DataProvider` trong `LoginTest` để kiểm thử lặp nhiều bộ tài khoản (admin, employee, tài khoản sai).
> - Tạo `ScreenshotListener` implements `ITestListener` tự động chụp ảnh màn hình lưu vào thư mục `screenshots/` khi có test fail.
> - Tạo file `testng.xml` ở thư mục gốc để cấu hình suite và gắn listener.

## 3. Kết quả do AI sinh ra & Triển khai thực tế

- **Page Objects (`src/test/java/com/poly/sof309/ui/pages/`):**
  - `LoginPage.java`: đóng gói thao tác nhập `username`, `password`, nhấn `button.btn`, lấy lỗi `.error`.
  - `RegisterPage.java`: đóng gói 7 trường đăng ký (`username`, `email`, `fullName`, `sdt`, `address`, `password`, `confirmPassword`) và đọc lỗi inline `div[style*='color:red']`.
  - `CrudPage.java`: đóng gói thao tác mở danh sách, tìm kiếm theo `keyword`, thêm mới (chọn danh mục & khuyến mãi hợp lệ), sửa theo tên sản phẩm, xóa kèm xác nhận `Alert`.
- **Listeners & TestNG Config:**
  - `src/test/java/com/poly/sof309/ui/listeners/ScreenshotListener.java`: implements `ITestListener`, dùng `TakesScreenshot` lưu ảnh PNG vào `screenshots/` khi `onTestFailure`.
  - `testng.xml`: khai báo suite `SOF309 UI Automation Suite`, gắn `ScreenshotListener` và 3 lớp `LoginTest`, `RegisterTest`, `CrudTest`.
  - `pom.xml`: thêm `org.testng:testng` (`7.10.2`) và profile `testng` (`mvn test -Ptestng`).

## 4. Chỉnh sửa & Đánh giá kết quả

- **Chỉnh sửa quan trọng trong quá trình kiểm thử thực tế:**
  - Cập nhật `baseUrl` mặc định trong `BaseUiTest.java` thành `http://localhost:8080/sof309-assignment-1.0-SNAPSHOT` khớp với tên WAR deploy trên Tomcat.
  - Tắt popup *"Change your password"* của Google Password Manager trong `ChromeOptions` (`password_manager_leak_detection = false`, `--disable-features=PasswordLeakDetection`) để không che mất nút thao tác khi chạy Selenium.
  - Tách profile `testng` riêng trong `pom.xml` giúp lệnh `mvn test` (JUnit 5 — 26 tests) vẫn chạy Pass 100% độc lập, còn `mvn test -Ptestng` chạy toàn bộ bộ TestNG UI Automation.
