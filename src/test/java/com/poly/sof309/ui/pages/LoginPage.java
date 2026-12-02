
package com.poly.sof309.ui.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locator của các phần tử trên trang đăng nhập
    private By txtUsername = By.name("username");
    private By txtPassword = By.name("password");
    private By btnLogin = By.cssSelector("button.btn");
    private By lblErrorMessage = By.cssSelector(".error");

    // Khởi tạo trang đăng nhập
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );
    }

    // Mở trang đăng nhập
    public void open(String loginUrl) {
        driver.get(loginUrl);
        wait.until(ExpectedConditions.visibilityOfElementLocated(txtUsername));
    }

    // Nhập tài khoản
    public void enterUsername(String username) {
        WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(txtUsername)
        );

        element.clear();
        element.sendKeys(username);
    }

    // Nhập mật khẩu
    public void enterPassword(String password) {
        WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(txtPassword)
        );

        element.clear();
        element.sendKeys(password);
    }

    // Nhấn nút đăng nhập
    public void clickLogin() {
        wait.until(
            ExpectedConditions.elementToBeClickable(btnLogin)
        ).click();
    }

    // Thực hiện đăng nhập
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    // Lấy thông báo lỗi
    public String getErrorMessage() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(lblErrorMessage)
        ).getText();
    }
}
