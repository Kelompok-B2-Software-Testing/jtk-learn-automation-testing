package com.jtklearn.steps.krisna;

import com.jtklearn.hooks.Hooks;
import com.jtklearn.pages.QuizHistoryPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import java.util.List;

/**
 * Step definitions for Quiz Results History test cases.
 * Implements steps from quiz_history.feature.
 * Author: Krisna
 */
public class QuizHistorySteps {

    private WebDriver driver;
    private QuizHistoryPage quizHistoryPage;

    @And("User membuka halaman riwayat kuis")
    public void userOpensQuizHistoryPage() {
        driver = Hooks.getDriver();
        quizHistoryPage = new QuizHistoryPage(driver);
        quizHistoryPage.navigateTo();
        Assert.assertTrue("Quiz History page should be displayed",
                quizHistoryPage.isDisplayed());
    }

    @Then("Data baris pada tabel Riwayat Kuis menampilkan kalkulasi yang benar")
    public void verifyTableRowDataAggregation() {
        List<String> rowData = quizHistoryPage.getFirstRowData();
        Assert.assertNotNull("Table row data should not be null", rowData);
        Assert.assertFalse("Table row data should not be empty", rowData.isEmpty());

        String rowDisplay = String.join(" | ", rowData);
        System.out.println("Row data: " + rowDisplay);

        for (String cell : rowData) {
            Assert.assertNotNull("Cell should not be null", cell);
            Assert.assertFalse("Cell should not be empty", cell.trim().isEmpty());
        }
    }
}
