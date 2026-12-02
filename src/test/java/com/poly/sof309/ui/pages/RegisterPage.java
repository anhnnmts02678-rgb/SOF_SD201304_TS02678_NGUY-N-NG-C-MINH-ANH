package com.poly.sof309.ui.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object cho trang Đăng ký (register.jsp).
 */
public class RegisterPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By txtUsername = By.name("username");
    private final By txtEmail = By.name("email");
    private final By txtFullName = By.name("fullName");
    private final By txtPhone = By.name("sdt");
    private final By txtAddress = By.name("address");
    private final By txtPassword = By.name("password");
    private final By txtConfirmPassword = By.name("confirmPassword");
    private final By btnRegister = By.cssSelector("form[action='RegisterServlet'] button.btn");
    private final By lblErrorMessage = By.cssSelector("form[action='RegisterServlet'] div[style*='color:red']");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open(String registerUrl) {
        driver.get(registerUrl);
        wait.until(ExpectedConditions.visibilityOfElementLocated(txtUsername));
    }

    private void type(By locator, String value) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        el.clear();
        el.sendKeys(value);
    }

    public void register(String username, String email, String fullName, String phone,
                         String address, String password, String confirmPassword) {
        type(txtUsername, username);
        type(txtEmail, email);
        type(txtFullName, fullName);
        type(txtPhone, phone);
        type(txtAddress, address);
        type(txtPassword, password);
        type(txtConfirmPassword, confirmPassword);
        wait.until(ExpectedConditions.elementToBeClickable(btnRegister)).click();
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(lblErrorMessage)).getText();
    }
}
