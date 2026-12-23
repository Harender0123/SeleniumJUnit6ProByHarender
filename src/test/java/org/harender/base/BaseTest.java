package org.harender.base;

import org.harender.config.ConfigReader;
import org.harender.driver.DriverFactory;
import org.harender.extensions.TestLifeCycleWatcher;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Base class inherited by all test classes.
 * Launches the browser and ensures the target website loads reliably before each test.
 */
@ExtendWith(TestLifeCycleWatcher.class)
public abstract class BaseTest {
    protected WebDriver driver;

    @BeforeEach
    public void setUp() {
        // Launch fresh browser window before each test
        DriverFactory.initDriver();
        driver = DriverFactory.getDriver();
        // Open base URL with automatic refresh retry (up to 3 times) if server is slow
        openUrlWithAutoRefresh(ConfigReader.get("baseUrl"), 3);
    }

    private void openUrlWithAutoRefresh(String url, int maxRetries) {
        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            try {
                // Navigate to the website URL
                driver.get(url);
                // Confirm the page actually loaded by waiting up to 15s for the main <h1> heading
                new WebDriverWait(driver, Duration.ofSeconds(15))
                        .until(ExpectedConditions.presenceOfElementLocated(By.tagName("h1")));
                return;
            } catch (Exception e) {
                // If page hangs on a blank screen, log the retry and refresh on next loop
                System.out.println("Website load timed out (Attempt " + attempt + "/" + maxRetries + "). Retrying...");
                if (attempt == maxRetries) {
                    throw new RuntimeException("Website failed to load after " + maxRetries + " attempts: " + url, e);
                }
            }
        }
    }
}
