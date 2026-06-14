package com.jtklearn.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object for JTKLearn Quiz History Detail Page.
 * URL pattern: https://polban-space.cloudias79.com/jtk-learn/history-quiz/{courseId}
 * Displays the detailed quiz results for a specific course.
 *
 * Page structure:
 * - h3 = page heading ("Riwayat Hasil Kuis")
 * - h5 = card titles containing "CourseName: QuizName" (e.g. "Cara berkokok yang benar: Pemahaman Dasar")
 * - button.detail-course-button = "Detail" button on each card
 */
public class QuizHistoryDetailPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // h3 is the page heading ("Riwayat Hasil Kuis"), NOT the course name
    @FindBy(css = "h3")
    private WebElement pageHeading;

    // h5 elements contain "CourseName: QuizName" per card
    @FindBy(css = "h5")
    private List<WebElement> cardTitles;

    public QuizHistoryDetailPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(driver, this);
    }

    /**
     * Check if the Quiz History Detail page is displayed.
     * Verifies the URL contains "history-quiz".
     * @return true if the detail page is displayed
     */
    public boolean isDisplayed() {
        try {
            wait.until(ExpectedConditions.urlContains("history-quiz"));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get the course name from the first card title (h5).
     * The h5 text format is "CourseName: QuizName".
     * This method extracts the CourseName part before the colon.
     * @return the course name text
     */
    public String getCourseName() {
        wait.until(ExpectedConditions.visibilityOf(cardTitles.get(0)));
        String fullTitle = cardTitles.get(0).getText();
        // h5 format is "CourseName: QuizName", extract just the course name
        if (fullTitle.contains(":")) {
            return fullTitle.substring(0, fullTitle.indexOf(":")).trim();
        }
        return fullTitle.trim();
    }

    /**
     * Get the full card title text (CourseName: QuizName).
     * @return the full title
     */
    public String getFullCardTitle() {
        wait.until(ExpectedConditions.visibilityOf(cardTitles.get(0)));
        return cardTitles.get(0).getText();
    }

    /**
     * Get the page heading text (should be "Riwayat Hasil Kuis").
     * @return the page heading
     */
    public String getPageTitle() {
        wait.until(ExpectedConditions.visibilityOf(pageHeading));
        return pageHeading.getText();
    }

    /**
     * Get the current URL.
     * @return the current URL
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
