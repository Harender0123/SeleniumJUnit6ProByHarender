package org.harender.driver;

import org.harender.config.ConfigReader;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import java.time.Duration;

/**
 * Manages browser creation and cleanup safely using ThreadLocal.
 * ThreadLocal ensures each test thread gets its own isolated browser instance.
 */
public class DriverFactory {
    private static final ThreadLocal<WebDriver> driverThread = new ThreadLocal<>();

    public static void initDriver() {
        String browser = ConfigReader.get("browser").toLowerCase();
        boolean headless = ConfigReader.getBoolean("headless");

        WebDriver driver = switch (browser) {
            case "firefox" -> {
                FirefoxOptions options = new FirefoxOptions();
                // EAGER stops waiting for slow images/ads once the main HTML page is ready
                options.setPageLoadStrategy(PageLoadStrategy.EAGER);
                if (headless) options.addArguments("-headless");
                yield new FirefoxDriver(options);
            }
            case "edge" -> {
                EdgeOptions options = new EdgeOptions();
                // EAGER stops waiting for slow images/ads once the main HTML page is ready
                options.setPageLoadStrategy(PageLoadStrategy.EAGER);
                if (headless) options.addArguments("--headless=new");
                options.addArguments("--start-maximized");
                yield new EdgeDriver(options);
            }
            default -> {
                ChromeOptions options = new ChromeOptions();
                // EAGER makes Selenium proceed as soon as HTML is parsed, avoiding renderer timeouts
                options.setPageLoadStrategy(PageLoadStrategy.EAGER);
                if (headless) options.addArguments("--headless=new");
                // Opens browser in full screen so elements are clearly visible
                options.addArguments("--start-maximized");
                // Blocks browser notification popups that could block clicks
                options.addArguments("--disable-notifications");
                // Prevents graphics card rendering glitches/hangs on Windows machines
                options.addArguments("--disable-gpu");
                // Disables Chrome sandbox restriction to improve stability during automation
                options.addArguments("--no-sandbox");
                // Prevents Chrome tab crashes caused by low shared memory
                options.addArguments("--disable-dev-shm-usage");
                yield new ChromeDriver(options);
            }
        };

        // Keep implicit wait 0 because we use smart FluentWait inside ElementActions
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        // Maximum time Selenium waits for a page navigation before throwing a timeout error
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
        driverThread.set(driver);
    }

    public static WebDriver getDriver() {
        return driverThread.get();
    }

    public static void quitDriver() {
        if (driverThread.get() != null) {
            try {
                // Close browser window and end the WebDriver session
                driverThread.get().quit();
            } catch (Exception ignored) {
                // Ignore errors if the browser already crashed or closed
            } finally {
                // Always clear ThreadLocal memory to prevent memory leaks
                driverThread.remove();
            }
        }
    }
}
