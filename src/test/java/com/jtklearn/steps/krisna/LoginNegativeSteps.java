package com.jtklearn.steps.krisna;

import com.jtklearn.hooks.Hooks;
import com.jtklearn.pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

/**
 * Step definitions for Login Negative test cases.
 * Implements steps from login_negative.feature.
 * Author: Krisna
 *
 * Note: Background step "User telah membuka browser dan mengakses halaman login JTKLearn"
 * and shared step "User mengklik tombol Login" are defined in SharedSteps.java
 */
public class LoginNegativeSteps {

    private WebDriver driver;
    private LoginPage loginPage;

    @When("User memasukkan username {string} dan password {string}")
    public void userEntersInvalidCredentials(String username, String password) {
        driver = Hooks.getDriver();
        loginPage = new LoginPage(driver);
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @Then("Sistem menampilkan pesan notifikasi login gagal")
    public void systemDisplaysLoginFailedNotification() {
        // Wait for SweetAlert2 popup to appear
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        loginPage = new LoginPage(Hooks.getDriver());
        Assert.assertTrue("Error popup should be displayed",
                loginPage.isErrorPopupDisplayed());

        String errorMessage = loginPage.getErrorMessage();
        Assert.assertNotNull("Error message should be displayed", errorMessage);
        Assert.assertFalse("Error message should not be empty", errorMessage.isEmpty());
    }

    @And("User tetap berada di halaman login")
    public void userRemainsOnLoginPage() {
        // Close the SweetAlert2 popup first
        loginPage = new LoginPage(Hooks.getDriver());
        loginPage.closeErrorPopup();

        // Wait for popup to close
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        Assert.assertTrue("User should remain on the login page",
                loginPage.isLoginPageDisplayed());
    }
}
