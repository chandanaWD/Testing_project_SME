package com.smemanager.pages;

import com.smemanager.config.ConfigReader;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage extends BasePage {

    @FindBy(css = "input[type='email']")
    private WebElement emailField;

    @FindBy(css = "input[type='password']")
    private WebElement passwordField;

    @FindBy(css = "button[type='submit']")
    private WebElement loginButton;

    @FindBy(css = ".error-message, .alert-danger, mat-error, [class*=error]")
    private WebElement errorMessage;

    public LoginPage navigateTo() {
        driver.get(ConfigReader.getAppUrl());
        return this;
    }

    public boolean isLoginPageDisplayed() {
        try { return waitForVisibility(emailField).isDisplayed(); }
        catch (Exception e) { return false; }
    }

    public LoginPage enterEmail(String email) {
        clearAndType(emailField, email);
        return this;
    }

    public LoginPage enterPassword(String password) {
        clearAndType(passwordField, password);
        return this;
    }

    public LoginPage loginWith(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        return this;
    }

    public DashboardPage clickLoginButton() {
        waitForClickable(loginButton).click();
        // Netlify is slow â€” wait up to 45s for redirect away from /login
        WebDriverWait loginWait = new WebDriverWait(driver, Duration.ofSeconds(45));
        try {
            loginWait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/login")));
        } catch (Exception e) {
            // Retry once: re-fill original credentials and JS click
            try {
                String savedEmail = ConfigReader.getAppUrl().isEmpty() ? "" : emailField.getAttribute("value");
                clearAndType(emailField, savedEmail.isEmpty() ? "admin@sme.com" : savedEmail);
                clickWithJS(loginButton);
                loginWait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/login")));
            } catch (Exception ignored) {}
        }
        // Extra settle time for Angular to finish rendering dashboard
        try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
        return new DashboardPage();
    }

    public LoginPage clickLoginButtonExpectingError() {
        waitForClickable(loginButton).click();
        return this;
    }

    public DashboardPage loginSuccessfully(String email, String password) {
        loginWith(email, password);
        return clickLoginButton();
    }

    public String getErrorMessage() {
        try {
            Thread.sleep(1000);
            String src = driver.getPageSource();
            if (src.contains("Invalid credentials")) return "Invalid credentials";
            if (src.contains("Invalid"))             return "Invalid login";
            if (src.contains("incorrect"))           return "Incorrect credentials";
            if (src.contains("wrong"))               return "Wrong password";
            if (src.contains("Unauthorized"))        return "Unauthorized";
            try { waitForVisibility(errorMessage); return errorMessage.getText(); }
            catch (Exception ignored) {}
        } catch (Exception e) { /* fall through */ }
        return "";
    }

    public boolean isErrorMessageDisplayed() {
        try {
            Thread.sleep(2000);
            String src = driver.getPageSource();
            return src.contains("Invalid") || src.contains("incorrect") || src.contains("wrong")
                   || src.contains("credentials") || isElementDisplayed(errorMessage);
        } catch (Exception e) { return false; }
    }
    public boolean isEmailFieldEmpty()        { return emailField.getAttribute("value").isEmpty(); }
}