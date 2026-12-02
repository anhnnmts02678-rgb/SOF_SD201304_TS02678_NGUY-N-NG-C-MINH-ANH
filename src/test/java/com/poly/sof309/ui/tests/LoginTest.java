package com.poly.sof309.ui.tests;

import com.poly.sof309.ui.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * [Y4 - P2] Kịch bản TestNG + Selenium POM kiểm thử chức năng Đăng nhập (login.jsp).
 */
public class LoginTest extends BaseUiTest {

    private LoginPage loginPage;

    @BeforeMethod(alwaysRun = true)
    public void initPage() {
        loginPage = new LoginPage(driver);
    }

    @Test(groups = {"smoke"}, description = "Đăng nhập thất bại khi sai tài khoản hoặc mật khẩu")
    public void testLoginInvalidCredentialsUI() {
        loginPage.open(baseUrl + "/login.jsp");
        loginPage.login("khongtontai@example.com", "wrongpass123");

        String error = loginPage.getErrorMessage();
        Assert.assertFalse(error.isBlank(), "Phải hiển thị thông báo lỗi trên trang đăng nhập");
    }

    @Test(groups = {"smoke"}, description = "Đăng nhập thành công với tài khoản hợp lệ")
    public void testLoginSuccessUI() {
        String username = System.getProperty("testUser", "admin@gmail.com");
        String password = System.getProperty("testPass", "123456");

        loginPage.open(baseUrl + "/login.jsp");
        loginPage.login(username, password);

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(
                currentUrl.contains("index.jsp"),
                "Sau khi đăng nhập thành công phải chuyển hướng về trang chủ/quản trị, thực tế: " + currentUrl
        );
    }

    @DataProvider(name = "loginAccounts")
    public Object[][] provideLoginAccounts() {
        return new Object[][]{
                {"admin@gmail.com", "123456", true},
                {"employee1@gmail.com", "123456", true},
                {"sai_tai_khoan@gmail.com", "123456", false},
                {"admin@gmail.com", "sai_mat_khau", false}
        };
    }

    @Test(dataProvider = "loginAccounts", groups = {"regression"},
            description = "Data-Driven: kiểm thử đăng nhập lặp nhiều tài khoản")
    public void testLoginDataDrivenUI(String username, String password, boolean expectedSuccess) {
        loginPage.open(baseUrl + "/login.jsp");
        loginPage.login(username, password);

        if (expectedSuccess) {
            String currentUrl = driver.getCurrentUrl();
            Assert.assertTrue(
                    currentUrl.contains("index.jsp"),
                    "Tài khoản hợp lệ phải chuyển về index.jsp, thực tế: " + currentUrl
            );
        } else {
            String error = loginPage.getErrorMessage();
            Assert.assertFalse(error.isBlank(), "Tài khoản sai phải hiển thị thông báo lỗi");
        }
    }
}
