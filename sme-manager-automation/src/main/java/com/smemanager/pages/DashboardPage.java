package com.smemanager.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

public class DashboardPage extends BasePage {

    @FindBy(css = ".navbar, header, nav, mat-toolbar")
    private WebElement navigationBar;

    @FindBy(css = ".stat-card, .summary-card, mat-card, [class*=stat]")
    private List<WebElement> statCards;

    @FindBy(css = "nav a, .nav-link, mat-nav-list a")
    private List<WebElement> navLinks;

    @FindBy(xpath = "//button[contains(.,'Logout') or contains(.,'logout') or contains(.,'Sign Out')] | //a[contains(.,'Logout') or contains(.,'logout')]")
    private WebElement logoutButton;

    // Exact path from OldOne working code
    @FindBy(css = "a[href*='sme-database'], a[href*='smes'], [routerlink*='sme']")
    private WebElement smeListNavLink;

    public boolean isDashboardDisplayed() {
        try {
            // Wait for URL to leave /login AND navbar to appear
            wait.until(d -> !d.getCurrentUrl().contains("/login"));
            waitForVisibility(navigationBar);
            return navigationBar.isDisplayed();
        } catch (Exception e) { return false; }
    }

    public boolean areStatCardsDisplayed()    { return !statCards.isEmpty() && statCards.stream().anyMatch(WebElement::isDisplayed); }
    public boolean isNavigationBarDisplayed() { return isElementDisplayed(navigationBar); }
    public int getNavLinksCount()             { return navLinks.size(); }

    public SMEListPage navigateToSMEList() {
        try {
            // Click nav link to keep Angular router & auth state intact
            scrollToElement(smeListNavLink);
            clickWithJS(smeListNavLink);
        } catch (Exception e) {
            // Fallback to direct URL navigation
            driver.get("https://sme-manager.netlify.app/admin/sme-database");
        }
        try { Thread.sleep(4000); } catch (InterruptedException ignored) {}
        return new SMEListPage();
    }

    public LoginPage logout() {
        waitForClickable(logoutButton).click();
        return new LoginPage();
    }
}