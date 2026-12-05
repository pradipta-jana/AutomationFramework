package com.ecommerce.framework.reports;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public final class ExtentReportManager {
    private static final Path REPORT_PATH = Path.of("reports", "ExtentReport.html");
    private static final ExtentReports EXTENT_REPORTS = createExtentReports();
    private static final ThreadLocal<ExtentTest> CURRENT_TEST = new ThreadLocal<>();

    private ExtentReportManager() {
    }

    public static void startTest(String testName) {
        CURRENT_TEST.set(EXTENT_REPORTS.createTest(testName));
    }

    public static void logTestResult(ITestResult result) {
        ExtentTest test = CURRENT_TEST.get();
        if (test == null) {
            throw new IllegalStateException("No Extent test has been started for " + result.getName());
        }

        switch (result.getStatus()) {
            case ITestResult.SUCCESS -> test.pass("Test passed");
            case ITestResult.FAILURE -> logFailure(test, result);
            case ITestResult.SKIP -> logSkip(test, result);
            default -> test.warning("Test finished with status " + result.getStatus());
        }

        CURRENT_TEST.remove();
    }

    public static ExtentReports getExtentReports() {
        return EXTENT_REPORTS;
    }

    private static ExtentReports createExtentReports() {
        try {
            Files.createDirectories(REPORT_PATH.getParent());
        } catch (IOException e) {
            throw new IllegalStateException("Unable to create the report output directory", e);
        }

        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(REPORT_PATH.toString());
        sparkReporter.config().setDocumentTitle("Automation Framework Test Report");
        sparkReporter.config().setReportName("Test Execution Results");

        ExtentReports extentReports = new ExtentReports();
        extentReports.attachReporter(sparkReporter);
        return extentReports;
    }

    private static void logFailure(ExtentTest test, ITestResult result) {
        Throwable throwable = result.getThrowable();
        if (throwable != null) {
            test.fail(throwable);
        } else {
            test.fail("Test failed");
        }
    }

    private static void logSkip(ExtentTest test, ITestResult result) {
        Throwable throwable = result.getThrowable();
        if (throwable != null) {
            test.skip(throwable);
        } else {
            test.skip("Test skipped");
        }
    }
}
