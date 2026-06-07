package com.jtklearn.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for JTKLearn Quiz History Detail Page.
 * Displays the detailed results for a specific quiz/course.
 */
public class QuizHistoryDetailPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // TODO: replace with actual locator from browser inspect
    @FindBy(css = "h2")
    private WebElement pageHeading;

    // TODO: replace with actual locator from browser inspect
    @FindBy(css = ".course-name, h2")
    private WebElement courseNameLabel;

    public QuizHistoryDetailPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /**
     * Check if the Quiz History Detail page is displayed.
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
     * Get the course name displayed on the detail page.
     * @return the course name text
     */
    public String getCourseName() {
        wait.until(ExpectedConditions.visibilityOf(courseNameLabel));
        return courseNameLabel.getText();
    }

    /**
     * Get the page title text.
     * @return the page title
     */
    public String getPageTitle() {
        wait.until(ExpectedConditions.visibilityOf(pageHeading));
        return pageHeading.getText();
    }
}
