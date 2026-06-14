package com.jtklearn.steps.bimo;

import com.jtklearn.hooks.Hooks;
import com.jtklearn.pages.QuizHistoryDetailPage;
import com.jtklearn.pages.QuizHistoryPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

/**
 * Step definitions for Quiz Results History test cases.
 * Implements steps from quiz_history.feature.
 * Author: Bimo
 *
 * Note: Background step "User telah membuka browser dan mengakses halaman login JTKLearn"
 * and "User telah login dengan akun yang valid" are defined in SharedSteps.java
 */
public class QuizHistorySteps {

    private WebDriver driver;
    private QuizHistoryPage quizHistoryPage;
    private QuizHistoryDetailPage quizHistoryDetailPage;

    @And("User berada di halaman inisialisasi riwayat kuis")
    public void userIsOnQuizHistoryPage() {
        driver = Hooks.getDriver();
        quizHistoryPage = new QuizHistoryPage(driver);
        quizHistoryPage.navigateTo();

        // Wait for React SPA to load quiz history data
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        Assert.assertTrue("Quiz History page should be displayed",
                quizHistoryPage.isDisplayed());
    }

    @When("User mengklik tombol {string} pada baris {string}")
    public void userClicksButtonOnRow(String buttonName, String courseName) {
        driver = Hooks.getDriver();
        quizHistoryPage = new QuizHistoryPage(driver);
        quizHistoryPage.clickLihatDetailForCourse(courseName);
    }

    @Then("Sistem berpindah ke halaman Detail Riwayat Kuis untuk {string}")
    public void systemNavigatesToQuizDetailPage(String courseName) {
        // Wait for React SPA navigation to detail page
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        driver = Hooks.getDriver();
        quizHistoryDetailPage = new QuizHistoryDetailPage(driver);
        Assert.assertTrue("Quiz History Detail page should be displayed",
                quizHistoryDetailPage.isDisplayed());

        String displayedCourseName = quizHistoryDetailPage.getCourseName();
        boolean isMatch = displayedCourseName != null && 
                displayedCourseName.toLowerCase().contains(courseName.toLowerCase());
        Assert.assertTrue("Detail page should display the correct course. Expected: " + courseName + ", Actual: " + displayedCourseName,
                isMatch);
    }
}
