package com.jtklearn.steps;

import com.jtklearn.hooks.Hooks;
import com.jtklearn.pages.DashboardPage;
import com.jtklearn.pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

/**
 * Shared step definitions used across multiple feature files.
 * Steps defined here are used in Background sections and shared Given steps.
 * This class prevents duplicate step definitions across ais, krisna, and bimo packages.
 */
public class SharedSteps {

    private WebDriver driver;
    private LoginPage loginPage;
    private DashboardPage dashboardPage;

    @Given("User telah membuka browser dan mengakses halaman login JTKLearn")
    public void userAccessesLoginPage() {
        driver = Hooks.getDriver();
        loginPage = new LoginPage(driver);
        loginPage.navigateTo();
        Assert.assertTrue("Login page should be displayed", loginPage.isLoginPageDisplayed());
    }

    @Given("User telah login dengan akun yang valid")
    public void userHasLoggedInWithValidAccount() {
        driver = Hooks.getDriver();
        loginPage = new LoginPage(driver);
        loginPage.navigateTo();
        loginPage.enterUsername(Hooks.getUsername());
        loginPage.enterPassword(Hooks.getPassword());
        loginPage.clickLoginButton();

        // Wait for dashboard to load after login
        try {
            Thread.sleep(2000); // Brief wait for React SPA navigation
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        dashboardPage = new DashboardPage(driver);
        Assert.assertTrue("User should be logged in and on dashboard",
                dashboardPage.isDisplayed());
    }

    @And("User mengklik tombol Login")
    public void userClicksLoginButton() {
        loginPage = new LoginPage(Hooks.getDriver());
        loginPage.clickLoginButton();
    }
}
