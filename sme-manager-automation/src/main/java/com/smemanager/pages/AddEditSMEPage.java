package com.smemanager.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;

public class AddEditSMEPage extends BasePage {

    // Dialog inputs by position â€” exact pattern from working OldOne code
    @FindBy(xpath = "(//mat-dialog-container//input)[1]")
    private WebElement nameField;

    @FindBy(xpath = "(//mat-dialog-container//input)[2]")
    private WebElement emailField;

    @FindBy(xpath = "(//mat-dialog-container//input)[3]")
    private WebElement departmentField;

    @FindBy(xpath = "(//mat-dialog-container//input)[4]")
    private WebElement experienceField;

    @FindBy(xpath = "(//mat-dialog-container//input)[5]")
    private WebElement teamsIdField;

    @FindBy(xpath = "//button//span[contains(text(),' Save SME Profile ')] | //button[contains(.,'Save SME') or contains(.,'Update')]")
    private WebElement submitButton;

    @FindBy(xpath = "//button[.//span[contains(text(),'Cancel')] or contains(.,'Cancel')]")
    private WebElement cancelButton;

    @FindBy(xpath = "//*[contains(@class,'error') or contains(@class,'invalid') or contains(@class,'mat-mdc-form-field-error')]")
    private List<WebElement> validationErrors;

    public boolean isFormDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("mat-dialog-container")));
            return true;
        } catch (Exception e) { return false; }
    }

    public boolean isValidationErrorDisplayed() { return !validationErrors.isEmpty(); }
    public boolean isSubmitButtonEnabled()       { try { return submitButton.isEnabled(); } catch (Exception e) { return false; } }

    public String getNameFieldValue() {
        try { return nameField.getAttribute("value"); } catch (Exception e) { return ""; }
    }

    public String getValidationErrorText() {
        try { return validationErrors.get(0).getText(); } catch (Exception e) { return ""; }
    }

    private void fillInput(By locator, String value) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        scrollToElement(el);
        el.clear();
        el.sendKeys(value);
    }

    public AddEditSMEPage enterName(String v)       { fillInput(By.xpath("(//mat-dialog-container//input)[1]"), v); return this; }
    public AddEditSMEPage enterEmail(String v)      { fillInput(By.xpath("(//mat-dialog-container//input)[2]"), v); return this; }
    public AddEditSMEPage enterDepartment(String v) { fillInput(By.xpath("(//mat-dialog-container//input)[3]"), v); return this; }
    public AddEditSMEPage enterExperience(String v) { fillInput(By.xpath("(//mat-dialog-container//input)[4]"), v); return this; }

    public AddEditSMEPage enterSkill(String v) {
        try {
            WebElement chip = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//button[contains(@class,'mat-mdc-outlined-button') and contains(.,'" + v + "')] | //button[contains(.,'" + v + "')]")));
            clickWithJS(chip);
        } catch (Exception e) {
            System.out.println("[AddEditSMEPage] Skill chip not found: " + v);
        }
        return this;
    }

    public SMEListPage clickSubmit() {
        WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath("//button//span[contains(text(),' Save SME Profile ')] | //button[contains(.,'Save SME') or contains(.,'Update')]")));
        clickWithJS(btn);
        // Wait for dialog to close and list to reload
        try { Thread.sleep(3000); } catch (InterruptedException ignored) {}
        return new SMEListPage();
    }

    public AddEditSMEPage clickSubmitExpectingValidation() {
        WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath("//button//span[contains(text(),' Save SME Profile ')] | //button[contains(.,'Save SME') or contains(.,'Update')]")));
        clickWithJS(btn);
        return this;
    }

    public SMEListPage clickCancel() {
        WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath("//button[.//span[contains(text(),'Cancel')] or contains(.,'Cancel')]")));
        clickWithJS(btn);
        return new SMEListPage();
    }
}