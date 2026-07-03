# SME Manager - Selenium BDD Automation Framework

## Run Tests
```bash
mvn test                                                         # regression (default)
mvn test -DsuiteXmlFile=src/test/resources/testng-smoke.xml
mvn test -Dcucumber.filter.tags="@functional"
```

## Report
After test run, open:  test-output/ExtentReports/ExtentReport.html

## Update credentials
Edit the Background steps in src/test/resources/features/*.feature
with actual login credentials for https://sme-manager.netlify.app/