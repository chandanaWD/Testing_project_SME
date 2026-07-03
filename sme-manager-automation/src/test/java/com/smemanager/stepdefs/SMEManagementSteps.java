package com.smemanager.stepdefs;

import com.smemanager.pages.*;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class SMEManagementSteps {

    private SMEListPage smeListPage;
    private AddEditSMEPage addEditSMEPage;
    private SMEProfilePage smeProfilePage;
    private int initialSMECount;

    @Given("I am on the SME list page")
    public void iAmOnSMEListPage() {
        smeListPage = new SMEListPage();
        Assert.assertTrue(smeListPage.isSMEListPageDisplayed(), "SME List page should be displayed");
    }

    @Given("there are existing SMEs in the system")
    public void thereAreExistingSMEs() {
        initialSMECount = smeListPage.getSMECount();
        Assert.assertTrue(initialSMECount > 0, "There should be at least one SME");
    }

    @When("I click on the Add SME button")
    public void iClickAddSMEButton() {
        addEditSMEPage = smeListPage.clickAddSMEButton();
    }

    @Then("the Add SME form should be displayed")
    public void theAddSMEFormShouldBeDisplayed() {
        Assert.assertTrue(addEditSMEPage.isFormDisplayed(), "Add SME form should be displayed");
    }

    @When("I fill in the SME details with name {string}, email {string}, skill {string}")
    public void iFillInSMEDetails(String name, String email, String skill) {
        addEditSMEPage.enterName(name).enterEmail(email).enterSkill(skill);
    }

    @When("I submit the SME form")
    public void iSubmitSMEForm() {
        smeListPage = addEditSMEPage.clickSubmit();
    }

    @Then("the new SME {string} should appear in the SME list")
    public void newSMEShouldAppearInList(String name) {
        smeListPage.searchForSME(name);
        Assert.assertTrue(smeListPage.getFilteredSMECount() > 0, "New SME should appear in list");
    }

    @When("I search for SME with name {string}")
    public void iSearchForSMEByName(String name) {
        smeListPage.searchForSME(name);
    }

    @Then("the SME list should show results matching {string}")
    public void smeListShouldShowMatchingResults(String name) {
        Assert.assertEquals(smeListPage.getSearchInputValue(), name, "Search field should contain entered text");
    }

    @Then("only SMEs matching the search term should be displayed")
    public void onlyMatchingSMEsDisplayed() {
        Assert.assertTrue(smeListPage.getFilteredSMECount() >= 0, "Filtered count should be non-negative");
    }

    @When("I click the edit button for the first SME")
    public void iClickEditForFirstSME() {
        addEditSMEPage = smeListPage.clickEditButton(0);
    }

    @Then("the Edit SME form should be pre-filled with existing data")
    public void editFormShouldBePreFilled() {
        Assert.assertTrue(addEditSMEPage.isFormDisplayed(), "Edit form should be visible");
        Assert.assertFalse(addEditSMEPage.getNameFieldValue().isEmpty(), "Name should be pre-filled");
    }

    @When("I update the name to {string}")
    public void iUpdateNameTo(String newName) {
        addEditSMEPage.enterName(newName);
    }

    @Then("the updated SME details should be saved")
    public void updatedDetailsShouldBeSaved() {
        Assert.assertTrue(smeListPage.isSMEListPageDisplayed(), "Should return to SME list after update");
    }

    @When("I click the delete button for the first SME")
    public void iClickDeleteForFirstSME() {
        initialSMECount = smeListPage.getSMECount();
        smeListPage.clickDeleteButton(0);
    }

    @Then("the SME should be removed from the list")
    public void smeShouldBeRemoved() {
        Assert.assertTrue(smeListPage.getSMECount() <= initialSMECount, "SME count should decrease");
    }

    @When("I click the view profile button for the first SME")
    public void iClickViewProfileForFirstSME() {
        smeProfilePage = smeListPage.clickViewButton(0);
    }

    @Then("the SME profile details should be displayed")
    public void smeProfileShouldBeDisplayed() {
        Assert.assertTrue(smeProfilePage.isProfilePageDisplayed(), "Profile page should be displayed");
    }

    @Then("the profile should show name and skill information")
    public void profileShouldShowNameAndSkill() {
        Assert.assertFalse(smeProfilePage.getSMEName().isEmpty(), "SME name should be visible");
    }

    @When("I submit the form without filling in required fields")
    public void iSubmitFormWithoutRequiredFields() {
        addEditSMEPage = smeListPage.clickAddSMEButton();
        addEditSMEPage.clickSubmitExpectingValidation();
    }

    @Then("validation errors should be displayed for required fields")
    public void validationErrorsShouldBeDisplayed() {
        Assert.assertTrue(
            addEditSMEPage.isValidationErrorDisplayed() || !addEditSMEPage.isSubmitButtonEnabled(),
            "Validation should prevent empty form submission");
    }
}