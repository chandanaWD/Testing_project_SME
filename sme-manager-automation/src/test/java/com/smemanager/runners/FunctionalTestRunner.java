package com.smemanager.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.smemanager.stepdefs", "com.smemanager.hooks"},
        tags = "@functional",
        plugin = {
                "pretty",
                "html:test-output/cucumber-reports/functional-report.html",
                "json:test-output/cucumber-reports/functional-report.json",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        monochrome = true
)
public class FunctionalTestRunner extends AbstractTestNGCucumberTests {
    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() { return super.scenarios(); }
}