package com.smemanager.hooks;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.smemanager.driver.DriverManager;
import com.smemanager.utils.ExtentReportManager;
import com.smemanager.utils.ScreenshotUtils;
import io.cucumber.java.*;

public class Hooks {

    @BeforeAll
    public static void globalSetup() {
        ExtentReportManager.getExtentReports();
    }

    @Before
    public void setUp(Scenario scenario) {
        DriverManager.initDriver();
        ExtentTest test = ExtentReportManager.getExtentReports().createTest(scenario.getName());
        scenario.getSourceTagNames().forEach(tag -> test.assignCategory(tag.replace("@", "")));
        ExtentReportManager.setTest(test);
        test.log(Status.INFO, "Starting: " + scenario.getName());
    }

    @After
    public void tearDown(Scenario scenario) {
        ExtentTest test = ExtentReportManager.getTest();
        if (scenario.isFailed()) {
            String path = ScreenshotUtils.captureScreenshot(scenario.getName());
            test.fail("FAILED: " + scenario.getName());
            if (!path.isEmpty()) test.addScreenCaptureFromPath("../../" + path, "Failure Screenshot");
        } else {
            test.pass("PASSED: " + scenario.getName());
        }
        DriverManager.quitDriver();
    }

    @AfterAll
    public static void globalTearDown() {
        ExtentReportManager.flushReports();
    }
}