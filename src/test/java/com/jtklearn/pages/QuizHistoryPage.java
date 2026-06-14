package com.jtklearn.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * Page Object for JTKLearn Quiz History Page.
 * URL: /riwayat-quiz (React SPA route for student)
 * Displays table with columns: No | Nama Kursus | Jumlah Kuis | Jumlah Kuis Dikerjakan | Aksi
 */
public class QuizHistoryPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private static final String QUIZ_HISTORY_URL = "https://polban-space.cloudias79.com/jtk-learn/riwayat-quiz";

    private static final By PAGE_HEADING = By.xpath("//h3[contains(@class, 'courses-title') and contains(text(), 'Riwayat Kuis')]");
    private static final By TABLE_ROWS = By.cssSelector("table.custom-quiz-table tbody tr");
    private static final By LIHAT_DETAIL_BUTTON = By.xpath("//button[contains(text(), 'Lihat Detail')]");

    public QuizHistoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /**
     * Navigate to the Quiz History page.
     */
    public void navigateTo() {
        driver.get(QUIZ_HISTORY_URL);
    }

    /**
     * Check if the Quiz History page is displayed.
     * @return true if the page heading "Riwayat Hasil Kuis" is visible
     */
    public boolean isDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(PAGE_HEADING));
            return driver.findElement(PAGE_HEADING).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Click the "Lihat Detail" button for a specific course by name.
     * @param courseName the name of the course to view details for
     */
    public void clickLihatDetailForCourse(String courseName) {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//tr[contains(., '" + courseName + "')]//button[contains(text(), 'Lihat Detail')]")
        ));
        button.click();
    }

    /**
     * Get the data from the first row of the quiz history table.
     * @return list of cell text values from the first row
     */
    public List<String> getFirstRowData() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(TABLE_ROWS));
            List<WebElement> rows = driver.findElements(TABLE_ROWS);
            if (rows.isEmpty()) {
                return new ArrayList<>();
            }
            WebElement firstRow = rows.get(0);
            List<WebElement> cells = firstRow.findElements(By.tagName("td"));
            List<String> rowData = new ArrayList<>();
            for (WebElement cell : cells) {
                rowData.add(cell.getText().trim());
            }
            return rowData;
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
