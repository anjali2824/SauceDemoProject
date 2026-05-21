package com.qentelli.CodeStructureDemo.listeners;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.qentelli.CodeStructureDemo.base.BaseTest;
import com.qentelli.CodeStructureDemo.utils.ScreenshotUtils;

public class TestListener implements ITestListener {

    private static final Logger log =
            LogManager.getLogger(TestListener.class);

    private static ExtentReports extent;
    private static ExtentTest test;

    @Override
    public void onStart(ITestContext context) {

        ExtentSparkReporter spark =
                new ExtentSparkReporter("reports/ExtentReport.html");

        extent = new ExtentReports();
        extent.attachReporter(spark);

        log.info("=== Test Execution Started ===");
    }

    @Override
    public void onTestStart(ITestResult result) {

        test = extent.createTest(result.getName());

        log.info("STARTED: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        log.info("PASSED: " + result.getName());

        Object[] params = result.getParameters();

        if (params.length >= 3) {

            String username = params[0].toString();
            String expectedResult = params[2].toString();

            if (expectedResult.equalsIgnoreCase("invalid")
                    || username.equalsIgnoreCase("locked_out_user")) {

                String screenshotPath =
                        ScreenshotUtils.captureScreenshot(
                                BaseTest.getDriver(),
                                username
                        );

                test.pass("Invalid user scenario screenshot")
                    .addScreenCaptureFromPath(screenshotPath);

                log.info("Invalid user screenshot captured");
                return;
            }
        }

        test.pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        log.error("FAILED: " + result.getName());

        String screenshotPath =
                ScreenshotUtils.captureScreenshot(
                        BaseTest.getDriver(),
                        result.getName()
                );

        test.fail(result.getThrowable())
            .addScreenCaptureFromPath(screenshotPath);

        log.info("Failure screenshot captured");
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        test.skip("Test Skipped");

        log.warn("SKIPPED: " + result.getName());
    }

    @Override
    public void onFinish(ITestContext context) {

        extent.flush();

        log.info("=== Test Execution Finished ===");
    }
}