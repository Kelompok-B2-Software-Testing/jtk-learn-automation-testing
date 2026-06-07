package com.jtklearn.steps.ais;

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
 * Step definitions for Login Positive test cases.
 * Implements steps from login_positive.feature.
 * Author: Ais
 */
public class LoginPositiveSteps {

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

    @When("User memasukkan username dan password yang valid")
    public void userEntersValidCredentials() {
        loginPage.enterUsername(Hooks.getUsername());
        loginPage.enterPassword(Hooks.getPassword());
    }

    @And("User mengklik tombol Login")
    public void userClicksLoginButton() {
        loginPage.clickLoginButton();
    }

    @Then("User berhasil diarahkan ke halaman Dashboard")
    public void userIsRedirectedToDashboard() {
        dashboardPage = new DashboardPage(driver);
        Assert.assertTrue("Dashboard page should be displayed after successful login",
                dashboardPage.isDisplayed());
    }

    @And("User dapat melihat navigasi dashboard")
    public void userCanSeeDashboardNavigation() {
        Assert.assertTrue("Dashboard navigation should be visible",
                dashboardPage.isDisplayed());
    }
}
