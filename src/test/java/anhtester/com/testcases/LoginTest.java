package anhtester.com.testcases;

import anhtester.com.common.BaseTest;
import anhtester.com.constant.ConstantData;
import anhtester.com.dataproviders.DataLogin;
import anhtester.com.drivers.DriverManager;
import anhtester.com.helpers.CaptureHelper;
import anhtester.com.helpers.ExcelHelper;
import anhtester.com.helpers.PropertiesHelper;
import anhtester.com.keywords.WebUI;
import anhtester.com.listeners.TestListener;
import anhtester.com.pages.LoginPage;
import anhtester.com.utils.LogUtils;
import org.openqa.selenium.By;
import org.testng.IDynamicGraph;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.util.Hashtable;

//@Listeners(TestListener.class)
public class LoginTest extends BaseTest {

    //Khai báo trên đây để tránh duplicate code
    //Để chung để các test case xài chung
    //Biến toàn cục
    LoginPage loginPage;

    @BeforeClass
    public void setupClass(){
        CaptureHelper.startRecord("LoginTest");
    }

    @AfterTest
    public void tearDownClass(){
        CaptureHelper.stopRecord();
    }

    @Test
    public void LoginTestSuccess() {
        //Khởi tạo đối tượng từ BaseTest
        //Truyền driver từ BaseTest
        loginPage = new LoginPage();

        //Gọi hàm login từlLoginPage để dùng
        loginPage.login(PropertiesHelper.getValue("email"), PropertiesHelper.getValue("password"));
        PropertiesHelper.setFile("src/test/resources/configs/data.properties");
        PropertiesHelper.setValue("label", WebUI.getText(By.xpath("//span[normalize-space()='Invoice overview']")));
    }

    @Test
    public void LoginTest2() {
        loginPage = new LoginPage();

        ExcelHelper excelHelper = new ExcelHelper();
        excelHelper.setExcelFile("src/test/resources/datatest/CRM.xlsx", "Login");

        //Gọi hàm login từlLoginPage để dùng
        loginPage.login(excelHelper.getCellData(ConstantData.EMAIL, 1), excelHelper.getCellData("PASSWORD", 1));

        //Chạy tới dòng này là passed
        excelHelper.setCellData("Passed", 1, "RESULT");

    }

    @Test(dataProvider = "dataProviderLoginCRM", dataProviderClass = DataLogin.class)
    public void LoginTest3(String email, String password) {
        loginPage = new LoginPage();
        loginPage.loginInvalidEmail(email, password);
        //Data nên truyền bên Test, hạn chế truyền vào page
    }

    @Test(dataProvider = "data_provider_login_excel", dataProviderClass = DataLogin.class)
    public void LoginTestFromDataProviderExcel(String email, String password, String result) {
        loginPage = new LoginPage();
        loginPage.login(email, password);
    }

    @Test(dataProvider = "data_provider_login_excel_custom_row", dataProviderClass = DataLogin.class)
    //Phải truyền Hashtable, phải lấy data. gọi giá trị
    public void LoginTestFromDataProviderExcelCustomRow(Hashtable< String, String > data) {
        loginPage = new LoginPage();
        loginPage.login(data.get("EMAIL"), data.get("PASSWORD"));
    }

    @Test
    public void LoginTestInvalidEmail() {
        loginPage = new LoginPage();

        loginPage.loginInvalidEmail("admin@example.com123", "123456");
    }
}
