package com.jtklearn.pages;

import org.openqa.selenium.By;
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
 *
 * Note: JTKLearn is a React SPA. Form fields are rendered dynamically
 * without static IDs. Locators use placeholder text / CSS class instead.
 */
public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private static final String LOGIN_URL = "https://polban-space.cloudias79.com/jtk-learn/login/index.php";

    private static final By EMAIL_FIELD = By.cssSelector("input.form-control[type='email']");
    private static final By PASSWORD_FIELD = By.cssSelector("input.form-control[type='password']");
    private static final By LOGIN_BUTTON = By.cssSelector("button.btn-danger.fw-bold[type='submit']");
    private static final By ERROR_CONTAINER = By.cssSelector(".swal2-popup .swal2-html-container");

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
        wait.until(ExpectedConditions.presenceOfElementLocated(EMAIL_FIELD));
    }

    /**
     * Enter email into the email field.
     * @param username the email to enter
     */
    public void enterUsername(String username) {
        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(EMAIL_FIELD));
        emailField.clear();
        emailField.sendKeys(username);
    }

    /**
     * Enter password into the password field.
     * @param password the password to enter
     */
    public void enterPassword(String password) {
        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(PASSWORD_FIELD));
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    /**
     * Click the login button.
     */
    public void clickLoginButton() {
        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(LOGIN_BUTTON));
        loginButton.click();
    }

    /**
     * Get the error message displayed on login failure (SweetAlert).
     * @return the error message text
     */
    public String getErrorMessage() {
        WebElement errorEl = wait.until(ExpectedConditions.visibilityOfElementLocated(ERROR_CONTAINER));
        return errorEl.getText();
    }

    /**
     * Check if the login page is currently displayed.
     * @return true if the login page is displayed
     */
    public boolean isLoginPageDisplayed() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(EMAIL_FIELD));
            return driver.findElement(EMAIL_FIELD).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
