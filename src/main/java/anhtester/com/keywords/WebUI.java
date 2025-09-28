package anhtester.com.keywords;

import anhtester.com.utils.LogUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

//Có thể import để mất DriverManager
import static anhtester.com.drivers.DriverManager.getDriver;


public class WebUI {
    private static int EXPLICIT_WAIT_TIMEOUT = 10;
    private static int WAIT_PAGE_LOADED_TIMEOUT = 30;


    public static void logConsole(String message) {
        System.out.println(message);
    }

    public static void hoverOnElement(By by){
        waitForElementVisible(by);
        Actions action = new Actions(getDriver());
        action.moveToElement(getElement(by));
        LogUtils.info("Hover on element: " + by);
    }

    public static WebElement highLightElement(By by) {
        waitForElementVisible(by);
        // Tô màu border ngoài chính element chỉ định - màu đỏ (có thể đổi màu khác)
        if (getDriver() instanceof JavascriptExecutor) {
            ((JavascriptExecutor) getDriver()).executeScript("arguments[0].style.border='3px solid red'", getElement(by));
            sleep(1);
        }
        return getElement(by);
    }

    public static void rightClickElement(By by){
        waitForElementVisible(by);
        Actions action = new Actions(getDriver());
        action.contextClick(getElement(by));
        LogUtils.info("Right click on element: " + by);
    }

    public static void openURL(String URL) {
        getDriver().get(URL);
        waitForPageLoaded();
        LogUtils.info("Open URL: " + URL);
    }

    public static String getCurrentUrl() {
        waitForPageLoaded();
        LogUtils.info("Get Current URL: " + getDriver().getCurrentUrl());
        return getDriver().getCurrentUrl();
    }

    public static WebElement getElement(By by) {
        return getDriver().findElement(by);
    }

    public static void clickElement(By by) {
        waitForElementVisible(by);
        highLightElement(by);
        getElement(by).click();
        LogUtils.info("Click on element " + by);
    }

    public static void setText(By by, String value) {
        waitForElementVisible(by);
        getElement(by).sendKeys(value);
        LogUtils.info("Set text " + value + " on element");
    }

    public static String getText(By by) {
        waitForElementVisible(by);
        LogUtils.info("Get text of element: " + by);
        LogUtils.info("==> Text: " + getElement(by).getText());
        return getElement(by).getText();
    }

    public static String getAttribute(By by, String attributename) {
        LogUtils.info("Get attribute value of element: " + by);
        LogUtils.info("==> Attribute value: " + getElement(by).getAttribute(attributename));
        return getElement(by).getAttribute(attributename);
    }

    public static void scrollToElementWithJS(By by) {
        waitForElementPresent(by);
        //Dùng JavascriptExecutor
        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        js.executeScript("arguments[0].scrollIntoView(true);", getElement(by));
//        LogUtils.info("Scroll to element " + by);
    }

    public static void scrollToElement(By by) {
        //Dùng action class

    }

    public static void scrollToElementWithRobot(By by) {
        //Dùng robot class

    }

    public static void scrollToEnd() {
        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        js.executeScript("window.scrollTo(0,document.body.scrollHeight)");

    }


    public static void sleep(double second) {
        try {
            Thread.sleep((long) (1000 * second));

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static void waitForElementVisible(By by) {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(EXPLICIT_WAIT_TIMEOUT), Duration.ofMillis(500));

        wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    public static void waitForElementVisible(By by, int second) {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(second), Duration.ofMillis(500));

        wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    public static void waitForElementPresent(By by, int second) {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(second));

        wait.until(ExpectedConditions.presenceOfElementLocated(by));
    }

    public static void waitForElementPresent(By by) {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(EXPLICIT_WAIT_TIMEOUT));

        wait.until(ExpectedConditions.presenceOfElementLocated(by));
    }


    public static Boolean checkElementExist(String xpath) {
        List<WebElement> listElement = getDriver().findElements(By.xpath(xpath));

        if (listElement.size() > 0) {
            System.out.println("Element " + xpath + " existing.");
            return true;
        } else {
            System.out.println("Element " + xpath + " NOT exist.");
            return false;
        }
    }


    public static void waitForElementClickable(By by, int second) {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(second));

        wait.until(ExpectedConditions.elementToBeClickable(by));
    }

    //Kiểm tra element có visible trong một khoảng thời gian cố định hay không
    public static boolean verifyElementVisible(By by, int second) {
        try {
            WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(second), Duration.ofMillis(500));
            wait.until(ExpectedConditions.visibilityOfElementLocated(by));
            return true;
        } catch (TimeoutException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean verifyElementNOTVisible(By by, int second) {

        //try catch có sự can thiệp của hệ thống mà if else không có
        //if khi nào điều kiện trong đó đúng hết, thì nó mới thực hiện cái if, còn sai hết mới thực hiện cái else
        //try check điều kiện từ từ, sai cái nào thì nhảy sang catch luôn
        //tại sao dùng try catch??
        //vì wait until khi nào đúng khi nào sai, phải thực hiện trong vòng bao lâu mới biết
        //còn if else phải biết ngay
        //có sự can thiện hệ thoonga timeout ->dde iết được chi tiết lỗi

        try {
            WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(second), Duration.ofMillis(500));
            wait.until(ExpectedConditions.invisibilityOfElementLocated(by));
            return true;
        } catch (TimeoutException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean verifyElementNOTPresent(By by) {

        try {
            WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(EXPLICIT_WAIT_TIMEOUT), Duration.ofMillis(500));
            wait.until(ExpectedConditions.presenceOfElementLocated(by));
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    public static Boolean checkElementExist(By by) {
        List<WebElement> listElement = getDriver().findElements(by);

        if (listElement.size() > 0) {
            System.out.println("Element " + by + " existing.");
            return true;
        } else {
            System.out.println("Element " + by + " NOT exist.");
            return false;
        }
    }


    /**
     * Wait for Page loaded
     * Chờ đợi trang tải xong (Javascript tải xong)
     */
    public static void waitForPageLoaded() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(WAIT_PAGE_LOADED_TIMEOUT), Duration.ofMillis(500));
        JavascriptExecutor js = (JavascriptExecutor) getDriver();

        //Wait for Javascript to load
        ExpectedCondition<Boolean> jsLoad = new ExpectedCondition<Boolean>() {
            @Override
            public Boolean apply(WebDriver driver) {
                return js.executeScript("return document.readyState").toString().equals("complete");
            }
        };

        //Check JS is Ready
        boolean jsReady = js.executeScript("return document.readyState").toString().equals("complete");

        //Wait Javascript until it is Ready!
        if (!jsReady) {
            System.out.println("Javascript is NOT Ready.");
            //Wait for Javascript to load
            try {
                wait.until(jsLoad);
            } catch (Throwable error) {
                error.printStackTrace();
                Assert.fail("FAILED. Timeout waiting for page load."); //nớ bỏ scope<test>scope ở pom
            }
        }
    }
}
