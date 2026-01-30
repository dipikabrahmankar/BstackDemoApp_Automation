package com.Bstackdemo.base;

import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.Bstackdemo.reports.ExtentReportManager;
import com.Bstackdemo.utilities.ConfigReader;
import com.Bstackdemo.utilities.ScreenshotUtil;
import com.Bstackdemo.utilities.WebDriverFactory;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;

public class BaseTest {

    protected WebDriver driver;
    protected static ExtentReports extent;
    protected static ExtentTest test;

    @BeforeSuite
    public void startReport() {
        extent = ExtentReportManager.getReportInstance();
    }

    @AfterSuite
    public void endReport() {
        extent.flush();
    }

    @BeforeMethod
    public void setUp(Method method) {
        driver = WebDriverFactory.getDriver(ConfigReader.get("browser"));
        driver.manage().window().maximize();
        driver.get(ConfigReader.get("url"));
        test = extent.createTest(method.getName());
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        try {
            if (result.getStatus() == ITestResult.FAILURE) {
                String screenshotPath =
                        ScreenshotUtil.captureScreenshot(driver, result.getName());
                test.fail(result.getThrowable());
                test.fail("Screenshot:",
                        MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());

            } else if (result.getStatus() == ITestResult.SUCCESS) {
                String screenshotPath =
                        ScreenshotUtil.captureScreenshot(driver, result.getName());
                test.pass("Test Passed",
                        MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());

            } else if (result.getStatus() == ITestResult.SKIP) {
                test.skip("Test Skipped: " + result.getThrowable());
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
