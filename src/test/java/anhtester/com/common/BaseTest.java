package anhtester.com.common;

import anhtester.com.drivers.DriverManager;
import anhtester.com.helpers.CaptureHelper;
import anhtester.com.helpers.PropertiesHelper;
import anhtester.com.listeners.TestListener;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.time.Duration;

@Listeners(TestListener.class) //nhớ phải để Listener trên class
public class BaseTest {


    @BeforeMethod
    @Parameters({"browser"})
    public static void createDriver(@Optional("chrome") String browser) {
        WebDriver driver = setupDriver(browser);
        PropertiesHelper.loadAllFiles();
        DriverManager.setDriver(driver); //Set luồng 1 giá trị 1
        //Để có giá trị trong ThreadLocal phải set trước, truyền driver vô dòng 23
        //driver đó mang giá trị từ dòng 22, tu setup Browser
        //ở dòng 22, biến trung gian driver lưu giá trị setupDriver vào
    }

    public static WebDriver setupDriver(String browserName) {
        //Dùng giá trị cục bộ
        WebDriver driver;
        switch (browserName.trim().toLowerCase()) {
            case "chrome":
                driver = initChromeDriver();
                break;
            case "firefox":
                driver = initFirefoxDriver();
                break;
            case "edge":
                driver = initEdgeDriver();
                break;
            default:
                System.out.println("Browser: " + browserName + " is invalid, Launching Chrome as browser of choice...");
                driver = initChromeDriver();
        }
        return driver;
    }

    private static WebDriver initChromeDriver() {
        System.out.println("Launching Chrome browser...");
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        return driver;
    }

    private static WebDriver initEdgeDriver() {
        System.out.println("Launching Edge browser...");
        WebDriverManager.edgedriver().setup();
        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();
        return driver;
    }

    private static WebDriver initFirefoxDriver() {
        System.out.println("Launching Firefox browser...");
        WebDriverManager.firefoxdriver().setup();
        WebDriver driver = new FirefoxDriver();
        driver.manage().window().maximize();
        return driver;
    }

    @AfterMethod
    public static void closeDriver() {
//        if (iTestResult.getStatus() == ITestResult.FAILURE) {
//            //Chụp màn hình lại
//            CaptureHelper.captureScreenshot(iTestResult.getName());
//        }

//        CaptureHelper.stopRecord();

        if(DriverManager.getDriver()!=null) {
        DriverManager.quit();
        //chứa 2 lệnh: tắt broswer và xóa luôn giá trị driver trong thread
        }
}
}
