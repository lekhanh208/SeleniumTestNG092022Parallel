package anhtester.com.drivers;
import org.openqa.selenium.WebDriver;

public class DriverManager {
    //Khai bao bien driver với sự khởi tạo ThreadLocal
    //ThreadLocal chỉ lưu lại những luồng là giá trị WebDriver
    //driver = gì gì thì sẽ lưu vào ThreadLocal
    //chia ra những luồng là id, chuyển ra
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    private DriverManager() {
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    //Nạp 1 giá trị driver -> sự khởi tạo browser
    public static void setDriver(WebDriver driver) {
        DriverManager.driver.set(driver);
    }

    public static void quit() {
        DriverManager.driver.get().quit();
        driver.remove();
    }
}
