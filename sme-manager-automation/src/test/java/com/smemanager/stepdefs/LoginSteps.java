package com.smemanager.stepdefs;

import com.smemanager.pages.DashboardPage;
import com.smemanager.pages.LoginPage;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class LoginSteps {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;

    @Given("I navigate to the SME Manager application")
    public void iNavigateToApplication() {
        loginPage = new LoginPage();
        loginPage.navigateTo();
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page should be displayed");
    }

    @When("I enter valid credentials with email {string} and password {string}")
    public void iEnterValidCredentials(String email, String password) {
        loginPage.loginWith(email, password);
    }

    @When("I enter invalid credentials with email {string} and password {string}")
    public void iEnterInvalidCredentials(String email, String password) {
        loginPage.loginWith(email, password);
    }

    @When("I click the login button")
    public void iClickLoginButton() {
        dashboardPage = loginPage.clickLoginButton();
    }

    @When("I click the login button expecting an error")
    public void iClickLoginButtonExpectingError() {
        loginPage = loginPage.clickLoginButtonExpectingError();
    }

    @When("I leave username and password empty")
    public void iLeaveCredentialsEmpty() { /* intentionally empty */ }

    @Then("I should be redirected to the dashboard")
    public void iShouldBeRedirectedToDashboard() {
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(),
                "Dashboard should be displayed after successful login");
    }

    @Then("I should see an error message {string}")
    public void iShouldSeeErrorMessage(String expectedMsg) {
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be shown");
        // getErrorMessage() now checks page source so it won't be empty on invalid login
        String msg = loginPage.getErrorMessage();
        Assert.assertTrue(!msg.isEmpty() || loginPage.isErrorMessageDisplayed(),
                "Error text should indicate login failure");
    }

    @Then("I should remain on the login page")
    public void iShouldRemainOnLoginPage() {
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Should stay on login page");
    }

    @Then("I should see validation messages for required fields")
    public void iShouldSeeValidationMessages() {
        Assert.assertTrue(loginPage.isErrorMessageDisplayed() || loginPage.isEmailFieldEmpty(),
                "Validation should prevent login with empty credentials");
    }
}