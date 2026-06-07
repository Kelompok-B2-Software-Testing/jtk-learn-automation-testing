package com.jtklearn.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for JTKLearn Dashboard Page.
 * This page is displayed after a successful login.
 */
public class DashboardPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private static final String DASHBOARD_URL = "https://polban-space.cloudias79.com/jtk-learn/my/";

    // TODO: replace with actual locator from browser inspect
    @FindBy(css = ".usermenu .login")
    private WebElement profileMenuIcon;

    // TODO: replace with actual locator from browser inspect
    @FindBy(css = "h1.h2")
    private WebElement pageHeading;

    // TODO: replace with actual locator from browser inspect
    @FindBy(css = "nav.navbar")
    private WebElement navbar;

    // TODO: replace with actual locator from browser inspect
    @FindBy(linkText = "Log out")
    private WebElement logoutButton;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /**
     * Check if the Dashboard page is displayed.
     * @return true if the dashboard heading or navbar is visible
     */
    public boolean isDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(navbar));
            return navbar.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Click the profile menu icon to reveal user menu options.
     */
    public void clickProfileMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(profileMenuIcon));
        profileMenuIcon.click();
    }

    /**
     * Click the Logout button from the user menu.
     */
    public void clickLogoutButton() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton));
        logoutButton.click();
    }

    /**
     * Get the page title text.
     * @return the page title
     */
    public String getPageTitle() {
        wait.until(ExpectedConditions.visibilityOf(pageHeading));
        return pageHeading.getText();
    }

    /**
     * Navigate directly to the dashboard URL.
     */
    public void navigateTo() {
        driver.get(DASHBOARD_URL);
    }
}
