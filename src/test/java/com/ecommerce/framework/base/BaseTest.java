package com.ecommerce.framework.base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.ecommerce.framework.config.ConfigManager;
import com.ecommerce.framework.driver.DriverFactory;
import com.ecommerce.framework.reports.ExtentReportManager;
import org.testng.ITestResult;

public class BaseTest {
    // WebDriver instance for the test
    protected WebDriver driver;
    // Initialize the logger for logging purposes
    protected Logger logger = LogManager.getLogger(BaseTest.class);

@BeforeMethod
    // Setup method to initialize the WebDriver and navigate to the base URL
    public void setup(ITestResult result) { 
         driver = DriverFactory.initializeDriver();
         logger.info("Navigating to base URL: " + ConfigManager.getBaseUrl());
         driver.get(ConfigManager.getBaseUrl());
         ExtentReportManager.startTest(result.getMethod().getMethodName());
        }

@AfterMethod
    // Teardown method to quit the WebDriver after the test
    public void tearDown(ITestResult result) { 
        logger.info("Closing browser");
        ExtentReportManager.logTestResult(result);
        if (driver != null) {
        driver.quit();
        }
        ExtentReportManager.getExtentReports().flush();
 }
}
