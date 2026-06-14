package com.jtklearn.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object for JTKLearn Quiz History Page.
 * URL: https://polban-space.cloudias79.com/jtk-learn/riwayat-quiz
 * Displays a list of quiz results with "Lihat Detail" buttons.
 */
public class QuizHistoryPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Verified URL for quiz history page
    private static final String QUIZ_HISTORY_URL = "https://polban-space.cloudias79.com/jtk-learn/riwayat-quiz";

    // Locator verified via browser inspect — navbar link to navigate to quiz history
    @FindBy(xpath = "//a[contains(@class, 'nav-link') and text()='Riwayat Kuis']")
    private WebElement quizHistoryNavLink;

    // Locator verified via browser inspect — all "Lihat Detail" buttons
    @FindBy(css = "button.result-button")
    private List<WebElement> lihatDetailButtons;

    public QuizHistoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(driver, this);
    }

    /**
     * Navigate to the Quiz History page via direct URL.
     */
    public void navigateTo() {
        driver.get(QUIZ_HISTORY_URL);
    }

    /**
     * Navigate to the Quiz History page by clicking the navbar link.
     */
    public void navigateViaNavbar() {
        wait.until(ExpectedConditions.elementToBeClickable(quizHistoryNavLink));
        quizHistoryNavLink.click();
    }

    /**
     * Check if the Quiz History page is displayed.
     * @return true if at least one "Lihat Detail" button is visible or we're on the right URL
     */
    public boolean isDisplayed() {
        try {
            wait.until(ExpectedConditions.urlContains("riwayat-quiz"));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Click the "Lihat Detail" button for a specific course by name.
     * The React DOM renders course rows where the course name text
     * is followed by a button.result-button with text "Lihat Detail".
     * @param courseName the name of the course to view details for
     */
    public void clickLihatDetailForCourse(String courseName) {
        // Find the container/row that contains the course name,
        // then locate the "Lihat Detail" button within or near it
        WebElement detailButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//tr[contains(., '" + courseName + "')]//button[contains(@class, 'result-button')]")
        ));
        detailButton.click();
    }

    /**
     * Click the first "Lihat Detail" button on the page.
     * Useful when there's only one course or for simple test scenarios.
     */
    public void clickFirstLihatDetail() {
        wait.until(ExpectedConditions.elementToBeClickable(lihatDetailButtons.get(0)));
        lihatDetailButtons.get(0).click();
    }

    /**
     * Get the current URL.
     * @return the current URL
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
