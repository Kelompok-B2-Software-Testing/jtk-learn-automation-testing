package com.jtklearn.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

/**
 * Cucumber Hooks for test setup and teardown.
 * Manages WebDriver lifecycle and credential loading.
 *
 * Credential loading priority:
 * 1. OS environment variables (JTKLEARN_USERNAME, JTKLEARN_PASSWORD)
 * 2. Fallback: read from .env file in project root
 */
public class Hooks {

    private static WebDriver driver;

    private static String USERNAME;
    private static String PASSWORD;

    // Static initializer: load credentials once at class load time
    static {
        USERNAME = System.getenv("JTKLEARN_USERNAME");
        PASSWORD = System.getenv("JTKLEARN_PASSWORD");

        // Fallback: if env vars are not set, try reading from .env file
        if (USERNAME == null || USERNAME.isBlank() || PASSWORD == null || PASSWORD.isBlank()) {
            Map<String, String> envFile = loadEnvFile(".env");
            if (USERNAME == null || USERNAME.isBlank()) {
                USERNAME = envFile.getOrDefault("JTKLEARN_USERNAME", "");
            }
            if (PASSWORD == null || PASSWORD.isBlank()) {
                PASSWORD = envFile.getOrDefault("JTKLEARN_PASSWORD", "");
            }
        }
    }

    /**
     * Read a .env file and return key-value pairs.
     * Supports lines in the format KEY=VALUE.
     * Lines starting with # are treated as comments and ignored.
     *
     * @param filePath path to the .env file
     * @return map of key-value pairs
     */
    private static Map<String, String> loadEnvFile(String filePath) {
        Map<String, String> envMap = new HashMap<>();
        File envFile = new File(filePath);

        if (!envFile.exists()) {
            System.err.println("[Hooks] .env file not found at: " + envFile.getAbsolutePath());
            return envMap;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(envFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                // Skip empty lines and comments
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }
                int eqIndex = line.indexOf('=');
                if (eqIndex > 0) {
                    String key = line.substring(0, eqIndex).trim();
                    String value = line.substring(eqIndex + 1).trim();
                    // Remove surrounding quotes if present
                    if (value.length() >= 2 &&
                        ((value.startsWith("\"") && value.endsWith("\"")) ||
                         (value.startsWith("'") && value.endsWith("'")))) {
                        value = value.substring(1, value.length() - 1);
                    }
                    envMap.put(key, value);
                }
            }
            System.out.println("[Hooks] Loaded credentials from .env file");
        } catch (IOException e) {
            System.err.println("[Hooks] Failed to read .env file: " + e.getMessage());
        }

        return envMap;
    }

    /**
     * Get the JTKLearn username.
     * @return the username
     */
    public static String getUsername() {
        return USERNAME;
    }

    /**
     * Get the JTKLearn password.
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
     * Validates credentials and initializes ChromeDriver.
     */
    @Before
    public void setUp() {
        // Validate credentials
        if (USERNAME == null || USERNAME.isBlank() || PASSWORD == null || PASSWORD.isBlank()) {
            throw new IllegalStateException(
                    "Credentials JTKLEARN_USERNAME / JTKLEARN_PASSWORD are not set. " +
                    "Please either:\n" +
                    "  1. Set environment variables, OR\n" +
                    "  2. Copy .env.example to .env and fill in your credentials.\n" +
                    "See README.md for detailed instructions."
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
