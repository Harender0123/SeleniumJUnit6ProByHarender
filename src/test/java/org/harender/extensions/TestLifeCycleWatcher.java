package org.harender.extensions;

import io.qameta.allure.Attachment;
import org.harender.driver.DriverFactory;
import org.harender.utils.ScreenshotUtils;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;
import org.openqa.selenium.WebDriver;

/**
 * JUnit 6 Extension that watches every test result.
 * Captures visual verification screenshots on BOTH Pass and Fail for Allure Report.
 */
public class TestLifeCycleWatcher implements TestWatcher {

    @Override
    public void testSuccessful(ExtensionContext context) {
        WebDriver driver = DriverFactory.getDriver();
        if (driver != null) {
            try {
                // Capture final verified screen on PASS and embed in Allure Report
                byte[] screenshot = ScreenshotUtils.captureBytes(driver);
                attachPassScreenshot(context.getDisplayName(), screenshot);
            } catch (Exception e) {
                System.err.println("Could not capture pass screenshot: " + e.getMessage());
            }
        }
        // Note: Keep quitDriver() here if using @BeforeEach per test;
        // Remove quitDriver() below ONLY if you switched BaseTest to @BeforeAll/@AfterAll
        DriverFactory.quitDriver();
    }

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        WebDriver driver = DriverFactory.getDriver();
        if (driver != null) {
            try {
                // Capture failure screen on FAIL, embed in Allure, and save PNG in target/screenshots
                byte[] screenshot = ScreenshotUtils.captureBytes(driver);
                attachFailScreenshot(context.getDisplayName(), screenshot);
                ScreenshotUtils.savePng(driver, context.getDisplayName());
            } catch (Exception e) {
                System.err.println("Could not capture failure screenshot: " + e.getMessage());
            }
        }
        // Keep quitDriver() here if using @BeforeEach; remove if using @BeforeAll/@AfterAll
        DriverFactory.quitDriver();
    }

    // Embeds the PASS screenshot inside Allure Report's tearDown / test body
    @Attachment(value = "PASSED Screen - {testName}", type = "image/png")
    public byte[] attachPassScreenshot(String testName, byte[] screenshot) {
        return screenshot;
    }

    // Embeds the FAILURE screenshot inside Allure Report
    @Attachment(value = "FAILED Screen - {testName}", type = "image/png")
    public byte[] attachFailScreenshot(String testName, byte[] screenshot) {
        return screenshot;
    }

    @Override
    public void testAborted(ExtensionContext context, Throwable cause) {
        DriverFactory.quitDriver();
    }
}
