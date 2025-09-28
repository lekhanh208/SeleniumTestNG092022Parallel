package anhtester.com.pages;

import anhtester.com.drivers.DriverManager;
import anhtester.com.keywords.WebUI;
import static anhtester.com.keywords.WebUI.*;
import anhtester.com.pages.customers.CustomersPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class DashboardPage {

    //Data trong nội bộ trang Dashboard
    private String PAGE_URL = "https://crm.anhtester.com/admin/";
    private String PAGE_TEXT = "Dashboard Options";

    //Các Object
    By menuCustomer = By.xpath("//span[normalize-space()='Customers']");
    By buttonOptionDashboard = By.xpath("//div[@class='screen-options-btn']");
    By widgetStatistics = By.xpath("(//div[@class='top_stats_wrapper'])[1]");
    By checkboxQuickStatistics = By.xpath("//label[.='Quick Statistics']");

//    public DashboardPage() {
//    }

    //Hàm xây dựng


    //Hàm xử lý
    public void verifyDashboardPage(){
        //Kiểm tra URL chứa phần tử thuộc trang DB
        //Kiểm tra text hoặc Object chỉ có trang DB có
        Assert.assertEquals(getCurrentUrl(), PAGE_URL, "URL chưa đúng trang Dashboard");
        Assert.assertTrue(checkElementExist(buttonOptionDashboard), "Dashboard Options not existing");
    }


    public CustomersPage openCustomerPage(){
        waitForPageLoaded();
        clickElement(menuCustomer);

        return new CustomersPage();
    }

    public void clickCheckboxQuickStatistics(){
        clickElement(buttonOptionDashboard);
        clickElement(widgetStatistics);
    }

    public void verifyFilterStatistics(){
        //Kiểm tra widget này đang hiển thị
        Assert.assertTrue(verifyElementVisible(widgetStatistics, 5), "Widget Statistics default is not visible");
        //Nhấn uncheckbox this widget
        clickCheckboxQuickStatistics();
        //Kiểm tra widget trên đã bị ẩn (not invisible)
        Assert.assertTrue(verifyElementNOTVisible(widgetStatistics, 5), "Widget Statistics is visible");

    }



}
