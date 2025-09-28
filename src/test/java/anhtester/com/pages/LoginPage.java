package anhtester.com.pages;

import anhtester.com.drivers.DriverManager;
import anhtester.com.helpers.PropertiesHelper;
import anhtester.com.keywords.WebUI;
import static anhtester.com.keywords.WebUI.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginPage {

    private String URL = "https://crm.anhtester.com/admin/authentication";

    private String PAGETEXT = "Login";

    //Lưu Object của trang login
    //Dùng đối tượng By trong Selenium để khai báo tên Object cùng giá trị Locator tương ứng
    By headerPage = By.xpath("//h1");
    By inputEmail = By.xpath("//input[@id='email']");
    By inputPassword = By.xpath("//input[@id='password']");
    By buttonLogin = By.xpath("//button");
    By messageErrorEmail = By.xpath("//div[@class='text-center alert alert-danger']");

//    public LoginPage() {}

    //hàm xây dựng để truyền vào driver

    //Viết các hàm xu lý cho trang Login
    public void verifyHeaderPage() {
        Assert.assertEquals(getText(headerPage), "Login", "FAIL.Header not match");
    }

    public void verifyErrorMessageDisplay(){
        Assert.assertTrue(getElement(messageErrorEmail).isDisplayed(), "FAIL. Error message no display");
        Assert.assertEquals(getText(messageErrorEmail), "Invalid email or password", "FAIL. Content of the Error message not match");
    }

    public void enterEmail(String email) {
        setText(inputEmail, email);
    }

    public void enterPassword(String password) {
        setText(inputPassword, password);
    }

    public void clickOnLoginButton() {
        clickElement(buttonLogin);
    }

    public DashboardPage login(String email, String password) {
        openURL(PropertiesHelper.getValue("url"));
        verifyHeaderPage();
        enterEmail(email);
        enterPassword(password);
        clickOnLoginButton();
        Assert.assertTrue(WebUI.verifyElementNOTPresent(messageErrorEmail), "Login không thành công");
        return new DashboardPage();
    }

    public void loginInvalidEmail(String email, String password) {
        openURL(PropertiesHelper.getValue("url"));
        verifyHeaderPage();
        enterEmail(email);
        enterPassword(password);
        clickOnLoginButton();
        //Kiểm tra message thông báo lỗi
        verifyErrorMessageDisplay();
    }

}
