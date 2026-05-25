package com.automationexcersise.utils;

import java.io.File;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {
    // Single instance of ExtentReports shared across all tests
    private static ExtentReports extent;
    // Method to get or create ExtentReports instance
    public static ExtentReports getInstance(){
    // Create only if not already created - Singleton pattern
        if(extent == null){
    // Get project root path dynamically
        String projectPath = System.getProperty("user.dir");    

            // Auto create reports folder if it doesnt exist
            File reportsDir = new File("reports");
            if(!reportsDir.exists()) {
            // mkdirs creates folder and any missing parent folders
            reportsDir.mkdirs();
            }
            // Define where HTML report will be saved
            ExtentSparkReporter reporter = new ExtentSparkReporter(projectPath + "/reports/TestReport.html");
            // Set report name shown in HTML
            reporter.config().setReportName("Automation Exercise Test Report");
            // Set document title shown in browser tab
            reporter.config().setDocumentTitle("Test Report");
            // Initialize ExtentReports and attach reporter
            extent = new ExtentReports();
            extent.attachReporter(reporter);

            // Set system info shown in report
            extent.setSystemInfo("Application", "Automation Exercise");
            extent.setSystemInfo("Browser", "Chrome");
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Tester", "Your Name");
        }
        return extent;
}



}
