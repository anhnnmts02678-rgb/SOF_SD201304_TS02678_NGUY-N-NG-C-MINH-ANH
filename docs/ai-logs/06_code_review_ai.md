# Nhật ký AI: Code Review & Tối ưu Mã nguồn Kiểm thử (Tuần 6 - Y6)

## 1. Ngữ cảnh & Mục tiêu

- **Dự án:** SOF309 - Assignment AI Driven Test Automation.
- **Giai đoạn:** Tuần 6 (Tổng kết) — Rà soát chất lượng mã nguồn test, tối ưu cấu trúc và hoàn thiện hồ sơ nghiệm thu.
- **Mục tiêu:**
  - Nhờ AI review toàn bộ mã nguồn kiểm thử (JUnit 5, Selenium POM, TestNG, Maven `pom.xml`, GitHub Actions) để loại bỏ code trùng lặp, tăng độ ổn định và tách bạch trách nhiệm.
  - Xác nhận đủ 6 file nhật ký trong `docs/ai-logs/` và chạy pass toàn bộ bộ test.

## 2. Câu lệnh đã gửi cho AI (Prompt)

> Hãy review toàn bộ mã nguồn kiểm thử trong `src/test/java/` (JUnit 5 và Selenium/TestNG), `pom.xml` và `.github/workflows/test.yml`.
> Đề xuất và thực hiện các tối ưu để:
> - Tránh lặp lại code khởi tạo `WebDriver` giữa các lớp UI Test.
> - Đảm bảo các thao tác chờ DOM (`WebDriverWait`) không bị flaky khi trang tải lại hoặc chuyển hướng.
> - Tách biệt luồng chạy JUnit 5 (Y3) và TestNG (Y4) trong Maven mà không xung đột trên local và CI.
> - Đảm bảo Unit Test chạy độc lập hoàn toàn với SQL Server khi chạy trên GitHub Actions.

## 3. Các điểm đã Review & Tối ưu thực tế

1. **Áp dụng kế thừa với `BaseUiTest.java` (loại bỏ trùng lặp):**
   - Gom toàn bộ cấu hình `ChromeDriver`, `ChromeOptions` (tắt popup Password Leak Detection, bật `--headless=new` khi `CI=true`), biến `baseUrl`, `@BeforeMethod`, `@AfterMethod` và `@Listeners(ScreenshotListener.class)` vào `BaseUiTest.java`.
   - `LoginTest`, `RegisterTest`, `CrudTest` chỉ cần `extends BaseUiTest` và tập trung vào kịch bản kiểm thử.

2. **Chuẩn hóa Page Object & đồng bộ hóa `WebDriverWait`:**
   - Xóa file mẫu `CurdPage.java` sai chính tả và chuẩn hóa thành `CrudPage.java`.
   - Bổ sung chờ URL chuyển sang `action=edit` (hoặc bắt lỗi `.alert.alert-error`) sau khi `submitForm()`, chờ `urlContains("keyword=")` khi tìm kiếm, và xử lý hộp thoại `Alert` khi xóa sản phẩm.

3. **Tách profile Maven cho JUnit 5 và TestNG (`pom.xml`):**
   - Cấu hình `maven-surefire-plugin` mặc định chỉ chạy Unit Test JUnit 5 (`mvn test` → **26/26 Pass**).
   - Tạo `<profile><id>testng</id>` gắn `surefire-testng` trỏ tới `testng.xml` (`mvn test -Ptestng` → **10/10 Pass**).

4. **Tách biệt Unit Test khỏi Database thật (`HibernateUtils.java`):**
   - Chuyển khởi tạo `SessionFactory` sang dạng **Lazy Initialization** (chỉ tạo khi thực sự gọi `getSessionFactory()`), giúp `LoginServletTest` khi dùng `Mockito.mockStatic(HibernateUtils.class)` không bị kết nối SQL Server `localhost:1433` trên GitHub Actions.

5. **Sửa xử lý transaction khi rollback (`SanphamDao.java`):**
   - Đưa khối `try/catch` vào bên trong `try (Session session = ...)` trong `insert()` để `tx.rollback()` thực thi trước khi đóng connection, tránh lỗi `IllegalStateException: LogicalConnectionManagedImpl is closed`.

## 4. Kết quả tổng kết sau Review

- **Đầy đủ 6/6 file trong `docs/ai-logs/`:** `01_test_design_ai.md` → `06_code_review_ai.md`.
- **Unit Test (JUnit 5 + Mockito):** `mvn test` — **26/26 Pass**.
- **UI Automation (Selenium POM + TestNG):** `mvn test -Ptestng` — **10/10 Pass**.
- **CI/CD GitHub Actions:** `.github/workflows/test.yml` sẵn sàng chạy JDK 25, Chrome Headless và upload Artifacts.
