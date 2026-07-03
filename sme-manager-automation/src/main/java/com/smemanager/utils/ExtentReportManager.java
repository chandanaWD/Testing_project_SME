package com.smemanager.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.File;

public class ExtentReportManager {

    private static ExtentReports extentReports;
    private static final ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    private ExtentReportManager() {}

    public static synchronized ExtentReports getExtentReports() {
        if (extentReports == null) {
            new File("test-output/ExtentReports/").mkdirs();
            ExtentSparkReporter spark = new ExtentSparkReporter("test-output/ExtentReports/ExtentReport.html");
            spark.config().setTheme(Theme.STANDARD);
            spark.config().setDocumentTitle("SME Manager - Automation Report");
            spark.config().setReportName("SME Manager BDD Test Results");
            extentReports = new ExtentReports();
            extentReports.attachReporter(spark);
            extentReports.setSystemInfo("Application", "SME Manager");
            extentReports.setSystemInfo("URL", "https://sme-manager.netlify.app/");
            extentReports.setSystemInfo("Framework", "Selenium + Cucumber 7 + TestNG");
        }
        return extentReports;
    }

    public static ExtentTest getTest()              { return extentTest.get(); }
    public static void setTest(ExtentTest test)     { extentTest.set(test); }
    public static void flushReports()               { if (extentReports != null) extentReports.flush(); }
}