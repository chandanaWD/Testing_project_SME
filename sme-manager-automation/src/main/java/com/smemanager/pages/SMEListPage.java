package com.smemanager.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;

public class SMEListPage extends BasePage {

    @FindBy(xpath = "//*[contains(text(),'SME Database')]")
    private WebElement pageTitle;

    @FindBy(xpath = "//input[contains(@placeholder,'Type and press Enter') or contains(@placeholder,'Search') or contains(@placeholder,'search')]")
    private WebElement searchInput;

    @FindBy(xpath = "//button[.//span[contains(text(),'Add New SME')] or contains(.,'Add New SME')]")
    private WebElement addSMEButton;

    @FindBy(css = "table tbody tr, mat-row")
    private List<WebElement> smeRows;

    @FindBy(xpath = "//button[.//mat-icon[text()='edit']]")
    private List<WebElement> editButtons;

    @FindBy(xpath = "//button[.//mat-icon[text()='delete']]")
    private List<WebElement> deleteButtons;

    @FindBy(xpath = "//button[.//mat-icon[normalize-space()='open_in_new'] or .//mat-icon[normalize-space()='person'] or .//mat-icon[normalize-space()='info'] or .//mat-icon[normalize-space()='remove_red_eye']]")
    private List<WebElement> viewButtons;

    @FindBy(xpath = "//*[contains(@class,'error') or contains(@class,'no-data') or contains(@class,'empty')]")
    private WebElement noDataMessage;

    public boolean isSMEListPageDisplayed() {
        try {
            Thread.sleep(3000);
            String url = driver.getCurrentUrl();
            if (url.contains("sme-database") || url.contains("smes")) return true;
            // Single page source check (not in a polling loop — safe)
            String src = driver.getPageSource();
            return src.contains("SME Database") || src.contains("Add New SME") || src.contains("sme-database");
        } catch (Exception e) { return false; }
    }
    public int getSMECount()          { return smeRows.size(); }
    public int getFilteredSMECount()  { return smeRows.size(); }
    public boolean isNoDataMessageDisplayed() { return isElementDisplayed(noDataMessage); }
    public boolean isAddButtonDisplayed()     { return isElementDisplayed(addSMEButton); }

    public String getSearchInputValue() {
        try { return searchInput.getAttribute("value"); } catch (Exception e) { return ""; }
    }

    public SMEListPage searchForSME(String name) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//input[contains(@placeholder,'Type and press Enter') or contains(@placeholder,'Search') or contains(@placeholder,'search')]")));
        el.clear();
        el.sendKeys(name);
        el.sendKeys(Keys.ENTER);
        return this;
    }

    public AddEditSMEPage clickAddSMEButton() {
        WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath("//button[.//span[contains(text(),'Add New SME')] or contains(.,'Add New SME')]")));
        clickWithJS(btn);
        return new AddEditSMEPage();
    }

    public AddEditSMEPage clickEditButton(int idx) {
        WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath("(//button[.//mat-icon[text()='edit']])[" + (idx + 1) + "]")));
        clickWithJS(btn);
        return new AddEditSMEPage();
    }

    public SMEListPage clickDeleteButton(int idx) {
        WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath("(//button[.//mat-icon[text()='delete']])[" + (idx + 1) + "]")));
        clickWithJS(btn);
        // Handle confirmation dialog if present
        try {
            Thread.sleep(1000);
            WebElement confirmBtn = driver.findElement(By.xpath(
                "//button[contains(.,'Confirm') or contains(.,'Yes') or contains(.,'Delete') or contains(.,'OK')]"));
            clickWithJS(confirmBtn);
        } catch (Exception ignored) {}
        try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
        return this;
    }

    public SMEProfilePage clickViewButton(int idx) {
        // Try multiple icon names the app might use for "view profile"
        String[] iconNames = {"open_in_new", "person", "info", "remove_red_eye", "arrow_forward", "visibility", "chevron_right", "navigate_next", "launch"};
        for (String icon : iconNames) {
            try {
                WebElement btn = driver.findElement(By.xpath(
                    "(//button[.//mat-icon[normalize-space()='" + icon + "']])[" + (idx + 1) + "]"));
                clickWithJS(btn);
                try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
                return new SMEProfilePage();
            } catch (Exception ignored) {}
        }
        // Fallback: click the name/row link in the table to open profile
        try {
            WebElement rowLink = driver.findElement(By.xpath(
                "(//table//tbody//tr//td[1]//a | //mat-row//mat-cell[1]//a)[" + (idx + 1) + "]"));
            clickWithJS(rowLink);
            try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
        } catch (Exception e) {
            System.out.println("[SMEListPage] Could not find view button with any known icon. idx=" + idx);
        }
        return new SMEProfilePage();
    }
}