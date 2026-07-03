package com.smemanager.stepdefs;

import com.smemanager.pages.DashboardPage;
import com.smemanager.pages.LoginPage;
import com.smemanager.pages.SMEListPage;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class DashboardSteps {

    private DashboardPage dashboardPage;
    private LoginPage loginPage;
    private SMEListPage smeListPage;

    @Given("I am logged in as {string} with password {string}")
    public void iAmLoggedIn(String email, String password) {
        loginPage = new LoginPage();
        dashboardPage = loginPage.navigateTo().loginSuccessfully(email, password);
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Should be on dashboard");
    }

    @Then("the dashboard should load successfully")
    public void theDashboardShouldLoadSuccessfully() {
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard should be visible");
    }

    @Then("I should see the statistics section with SME data")
    public void iShouldSeeStatisticsSection() {
        Assert.assertTrue(dashboardPage.areStatCardsDisplayed(), "Stat cards should be visible");
    }

    @Then("the navigation menu should be accessible")
    public void theNavigationMenuShouldBeAccessible() {
        Assert.assertTrue(dashboardPage.isNavigationBarDisplayed(), "Nav bar should be visible");
        Assert.assertTrue(dashboardPage.getNavLinksCount() > 0, "Nav should have links");
    }

    @When("I click on the SME list menu item")
    public void iClickOnSMEListMenuItem() {
        smeListPage = dashboardPage.navigateToSMEList();
    }

    @Then("I should be navigated to the SME list page")
    public void iShouldBeNavigatedToSMEListPage() {
        Assert.assertTrue(smeListPage.isSMEListPageDisplayed(), "SME List page should be displayed");
    }

    @When("I click the logout button")
    public void iClickLogoutButton() {
        loginPage = dashboardPage.logout();
    }

    @Then("I should be redirected to the login page")
    public void iShouldBeRedirectedToLoginPage() {
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Should redirect to login after logout");
    }
}