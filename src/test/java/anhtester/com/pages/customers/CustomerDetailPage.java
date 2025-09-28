package anhtester.com.pages.customers;

import anhtester.com.keywords.WebUI;
import static anhtester.com.keywords.WebUI.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class CustomerDetailPage extends AddCustomerPage{

    //Object Customer Detail Page
    //Không phải khai báo lại, tết kiệm thời gian
    //Lỡ có thay đổi => thay doi AddCustomer

//    public CustomerDetailPage(){
//        super();
//    }

    public void checkCustomerDetail(String customerName){
        WebUI.waitForPageLoaded();
        //Kiểm tra thì dùng Assert
        //Phải dùng equal chứ ko dùng contain
        System.out.println(getAttribute(company, "value"));
        System.out.println(getAttribute(vat, "value"));
        System.out.println(getAttribute(phonenumber,"value"));
        Assert.assertEquals(getAttribute(company, "value"),customerName, "Company Name not match");
        Assert.assertEquals(getAttribute(vat, "value"),"10", "VAT not match");
        Assert.assertEquals(getAttribute(phonenumber,"value"),"123456", "Phonenumber not match");

    }
}
