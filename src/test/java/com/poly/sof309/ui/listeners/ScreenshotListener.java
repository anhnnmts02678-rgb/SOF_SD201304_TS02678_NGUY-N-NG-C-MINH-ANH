package com.poly.sof309.ui.listeners;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.poly.sof309.ui.tests.BaseUiTest;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * [Y4 - P2] TestNG Listener tự động chụp ảnh màn hình vào thư mục screenshots/ khi test fail.
 */
public class ScreenshotListener implements ITestListener {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    @Override
    public void onTestFailure(ITestResult result) {
        Object instance = result.getInstance();
        if (!(instance instanceof BaseUiTest)) {
            return;
        }

        WebDriver driver = ((BaseUiTest) instance).getDriver();
        if (driver == null) {
            return;
        }

        try {
            Path screenshotDir = Paths.get("screenshots");
            Files.createDirectories(screenshotDir);

            String timestamp = LocalDateTime.now().format(FORMATTER);
            String fileName = result.getMethod().getMethodName() + "_" + timestamp + ".png";
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Path destPath = screenshotDir.resolve(fileName);

            Files.copy(srcFile.toPath(), destPath, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("[ScreenshotListener] Đã lưu ảnh lỗi tại: " + destPath.toAbsolutePath());
        } catch (IOException e) {
            System.err.println("[ScreenshotListener] Không thể lưu ảnh lỗi: " + e.getMessage());
        }
    }
}
