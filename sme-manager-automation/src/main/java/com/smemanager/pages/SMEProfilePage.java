package com.smemanager.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

public class SMEProfilePage extends BasePage {

    @FindBy(css = ".sme-name, h1.name, h2.name, [class*=profile-name]")
    private WebElement smeName;

    @FindBy(css = ".sme-email, [class*=email], p.email")
    private WebElement smeEmail;

    @FindBy(css = ".skill-badge, mat-chip, [class*=skill]")
    private List<WebElement> smeSkills;

    @FindBy(css = ".availability-status, [class*=availability]")
    private WebElement availabilityStatus;

    @FindBy(css = ".profile-card, .sme-profile, [class*=profile]")
    private WebElement profileCard;

    @FindBy(css = ".back-btn, button.back, a.back")
    private WebElement backButton;

    public boolean isProfilePageDisplayed() {
        try {
            Thread.sleep(2000);
            String url = driver.getCurrentUrl();
            // Profile page URL patterns
            if (url.contains("/profile") || url.contains("/sme/") || url.contains("/detail")) return true;
            // Page source fallback
            String src = driver.getPageSource();
            return src.contains("Skills") || src.contains("Experience") || src.contains("Department")
                   || src.contains("Teams") || isElementDisplayed(profileCard);
        } catch (Exception e) { return false; }
    }

    public String getSMEName() {
        try { waitForVisibility(smeName); return smeName.getText(); }
        catch (Exception e) { return driver.getTitle(); }
    }
    public String getSMEEmail(){
        try { waitForVisibility(smeEmail); return smeEmail.getText(); }
        catch (Exception e) { return ""; }
    }
    public int getSkillCount() { return smeSkills.size(); }

    public boolean hasSkill(String skill) {
        return smeSkills.stream().anyMatch(e -> e.getText().toLowerCase().contains(skill.toLowerCase()));
    }

    public String getAvailabilityStatus() {
        try { waitForVisibility(availabilityStatus); return availabilityStatus.getText(); }
        catch (Exception e) { return ""; }
    }

    public SMEListPage clickBack() {
        waitForClickable(backButton).click();
        return new SMEListPage();
    }
}