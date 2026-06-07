package com.jtklearn.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for JTKLearn Login Page.
 * URL: https://polban-space.cloudias79.com/jtk-learn/
 */
public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private static final String LOGIN_URL = "https://polban-space.cloudias79.com/jtk-learn/login/index.php";

    // TODO: replace with actual locator from browser inspect
    @FindBy(id = "username")
    private WebElement usernameField;

    // TODO: replace with actual locator from browser inspect
    @FindBy(id = "password")
    private WebElement passwordField;

    // TODO: replace with actual locator from browser inspect
    @FindBy(id = "loginbtn")
    private WebElement loginButton;

    // TODO: replace with actual locator from browser inspect
    @FindBy(css = ".loginerrors .alert")
    private WebElement errorMessage;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /**
     * Navigate to the JTKLearn login page.
     */
    public void navigateTo() {
        driver.get(LOGIN_URL);
        wait.until(ExpectedConditions.visibilityOf(usernameField));
    }

    /**
     * Enter username into the username field.
     * @param username the username to enter
     */
    public void enterUsername(String username) {
        wait.until(ExpectedConditions.visibilityOf(usernameField));
        usernameField.clear();
        usernameField.sendKeys(username);
    }

    /**
     * Enter password into the password field.
     * @param password the password to enter
     */
    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOf(passwordField));
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    /**
     * Click the login button.
     */
    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        loginButton.click();
    }

    /**
     * Get the error message displayed on login failure.
     * @return the error message text
     */
    public String getErrorMessage() {
        wait.until(ExpectedConditions.visibilityOf(errorMessage));
        return errorMessage.getText();
    }

    /**
     * Check if the login page is currently displayed.
     * @return true if the login page is displayed
     */
    public boolean isLoginPageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(usernameField));
            return usernameField.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
