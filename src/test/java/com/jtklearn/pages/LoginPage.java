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
 * Note: JTKLearn is a React SPA (create-react-app), NOT Moodle.
 */
public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private static final String LOGIN_URL = "https://polban-space.cloudias79.com/jtk-learn";

    // Locator verified via browser inspect — input field for email
    @FindBy(css = "input[placeholder='Masukkan email']")
    private WebElement usernameField;

    // Locator verified via browser inspect — input field for password
    // Note: placeholder uses "Masukan" (tanpa 's'), bukan "Masukkan"
    @FindBy(css = "input[placeholder='Masukan kata sandi']")
    private WebElement passwordField;

    // Locator verified via browser inspect — tombol "Masuk"
    @FindBy(css = "button.btn-danger")
    private WebElement loginButton;

    // Locator verified via browser inspect — SweetAlert2 error popup container
    @FindBy(css = "div.swal2-popup")
    private WebElement errorPopup;

    // Locator verified via browser inspect — SweetAlert2 error message text
    @FindBy(css = "div.swal2-html-container")
    private WebElement errorMessage;

    // Locator verified via browser inspect — SweetAlert2 "Tutup" close button
    @FindBy(css = "button.swal2-confirm")
    private WebElement errorCloseButton;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(driver, this);
    }

    /**
     * Navigate to the JTKLearn login page.
     * Waits for React SPA to fully render before proceeding.
     */
    public void navigateTo() {
        driver.get(LOGIN_URL);
        // Wait for React SPA to finish rendering
        wait.until(driver1 -> ((org.openqa.selenium.JavascriptExecutor) driver1)
                .executeScript("return document.readyState").equals("complete"));
        // Then wait for the login form to be visible
        wait.until(ExpectedConditions.presenceOfElementLocated(
                org.openqa.selenium.By.cssSelector("input[placeholder='Masukkan email']")));
    }

    /**
     * Enter username/email into the email field.
     * @param username the email to enter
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
     * Click the login button ("Masuk").
     */
    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        loginButton.click();
    }

    /**
     * Get the error message displayed on login failure (SweetAlert2 popup).
     * @return the error message text
     */
    public String getErrorMessage() {
        wait.until(ExpectedConditions.visibilityOf(errorPopup));
        return errorMessage.getText();
    }

    /**
     * Close the error popup by clicking "Tutup" button.
     */
    public void closeErrorPopup() {
        wait.until(ExpectedConditions.elementToBeClickable(errorCloseButton));
        errorCloseButton.click();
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

    /**
     * Check if an error popup is currently displayed.
     * @return true if the SweetAlert2 error popup is visible
     */
    public boolean isErrorPopupDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(errorPopup));
            return errorPopup.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
