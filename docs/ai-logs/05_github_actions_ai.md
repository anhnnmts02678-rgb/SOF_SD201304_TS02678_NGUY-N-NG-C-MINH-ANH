# Nhật ký AI: Cấu hình CI/CD với GitHub Actions (Y5)

## 1. Ngữ cảnh & Mục tiêu

- **Dự án:** SOF309 - Assignment AI Driven Test Automation.
- **Giai đoạn:** Y5 (Tuần 5) — Tự động hóa kiểm thử trên GitHub Actions.
- **Mục tiêu:**
  - Tự động chạy toàn bộ Unit Test JUnit 5 (`mvn clean test`) mỗi khi `push` hoặc `pull_request` lên nhánh `main`/`master`.
  - Cài đặt trình duyệt Chrome trên runner `ubuntu-latest` và chạy bộ UI TestNG ở chế độ `--headless=new` (`CI=true`).
  - Upload báo cáo kiểm thử (`target/surefire-reports/`) và ảnh chụp lỗi (`screenshots/`) lên tab **Artifacts** của GitHub Actions.

## 2. Câu lệnh đã gửi cho AI (Prompt)

> Hãy cập nhật `.github/workflows/test.yml` để tương thích với `pom.xml` (Java 25, JUnit 5 cho Y3, TestNG profile cho Y4) và đáp ứng yêu cầu Y5:
> - Sử dụng JDK 25 (`temurin`).
> - Cài đặt Chrome bằng `browser-actions/setup-chrome@v1`.
> - Chạy `mvn clean test` cho Unit Test Y3 và `mvn test -Ptestng` với `CI=true` cho Chrome Headless.
> - Upload cả `target/surefire-reports/` và `screenshots/` lên Artifacts (`if: always()`).

## 3. Kết quả triển khai thực tế

- **File cấu hình:** `.github/workflows/test.yml`
  - **JDK:** `java-version: '25'` (khớp `<maven.compiler.release>25</maven.compiler.release>` trong `pom.xml`).
  - **Browser:** `browser-actions/setup-chrome@v1` phục vụ chạy Selenium Headless trên Linux.
  - **Artifacts:** Upload thư mục `target/surefire-reports/` và `screenshots/` với tên `test-reports-and-screenshots`.
