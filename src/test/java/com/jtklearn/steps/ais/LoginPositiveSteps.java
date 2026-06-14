package com.jtklearn.steps.ais;

import com.jtklearn.hooks.Hooks;
import com.jtklearn.pages.DashboardPage;
import com.jtklearn.pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

/**
 * Step definitions for Login Positive test cases.
 * Implements steps from login_positive.feature.
 * Author: Ais
 *
 * Note: Background step "User telah membuka browser dan mengakses halaman login JTKLearn"
 * and shared step "User mengklik tombol Login" are defined in SharedSteps.java
 */
public class LoginPositiveSteps {

    private WebDriver driver;
    private LoginPage loginPage;
    private DashboardPage dashboardPage;

    @When("User memasukkan username dan password yang valid")
    public void userEntersValidCredentials() {
        driver = Hooks.getDriver();
        loginPage = new LoginPage(driver);
        loginPage.enterUsername(Hooks.getUsername());
        loginPage.enterPassword(Hooks.getPassword());
    }

    @Then("User berhasil diarahkan ke halaman Dashboard")
    public void userIsRedirectedToDashboard() {
        // Wait for React SPA navigation after login
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        driver = Hooks.getDriver();
        dashboardPage = new DashboardPage(driver);
        Assert.assertTrue("Dashboard page should be displayed after successful login",
                dashboardPage.isDisplayed());
    }

    @And("User dapat melihat navigasi dashboard")
    public void userCanSeeDashboardNavigation() {
        dashboardPage = new DashboardPage(Hooks.getDriver());
        Assert.assertTrue("Dashboard navigation should be visible",
                dashboardPage.isDisplayed());
    }
}
