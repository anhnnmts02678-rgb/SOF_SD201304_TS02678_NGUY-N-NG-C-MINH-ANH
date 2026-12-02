# Nhật ký AI: Sinh kịch bản Unit Test (JUnit 5 & Mockito)

## 1. Ngữ cảnh & Mục tiêu

- **Dự án:** SOF309 - Assignment AI Driven Test Automation.
- **Giai đoạn:** Y3 (Tuần 2) — Viết Unit Test cho tầng Servlet/Controller.
- **Đối tượng kiểm thử:** Các Servlet trong `src/test/java/nhom3/Servlet/` gồm `LoginServletTest.java`, `RegisterServletTest.java`, `CartServletTest.java`, `RemoveCartServletTest.java` và `UpdateCartServlet.java`.
- **Mục tiêu:**
  - Dùng AI chuyển đổi Test Case từ `TEST_CASES.md` thành mã nguồn Unit Test bằng **JUnit 5** và **Mockito**.
  - Áp dụng `@ParameterizedTest` + `@CsvSource` để kiểm tra nhiều bộ dữ liệu biên/lỗi đầu vào.
  - Giả lập `HttpServletRequest`, `HttpServletResponse`, `HttpSession`, `RequestDispatcher` và các lớp DAO bằng Mockito để test chạy độc lập không cần Tomcat hay SQL Server.
  - Kiểm thử ngoại lệ nghiệp vụ bằng `assertThrows()` và xác minh lệnh `mvn test` đạt 100% Pass.

## 2. Câu lệnh đã gửi cho AI (Prompt)

### Prompt 1: Sinh Unit Test với JUnit 5 & Mockito cho LoginServlet và RegisterServlet

> Dựa trên code `LoginServlet.java` và `RegisterServlet.java`, hãy viết Unit Test bằng JUnit 5 và Mockito.
> Yêu cầu:
> - Giả lập `HttpServletRequest`, `HttpServletResponse`, `HttpSession`, `RequestDispatcher` và `UsersDao`.
> - Sử dụng `@ParameterizedTest` kết hợp `@CsvSource` để test nhiều bộ dữ liệu đăng nhập/đăng ký không hợp lệ.
> - Kiểm tra giá trị lưu trong session (OTP 6 chữ số, thông tin user) và kiểm tra forward/redirect đúng trang.

### Prompt 2: Sinh Unit Test cho Giỏ hàng (`CartServlet`, `UpdateCartServlet`, `RemoveCartServlet`)

> Hãy viết Unit Test cho các Servlet xử lý giỏ hàng (`CartServlet`, `UpdateCartServlet`, `RemoveCartServlet`).
> Yêu cầu:
> - Kiểm tra trường hợp chưa đăng nhập (session null).
> - Kiểm tra tham số đầu vào sai định dạng, số lượng <= 0 hoặc vượt tồn kho bằng `@ParameterizedTest` + `@CsvSource`.
> - Kiểm tra trường hợp DAO ném ngoại lệ nghiệp vụ bằng `assertThrows()`.

## 3. Kết quả do AI sinh ra & Triển khai thực tế

- **Bộ Unit Test đã hoàn thiện trong `src/test/java/nhom3/Servlet/`:**
  - `LoginServletTest.java`: dùng `@ParameterizedTest` kiểm thử các kịch bản đăng nhập.
  - `RegisterServletTest.java`: kiểm thử đăng ký trùng email/SĐT, mật khẩu không khớp, sinh OTP 6 chữ số và lưu session.
  - `CartServletTest.java`: kiểm thử luồng xử lý giỏ hàng.
  - `RemoveCartServletTest.java`: kiểm thử xóa sản phẩm khỏi giỏ hàng theo các nhánh hợp lệ/lỗi.
  - `UpdateCartServlet.java`: kiểm thử cập nhật số lượng sản phẩm với `@ParameterizedTest` và các trường hợp biên/tồn kho.

## 4. Chỉnh sửa & Đánh giá kết quả

- **Vấn đề gặp phải & cách khắc phục:**
  - Một số Servlet khởi tạo DAO trực tiếp hoặc phụ thuộc `ServletContext`/Email util nên cần tách hoặc mock đúng đối tượng phụ thuộc trước khi gọi `doPost`/`doGet`.
  - Bổ sung verify trên `HttpServletResponse.sendRedirect(...)` và `RequestDispatcher.forward(...)` để khẳng định đúng điều hướng.
- **Kết quả kiểm chứng:** Toàn bộ Unit Test tầng Servlet biên dịch và chạy pass độc lập trên Maven Surefire.
