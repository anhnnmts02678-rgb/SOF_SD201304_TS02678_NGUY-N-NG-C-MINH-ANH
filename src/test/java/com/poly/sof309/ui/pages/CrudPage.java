package com.poly.sof309.ui.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object cho trang CRUD Sản phẩm (employee/product.jsp & employee/product_form.jsp).
 */
public class CrudPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Danh sách sản phẩm (product.jsp)
    private final By btnAddProduct = By.cssSelector("a[href*='EmployeeSanphamServlet?action=add']");
    private final By txtSearchKeyword = By.name("keyword");
    private final By btnSearch = By.cssSelector("form.search-box button[type='submit']");
    private final By tableRows = By.cssSelector("table tbody tr");
    private final By lblAlertError = By.cssSelector(".alert.alert-error");

    // Form thêm / sửa sản phẩm (product_form.jsp)
    private final By txtTenSP = By.name("tenSP");
    private final By txtGiaThanh = By.name("giaThanh");
    private final By txtSoLuong = By.name("soLuong");
    private final By selDanhMuc = By.name("maDM");
    private final By selKhuyenMai = By.name("maKM");
    private final By txtNguonGoc = By.name("nguonGoc");
    private final By btnSubmitForm = By.cssSelector("form[action='EmployeeSanphamServlet'] button[type='submit']");

    public CrudPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openProductList(String listUrl) {
        driver.get(listUrl);
        wait.until(ExpectedConditions.visibilityOfElementLocated(btnAddProduct));
    }

    public void clickAddProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(btnAddProduct)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(txtTenSP));
    }

    private void type(By locator, String value) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        el.clear();
        el.sendKeys(value);
    }

    public void fillProductForm(String tenSP, String giaThanh, String soLuong, String nguonGoc) {
        type(txtTenSP, tenSP);
        type(txtGiaThanh, giaThanh);
        type(txtSoLuong, soLuong);
        if (nguonGoc != null) {
            type(txtNguonGoc, nguonGoc);
        }
    }

    public void selectFirstAvailableCategoryIfPresent() {
        WebElement selectEl = wait.until(ExpectedConditions.visibilityOfElementLocated(selDanhMuc));
        Select select = new Select(selectEl);
        if (select.getOptions().size() > 1) {
            select.selectByIndex(1);
        }
    }

    public void selectFirstAvailablePromotionIfPresent() {
        WebElement selectEl = wait.until(ExpectedConditions.visibilityOfElementLocated(selKhuyenMai));
        Select select = new Select(selectEl);
        if (select.getOptions().size() > 1) {
            select.selectByIndex(1);
        }
    }

    public void submitForm() {
        wait.until(ExpectedConditions.elementToBeClickable(btnSubmitForm)).click();
        wait.until(ExpectedConditions.or(
                ExpectedConditions.urlContains("action=edit"),
                ExpectedConditions.visibilityOfElementLocated(lblAlertError)
        ));
        List<WebElement> errors = driver.findElements(lblAlertError);
        if (!errors.isEmpty() && errors.get(0).isDisplayed()) {
            throw new IllegalStateException("Lưu sản phẩm thất bại trên server: " + errors.get(0).getText());
        }
    }

    public void searchByKeyword(String keyword) {
        type(txtSearchKeyword, keyword);
        wait.until(ExpectedConditions.elementToBeClickable(btnSearch)).click();
        wait.until(ExpectedConditions.urlContains("keyword="));
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(tableRows),
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".empty-state"))
        ));
    }

    public boolean isProductDisplayed(String productName) {
        List<WebElement> rows = driver.findElements(tableRows);
        for (WebElement row : rows) {
            if (row.getText().contains(productName)) {
                return true;
            }
        }
        return false;
    }

    public void clickEditForProduct(String productName) {
        List<WebElement> rows = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tableRows));
        for (WebElement row : rows) {
            if (row.getText().contains(productName)) {
                row.findElement(By.cssSelector("a[href*='action=edit']")).click();
                wait.until(ExpectedConditions.visibilityOfElementLocated(txtTenSP));
                return;
            }
        }
        throw new IllegalStateException("Không tìm thấy sản phẩm để sửa: " + productName);
    }

    public void clickDeleteForProductAndConfirm(String productName) {
        List<WebElement> rows = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tableRows));
        for (WebElement row : rows) {
            if (row.getText().contains(productName)) {
                row.findElement(By.cssSelector("a[href*='action=delete']")).click();
                Alert alert = wait.until(ExpectedConditions.alertIsPresent());
                alert.accept();
                wait.until(ExpectedConditions.urlContains("action=list"));
                return;
            }
        }
        throw new IllegalStateException("Không tìm thấy sản phẩm để xóa: " + productName);
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(lblAlertError)).getText();
    }
}
