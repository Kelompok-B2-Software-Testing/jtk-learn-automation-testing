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

    @Then("Sistem menampilkan pesan notifikasi {string}")
    public void systemDisplaysLoginFailedNotification(String expectedMessage) {
        String actualMessage = loginPage.getErrorMessage();
        Assert.assertNotNull("Error message should be displayed", actualMessage);
        Assert.assertFalse("Error message should not be empty", actualMessage.isEmpty());
        Assert.assertTrue("Expected error message to contain: " + expectedMessage + ", but got: " + actualMessage,
                actualMessage.contains(expectedMessage));
    }

    @And("User tetap berada di halaman login")
    public void userRemainsOnLoginPage() {
        Assert.assertTrue("User should remain on the login page",
                loginPage.isLoginPageDisplayed());
    }
}
