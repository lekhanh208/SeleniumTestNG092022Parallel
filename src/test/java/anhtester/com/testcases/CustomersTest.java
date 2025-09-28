package anhtester.com.testcases;

import anhtester.com.common.BaseTest;
import anhtester.com.helpers.CaptureHelper;
import anhtester.com.pages.customers.AddCustomerPage;
import anhtester.com.pages.customers.CustomerDetailPage;
import anhtester.com.pages.customers.CustomersPage;
import anhtester.com.pages.DashboardPage;
import anhtester.com.pages.LoginPage;
import org.testng.annotations.Test;

import java.lang.reflect.Method;

public class CustomersTest extends BaseTest {

    LoginPage loginPage;
    DashboardPage dashboardPage;
    CustomersPage customersPage;
    AddCustomerPage addCustomerPage;
    CustomerDetailPage customerDetailPage;

    @Test
    public void testAddNewCustomer(Method method){
        CaptureHelper.startRecord(method.getName());
        loginPage = new LoginPage();
        dashboardPage = loginPage.login("admin@example.com", "123456");
        customersPage = dashboardPage.openCustomerPage();

        //Kiểm tra trang Customer page load đưc hay chưa và đúng hay chưa
        customersPage.verifyCustomersPage();
        //Click vào nút new customer
        addCustomerPage = customersPage.clickNewCustomerButton();
        String CUSTOMER_NAME = "Toe";
        addCustomerPage.AddDataNewCustomer(CUSTOMER_NAME);

        //Mở lại trang Customer
        dashboardPage.openCustomerPage();
        //Search giá trị customer vừa add
        customersPage.searchCustomer(CUSTOMER_NAME);
        //Click vào giá tr customer name đầu tiên
        customerDetailPage = customersPage.clickOnFirstRowCustomerName();
        //Check customer detail
        customerDetailPage.checkCustomerDetail(CUSTOMER_NAME);
    }


}
