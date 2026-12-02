package com.poly.sof309.ui.tests;

import com.poly.sof309.ui.pages.CrudPage;
import com.poly.sof309.ui.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * [Y4 - P2] Kịch bản TestNG + Selenium POM kiểm thử CRUD Sản phẩm (EmployeeSanphamServlet).
 */
public class CrudTest extends BaseUiTest {

    private LoginPage loginPage;
    private CrudPage crudPage;

    @BeforeMethod(alwaysRun = true)
    public void initPages() {
        loginPage = new LoginPage(driver);
        crudPage = new CrudPage(driver);
    }

    @Test(groups = {"smoke"}, description = "Kiểm tra đăng nhập nhân viên sẵn sàng trước khi CRUD")
    public void testStaffLoginBeforeCrud() {
        String staffUser = System.getProperty("staffUser", "employee1@gmail.com");
        String staffPass = System.getProperty("staffPass", "123456");

        loginPage.open(baseUrl + "/login.jsp");
        loginPage.login(staffUser, staffPass);

        Assert.assertTrue(
                driver.getCurrentUrl().contains("index.jsp"),
                "Nhân viên phải đăng nhập thành công trước khi thực hiện CRUD"
        );
    }

    @Test(dependsOnMethods = {"testStaffLoginBeforeCrud"}, groups = {"regression"},
            description = "CRUD Sản phẩm: Thêm, Tìm kiếm, Sửa và Xóa sản phẩm")
    public void testProductCrudFlowUI() {
        String staffUser = System.getProperty("staffUser", "employee1@gmail.com");
        String staffPass = System.getProperty("staffPass", "123456");

        // 1. Đăng nhập tài khoản Employee để vào trang quản lý
        loginPage.open(baseUrl + "/login.jsp");
        loginPage.login(staffUser, staffPass);

        // 2. Mở danh sách sản phẩm và thêm mới
        crudPage.openProductList(baseUrl + "/employee/EmployeeSanphamServlet");
        crudPage.clickAddProduct();

        String productName = "SP Selenium " + System.currentTimeMillis();
        crudPage.fillProductForm(productName, "150000", "10", "Viet Nam");
        crudPage.selectFirstAvailableCategoryIfPresent();
        crudPage.selectFirstAvailablePromotionIfPresent();
        crudPage.submitForm();

        // 3. Quay lại danh sách và tìm kiếm sản phẩm vừa tạo
        crudPage.openProductList(baseUrl + "/employee/EmployeeSanphamServlet");
        crudPage.searchByKeyword(productName);
        Assert.assertTrue(
                crudPage.isProductDisplayed(productName),
                "Sản phẩm vừa thêm phải xuất hiện trong bảng danh sách"
        );

        // 4. Sửa tên sản phẩm
        String updatedName = productName + " Updated";
        crudPage.clickEditForProduct(productName);
        crudPage.fillProductForm(updatedName, "200000", "20", "Nhat Ban");
        crudPage.submitForm();

        crudPage.openProductList(baseUrl + "/employee/EmployeeSanphamServlet");
        crudPage.searchByKeyword(updatedName);
        Assert.assertTrue(
                crudPage.isProductDisplayed(updatedName),
                "Sản phẩm sau khi sửa phải hiển thị tên mới"
        );

        // 5. Xóa sản phẩm test để giữ sạch dữ liệu
        crudPage.clickDeleteForProductAndConfirm(updatedName);
        crudPage.searchByKeyword(updatedName);
        Assert.assertFalse(
                crudPage.isProductDisplayed(updatedName),
                "Sản phẩm sau khi xóa không còn hiển thị trong danh sách"
        );
    }
}
