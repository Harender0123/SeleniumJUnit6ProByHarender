package org.harender.utils;

import org.harender.config.ConfigReader;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Captures screenshots as raw bytes (for Allure report) and saves PNG files locally.
 */
public class ScreenshotUtils {

    public static byte[] captureBytes(WebDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    public static String savePng(WebDriver driver, String testName) {
        try {
            String folderPath = ConfigReader.get("screenshotFolder");
            Files.createDirectories(Paths.get(folderPath));

            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String safeName = testName.replaceAll("[^a-zA-Z0-9_-]", "_");
            Path destination = Paths.get(folderPath, safeName + "_" + timestamp + ".png");

            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(srcFile.toPath(), destination);
            return destination.toString();
        } catch (Exception e) {
            System.err.println("Failed to save screenshot file: " + e.getMessage());
            return null;
        }
    }
}
