package com.jtklearn.steps.bimo;

import com.jtklearn.hooks.Hooks;
import com.jtklearn.pages.DashboardPage;
import com.jtklearn.pages.LoginPage;
import com.jtklearn.pages.QuizHistoryDetailPage;
import com.jtklearn.pages.QuizHistoryPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

/**
 * Step definitions for Quiz Results History test cases.
 * Implements steps from quiz_history.feature.
 * Author: Bimo
 */
public class QuizHistorySteps {

    private WebDriver driver;
    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private QuizHistoryPage quizHistoryPage;
    private QuizHistoryDetailPage quizHistoryDetailPage;

    @And("User berada di halaman inisialisasi riwayat kuis")
    public void userIsOnQuizHistoryPage() {
        driver = Hooks.getDriver();
        quizHistoryPage = new QuizHistoryPage(driver);
        quizHistoryPage.navigateTo();
        Assert.assertTrue("Quiz History page should be displayed",
                quizHistoryPage.isDisplayed());
    }

    @When("User mengklik tombol {string} pada baris {string}")
    public void userClicksButtonOnRow(String buttonName, String courseName) {
        quizHistoryPage.clickLihatDetailForCourse(courseName);
    }

    @Then("Sistem berpindah ke halaman Detail Riwayat Kuis untuk {string}")
    public void systemNavigatesToQuizDetailPage(String courseName) {
        quizHistoryDetailPage = new QuizHistoryDetailPage(driver);
        Assert.assertTrue("Quiz History Detail page should be displayed",
                quizHistoryDetailPage.isDisplayed());

        String displayedCourseName = quizHistoryDetailPage.getCourseName();
        Assert.assertTrue("Detail page should display the correct course: " + courseName,
                displayedCourseName.contains(courseName));
    }
}
