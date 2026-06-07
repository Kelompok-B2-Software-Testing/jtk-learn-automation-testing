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
 * Displays a list/table of quiz results with "Lihat Detail" buttons.
 */
public class QuizHistoryPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // TODO: verify actual URL/navigation path to quiz history page
    private static final String QUIZ_HISTORY_URL = "https://polban-space.cloudias79.com/jtk-learn/grade/report/overview/index.php";

    // TODO: replace with actual locator from browser inspect
    @FindBy(css = "h2")
    private WebElement pageHeading;

    // TODO: replace with actual locator from browser inspect
    @FindBy(css = "table.generaltable tbody tr")
    private List<WebElement> quizHistoryRows;

    // TODO: replace with actual locator from browser inspect
    @FindBy(xpath = "//a[contains(text(), 'Lihat Detail') or contains(text(), 'View')]")
    private List<WebElement> lihatDetailButtons;

    public QuizHistoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /**
     * Navigate to the Quiz History page.
     */
    public void navigateTo() {
        // TODO: verify actual URL/navigation path to quiz history page
        driver.get(QUIZ_HISTORY_URL);
    }

    /**
     * Check if the Quiz History page is displayed.
     * @return true if the page heading is visible
     */
    public boolean isDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(pageHeading));
            return pageHeading.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Click the "Lihat Detail" button for a specific course by name.
     * @param courseName the name of the course to view details for
     */
    public void clickLihatDetailForCourse(String courseName) {
        // TODO: replace with actual locator from browser inspect
        // Find the row containing the course name and click its "Lihat Detail" link
        WebElement courseRow = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//tr[contains(., '" + courseName + "')]//a[contains(text(), 'Lihat Detail') or contains(text(), 'View')]")
        ));
        wait.until(ExpectedConditions.elementToBeClickable(courseRow));
        courseRow.click();
    }
}
