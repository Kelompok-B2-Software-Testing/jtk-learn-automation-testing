package com.jtklearn.steps.bimo;

import com.jtklearn.hooks.Hooks;
import com.jtklearn.pages.DashboardPage;
import com.jtklearn.pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

/**
 * Step definitions for Logout test cases.
 * Implements steps from logout.feature.
 * Author: Bimo
 *
 * Note: Background step "User telah membuka browser dan mengakses halaman login JTKLearn"
 * and "User telah login dengan akun yang valid" are defined in SharedSteps.java
 */
public class LogoutSteps {

    private WebDriver driver;
    private LoginPage loginPage;
    private DashboardPage dashboardPage;

    @And("User berada di halaman Dashboard")
    public void userIsOnDashboardPage() {
        driver = Hooks.getDriver();
        dashboardPage = new DashboardPage(driver);
        Assert.assertTrue("User should be on the dashboard page",
                dashboardPage.isDisplayed());
    }

    @When("User mengklik ikon profil atau menu navigasi di pojok kanan atas")
    public void userClicksProfileIcon() {
        driver = Hooks.getDriver();
        dashboardPage = new DashboardPage(driver);
        dashboardPage.clickProfileMenu();
    }

    @And("User mengklik tombol {string}")
    public void userClicksButton(String buttonName) {
        if (buttonName.equals("Log out") || buttonName.equals("Keluar")) {
            driver = Hooks.getDriver();
            dashboardPage = new DashboardPage(driver);
            dashboardPage.clickLogoutButton();
        }
    }

    @Then("Sesi pengguna berhasil diakhiri")
    public void userSessionIsTerminated() {
        // Wait for React SPA to navigate back to login page after logout
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        driver = Hooks.getDriver();
        loginPage = new LoginPage(driver);
        Assert.assertTrue("User session should be terminated and login page should be displayed",
                loginPage.isLoginPageDisplayed());
    }

    @And("Sistem menampilkan kembali halaman login JTKLearn")
    public void systemDisplaysLoginPage() {
        loginPage = new LoginPage(Hooks.getDriver());
        Assert.assertTrue("Login page should be displayed after logout",
                loginPage.isLoginPageDisplayed());
    }

    @And("User tidak dapat mengakses halaman dashboard tanpa login ulang")
    public void userCannotAccessDashboardWithoutReLogin() {
        // Navigate directly to dashboard URL and verify redirect to login
        driver = Hooks.getDriver();
        dashboardPage = new DashboardPage(driver);
        dashboardPage.navigateTo();

        // Wait for React SPA to redirect
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        loginPage = new LoginPage(driver);
        Assert.assertTrue("User should be redirected to login page when accessing dashboard without login",
                loginPage.isLoginPageDisplayed());
    }
}
