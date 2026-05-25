package com.automationexcersise.utils;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;


public class TestListener implements ITestListener {

    // ExtentReports instance from manager
    private ExtentReports extent = ExtentReportManager.getInstance();
    // ExtentTest represents single test in report
    private ExtentTest test;
     @Override
    // Called when test starts
    public void onTestStart(ITestResult result) {

        // Create new test entry in report with test method name
        test = extent.createTest(result.getMethod().getMethodName());
        test.log(Status.INFO, "Test Started: " + 
            result.getMethod().getMethodName());     
    }
    @Override
    // Called when test passes
    public void onTestSuccess(ITestResult result) {
        test.log(Status.PASS, "Test Passed: " + 
            result.getMethod().getMethodName());
    }

    @Override
    // Called when test fails
    public void onTestFailure(ITestResult result) {
        // Log failure with error message
        test.log(Status.FAIL, "Test Failed: " + 
            result.getThrowable().getMessage());
    }
    @Override
    // Called when test is skipped
    public void onTestSkipped(ITestResult result) {
        test.log(Status.SKIP, "Test Skipped: " + 
            result.getMethod().getMethodName());
    }

    @Override
    // Called after ALL tests finish - flush saves report to HTML
    public void onFinish(ITestContext context) {
        // flush() writes everything to HTML file
        extent.flush();
    }

}
