package com.jtklearn.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;

/**
 * Cucumber Hooks for test setup and teardown.
 * Manages WebDriver lifecycle and credential loading from environment variables.
 */
public class Hooks {

    private static WebDriver driver;

    private static final String USERNAME = System.getenv("JTKLEARN_USERNAME");
    private static final String PASSWORD = System.getenv("JTKLEARN_PASSWORD");

    /**
     * Get the JTKLearn username from environment variable.
     * @return the username
     */
    public static String getUsername() {
        return USERNAME;
    }

    /**
     * Get the JTKLearn password from environment variable.
     * @return the password
     */
    public static String getPassword() {
        return PASSWORD;
    }

    /**
     * Get the current WebDriver instance.
     * @return the WebDriver instance
     */
    public static WebDriver getDriver() {
        return driver;
    }

    /**
     * Setup method executed before each scenario.
     * Validates environment variables and initializes ChromeDriver.
     */
    @Before
    public void setUp() {
        // Validate environment variables
        if (USERNAME == null || USERNAME.isBlank() || PASSWORD == null || PASSWORD.isBlank()) {
            throw new IllegalStateException(
                    "Environment variable JTKLEARN_USERNAME / JTKLEARN_PASSWORD is not set. " +
                    "Please copy .env.example to .env and fill in your credentials."
            );
        }

        // Setup ChromeDriver using WebDriverManager
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    /**
     * Teardown method executed after each scenario.
     * Takes a screenshot on failure and quits the driver.
     * @param scenario the current Cucumber scenario
     */
    @After
    public void tearDown(Scenario scenario) {
        if (driver != null) {
            if (scenario.isFailed()) {
                takeScreenshot(scenario);
            }
            driver.quit();
        }
    }

    /**
     * Take a screenshot and save to target/screenshots directory.
     * @param scenario the failed scenario
     */
    private void takeScreenshot(Scenario scenario) {
        try {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

            // Save to target/screenshots directory
            String screenshotDir = "target/screenshots";
            Path dirPath = Paths.get(screenshotDir);
            Files.createDirectories(dirPath);

            String scenarioName = scenario.getName().replaceAll("[^a-zA-Z0-9_-]", "_");
            String filePath = screenshotDir + File.separator + scenarioName + ".png";
            Files.write(Paths.get(filePath), screenshot);

            // Attach screenshot to Cucumber report
            scenario.attach(screenshot, "image/png", scenarioName);
        } catch (IOException e) {
            System.err.println("Failed to save screenshot: " + e.getMessage());
        }
    }
}
