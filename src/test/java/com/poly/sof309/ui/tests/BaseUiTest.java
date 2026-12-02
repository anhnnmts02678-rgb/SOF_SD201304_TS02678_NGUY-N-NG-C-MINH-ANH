package com.poly.sof309.ui.tests;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import com.poly.sof309.ui.listeners.ScreenshotListener;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

/**
 * Lớp nền tảng TestNG cho các kịch bản Selenium UI Test.
 * Hỗ trợ chạy Chrome có giao diện ở local và Headless khi CI=true.
 */
@Listeners(ScreenshotListener.class)
public abstract class BaseUiTest {

    protected WebDriver driver;
    protected final String baseUrl = System.getProperty("baseUrl", "http://localhost:8080/sof309-assignment-1.0-SNAPSHOT");

    public WebDriver getDriver() {
        return driver;
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        ChromeOptions options = new ChromeOptions();

        // Tắt popup "Change your password / data breach" của Chrome Password Manager
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--disable-features=PasswordLeakDetection");

        if (Boolean.parseBoolean(System.getenv("CI"))) {
            options.addArguments("--headless=new");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
        }

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
