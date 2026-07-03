package com.smemanager.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.smemanager.stepdefs", "com.smemanager.hooks"},
        tags = "@sanity",
        plugin = {
                "pretty",
                "html:test-output/cucumber-reports/sanity-report.html",
                "json:test-output/cucumber-reports/sanity-report.json",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        monochrome = true
)
public class SanityTestRunner extends AbstractTestNGCucumberTests {
    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() { return super.scenarios(); }
}