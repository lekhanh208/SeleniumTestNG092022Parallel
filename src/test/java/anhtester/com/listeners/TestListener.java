package anhtester.com.listeners;

import anhtester.com.helpers.CaptureHelper;
import anhtester.com.helpers.PropertiesHelper;
import anhtester.com.utils.LogUtils;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.internal.annotations.IListeners;

public class TestListener implements ITestListener {

    @Override
    public void onStart(ITestContext result) {
        PropertiesHelper.loadAllFiles();
        //Khởi tao report (Excel and Allure)
    }

    @Override
    public void onFinish(ITestContext result) {
        //Đóng report
    }

    @Override
    public void onTestStart(ITestResult result) {
        LogUtils.info("Running test case " + result.getName());

    }

    @Override
    public void onTestSuccess(ITestResult result) {
        LogUtils.info("Test case " + result.getName() + " is passed");

    }

    @Override
    public void onTestFailure(ITestResult result) {
        LogUtils.error("Test case " + result.getName() + " is failed");
        CaptureHelper.captureScreenshot(result.getName());
        //In chi tiết lỗi ra
        LogUtils.error(result.getThrowable().toString());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        LogUtils.error("Test case " + result.getName() + " is skipped");
        //Ghi chi tiết lỗi ra
        LogUtils.error(result.getThrowable().toString());
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        LogUtils.error("Đây là test case bị fail nhưng có phần success: " + result.getName());
    }

}
