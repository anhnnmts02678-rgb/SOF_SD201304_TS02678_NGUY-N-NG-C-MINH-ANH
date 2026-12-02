package com.poly.sof309.ui.tests;

import com.poly.sof309.ui.pages.RegisterPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * [Y4 - P2] Kịch bản TestNG + Selenium POM kiểm thử chức năng Đăng ký (register.jsp).
 */
public class RegisterTest extends BaseUiTest {

    private RegisterPage registerPage;

    @BeforeMethod(alwaysRun = true)
    public void initPage() {
        registerPage = new RegisterPage(driver);
    }

    @Test(groups = {"smoke"}, description = "Đăng ký thất bại khi mật khẩu xác nhận không khớp")
    public void testRegisterPasswordMismatchUI() {
        registerPage.open(baseUrl + "/register.jsp");
        String suffix = String.valueOf(System.currentTimeMillis());

        registerPage.register(
                "user_" + suffix,
                "user_" + suffix + "@example.com",
                "Nguyen Van Test",
                "0901234567",
                "123 Le Trong Tan, Tan Phu, TP.HCM",
                "Password123!",
                "PasswordKhac123!"
        );

        String error = registerPage.getErrorMessage();
        Assert.assertFalse(error.isBlank(), "Phải hiển thị thông báo lỗi khi xác nhận mật khẩu không khớp");
    }

    @Test(groups = {"regression"}, description = "Đăng ký hợp lệ chuyển sang trang xác thực OTP")
    public void testRegisterSuccessRedirectToOtpUI() {
        registerPage.open(baseUrl + "/register.jsp");
        String suffix = String.valueOf(System.currentTimeMillis());

        registerPage.register(
                "user_" + suffix,
                "user_" + suffix + "@example.com",
                "Nguyen Van Test",
                "0901234567",
                "123 Le Trong Tan, Tan Phu, TP.HCM",
                "Password123!",
                "Password123!"
        );

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(
                currentUrl.contains("verify-register-otp.jsp"),
                "Đăng ký hợp lệ phải chuyển sang verify-register-otp.jsp, thực tế: " + currentUrl
        );
    }
}
