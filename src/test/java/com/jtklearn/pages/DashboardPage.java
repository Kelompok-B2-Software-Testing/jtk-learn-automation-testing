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
 * Page Object for JTKLearn Dashboard Page.
 * URL: https://polban-space.cloudias79.com/jtk-learn/dashboard-pelajar
 * This page is displayed after a successful login.
 */
public class DashboardPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private static final String DASHBOARD_URL = "https://polban-space.cloudias79.com/jtk-learn/dashboard-pelajar";

    // Locator verified via browser inspect — navbar element
    @FindBy(css = "nav.navbar")
    private WebElement navbar;

    // Locator verified via browser inspect — user profile menu link in navbar
    // This is a nav-link containing the user's name, clicking it opens dropdown
    @FindBy(xpath = "//a[contains(@class, 'nav-link') and .//img]")
    private WebElement profileMenuIcon;

    // Locator verified via browser inspect — "Keluar" logout button in dropdown
    @FindBy(xpath = "//button[contains(@class, 'dropdown-button') and text()='Keluar']")
    private WebElement logoutButton;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(driver, this);
    }

    /**
     * Check if the Dashboard page is displayed by verifying the navbar is visible.
     * @return true if the dashboard navbar is visible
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
     * Click the profile menu icon (user name) to reveal the dropdown with logout option.
     */
    public void clickProfileMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(profileMenuIcon));
        profileMenuIcon.click();
    }

    /**
     * Click the "Keluar" (Logout) button from the user dropdown menu.
     */
    public void clickLogoutButton() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton));
        logoutButton.click();
    }

    /**
     * Get the page title from the browser tab.
     * @return the page title
     */
    public String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Navigate directly to the dashboard URL.
     */
    public void navigateTo() {
        driver.get(DASHBOARD_URL);
    }

    /**
     * Get the current URL of the page.
     * @return the current URL
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
