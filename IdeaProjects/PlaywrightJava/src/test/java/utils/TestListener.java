package utils;


import com.microsoft.playwright.Page;
import factory.PlaywrightFactory;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

        @Override
        public void onTestFailure(ITestResult result) {
            Page page = PlaywrightFactory.getPage();
            ScreenshotUtil.attachScreenshot(page);
        }
    }

