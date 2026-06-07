package com.jtklearn.steps.bimo;

import com.jtklearn.hooks.Hooks;
import com.jtklearn.pages.DashboardPage;
import com.jtklearn.pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

/**
 * Step definitions for Logout test cases.
 * Implements steps from logout.feature.
 * Author: Bimo
 */
public class LogoutSteps {

    private WebDriver driver;
    private LoginPage loginPage;
    private DashboardPage dashboardPage;

    @Given("User telah login dengan akun yang valid")
    public void userHasLoggedInWithValidAccount() {
        driver = Hooks.getDriver();
        loginPage = new LoginPage(driver);
        loginPage.navigateTo();
        loginPage.enterUsername(Hooks.getUsername());
        loginPage.enterPassword(Hooks.getPassword());
        loginPage.clickLoginButton();

        dashboardPage = new DashboardPage(driver);
        Assert.assertTrue("User should be logged in and on dashboard",
                dashboardPage.isDisplayed());
    }

    @And("User berada di halaman Dashboard")
    public void userIsOnDashboardPage() {
        Assert.assertTrue("User should be on the dashboard page",
                dashboardPage.isDisplayed());
    }

    @When("User mengklik ikon profil atau menu navigasi di pojok kanan atas")
    public void userClicksProfileIcon() {
        dashboardPage.clickProfileMenu();
    }

    @And("User mengklik tombol {string}")
    public void userClicksButton(String buttonName) {
        if (buttonName.equals("Log out")) {
            dashboardPage.clickLogoutButton();
        }
    }

    @Then("Sesi pengguna berhasil diakhiri")
    public void userSessionIsTerminated() {
        // After logout, the user should be redirected to the login page
        loginPage = new LoginPage(driver);
        Assert.assertTrue("User session should be terminated and login page should be displayed",
                loginPage.isLoginPageDisplayed());
    }

    @And("Sistem menampilkan kembali halaman login JTKLearn")
    public void systemDisplaysLoginPage() {
        Assert.assertTrue("Login page should be displayed after logout",
                loginPage.isLoginPageDisplayed());
    }

    @And("User tidak dapat mengakses halaman dashboard tanpa login ulang")
    public void userCannotAccessDashboardWithoutReLogin() {
        // Navigate directly to dashboard URL and verify redirect to login
        dashboardPage = new DashboardPage(driver);
        dashboardPage.navigateTo();

        loginPage = new LoginPage(driver);
        Assert.assertTrue("User should be redirected to login page when accessing dashboard without login",
                loginPage.isLoginPageDisplayed());
    }
}
