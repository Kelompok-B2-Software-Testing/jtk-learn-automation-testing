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
 * This page is displayed after a successful login.
 *
 * Note: JTKLearn is a React SPA. After login, user is redirected
 * to /dashboard-pengajar or /dashboard-pelajar based on role.
 */
public class DashboardPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private static final By NAVBAR = By.cssSelector("nav.navbar");
    private static final By LOGOUT_BUTTON = By.xpath("//button[contains(text(), 'Keluar')]");
    private static final By PROFILE_MENU = By.cssSelector("li.nav-name.dropdown a.nav-link");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /**
     * Check if the Dashboard page is displayed.
     * @return true if the dashboard navbar is visible
     */
    public boolean isDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(NAVBAR));
            return driver.findElement(NAVBAR).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Click the profile menu icon to reveal user menu options.
     */
    public void clickProfileMenu() {
        WebElement profileMenu = wait.until(ExpectedConditions.elementToBeClickable(PROFILE_MENU));
        profileMenu.click();
    }

    /**
     * Click the Logout button from the user menu.
     */
    public void clickLogoutButton() {
        WebElement logoutBtn = wait.until(ExpectedConditions.elementToBeClickable(LOGOUT_BUTTON));
        logoutBtn.click();
    }

    /**
     * Get the page title text.
     * @return the page title
     */
    public String getPageTitle() {
        WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h5.card-title")));
        return heading.getText();
    }

    /**
     * Navigate directly to the dashboard URL.
     */
    public void navigateTo() {
        driver.get("https://polban-space.cloudias79.com/jtk-learn/dashboard-pelajar");
    }
}
