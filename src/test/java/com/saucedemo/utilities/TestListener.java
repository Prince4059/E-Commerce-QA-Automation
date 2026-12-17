package com.saucedemo.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.saucedemo.base.BaseTest;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestNG listener that logs test steps and outcomes to console + ExtentReports,
 * and captures PNG screenshots automatically whenever a test fails.
 */
public class TestListener implements ITestListener {

    private static final ThreadLocal<ExtentTest> CURRENT_TEST = new ThreadLocal<>();
    private ExtentReports extentReports;

    /** Logs an informational step message to both console output and the active ExtentTest. */
    public static void logInfo(String message) {
        System.out.println("[STEP] " + message);
        ExtentTest extentTest = CURRENT_TEST.get();
        if (extentTest != null) {
            extentTest.log(Status.INFO, message);
        }
    }

    @Override
    public void onStart(ITestContext context) {
        extentReports = ExtentReportManager.getReporter();
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String description = result.getMethod().getDescription();
        System.out.println("\n=== STARTING TEST: " + testName + " ===");
        ExtentTest extentTest = extentReports.createTest(testName, description);
        extentTest.assignCategory(result.getTestClass().getRealClass().getSimpleName());
        CURRENT_TEST.set(extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("=== PASSED: " + result.getMethod().getMethodName() + " ===");
        ExtentTest extentTest = CURRENT_TEST.get();
        if (extentTest != null) {
            extentTest.log(Status.PASS, "Test passed successfully.");
            CURRENT_TEST.remove();
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.err.println("=== FAILED: " + result.getMethod().getMethodName() + " ===");
        ExtentTest extentTest = CURRENT_TEST.get();
        if (extentTest == null) {
            return;
        }

        extentTest.log(Status.FAIL, result.getThrowable());

        Object testInstance = result.getInstance();
        if (testInstance instanceof BaseTest baseTest) {
            WebDriver driver = baseTest.getDriver();
            String screenshotPath = ScreenshotUtils.captureScreenshot(driver, result.getMethod().getMethodName());
            if (screenshotPath != null) {
                extentTest.fail("Failure screenshot attached:",
                        MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
            }
        }
        CURRENT_TEST.remove();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("=== SKIPPED: " + result.getMethod().getMethodName() + " ===");
        ExtentTest extentTest = CURRENT_TEST.get();
        if (extentTest != null) {
            extentTest.log(Status.SKIP, "Test skipped: " + result.getThrowable());
            CURRENT_TEST.remove();
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        if (extentReports != null) {
            extentReports.flush();
        }
    }
}
