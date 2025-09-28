package anhtester.com.testcases;

import anhtester.com.common.BaseTest;
import anhtester.com.pages.customers.CustomersPage;
import anhtester.com.pages.DashboardPage;
import anhtester.com.pages.LoginPage;
import org.testng.annotations.Test;

public class DashboardTest extends BaseTest {

    LoginPage loginPage;
    DashboardPage dashboardPage;
    CustomersPage customersPage;

    @Test
    public void testOpenMenuOnDashboard(){
        loginPage = new LoginPage();

        //Kiểm tra trang Dashboard là đúng
        dashboardPage = loginPage.login("admin@example.com", "123456");
        dashboardPage.verifyDashboardPage();

        //Kiểm tra menu Customers click vào mở được trang
        customersPage = dashboardPage.openCustomerPage();
        customersPage.verifyCustomersPage();

    }



    @Test
    public void testFilterWidgetOnDashboard(){
        loginPage = new LoginPage();
        //Liên kết trang được xary ra nhờ hàm login tra vè là sự khởi tạo cảu trang dashboard
        dashboardPage = loginPage.login("admin@example.com", "123456");
        dashboardPage.verifyDashboardPage();

        //Check filter Widget on Dashboard
        dashboardPage.verifyFilterStatistics();

    }
}
