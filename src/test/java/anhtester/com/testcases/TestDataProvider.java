package anhtester.com.testcases;

import anhtester.com.dataproviders.DataLogin;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TestDataProvider {

//Bao nhiu gia tri tren truyen xuong = bay nhiu tham so
    @Test (dataProvider = "dataProviderLoginCRM", dataProviderClass = DataLogin.class)//lay ten data provider
    public void testLoginCRM(String email, String password){
        System.out.println(email + " - " + password);

        WebDriverManager.edgedriver().setup();
        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.quit();
    }
    //tuong ung 1 lan chay cua testcase nhan

    @Test (dataProvider = "dataProviderLoginCMS")
    //phải có đủ tham số để truyền giá trị vào
    public void testLoginCMS(String email, String password, int pin){
        System.out.println(email + " - " + password + " - " + pin);
    }
}
