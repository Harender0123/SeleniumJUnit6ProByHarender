package org.harender.utils;

import io.qameta.allure.Step;
import org.harender.config.ConfigReader;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import java.time.Duration;

/**
 * Reusable wrapper around Selenium WebElement actions.
 * Handles dynamic loading, stale elements, and blocked clicks automatically.
 */
public class ElementActions {
    private final WebDriver driver;
    private final FluentWait<WebDriver> wait;

    public ElementActions(WebDriver driver) {
        this.driver = driver;
        this.wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(ConfigReader.getInt("explicitWaitSeconds")))
                .pollingEvery(Duration.ofMillis(ConfigReader.getInt("pollingMillis")))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class);
    }

    @Step("Click element: {locator}")
    public void click(By locator) {
        for (int attempt = 1; attempt <= 2; attempt++) {
            try {
                WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
                scrollToCenter(element);
                element.click();
                return;
            } catch (ElementClickInterceptedException e) {
                // Fallback to JavaScript click if an overlay blocks normal click
                WebElement element = driver.findElement(locator);
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
                return;
            } catch (StaleElementReferenceException e) {
                if (attempt == 2) throw e;
            }
        }
    }

    @Step("Type '{text}' into element: {locator}")
    public void type(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        scrollToCenter(element);
        element.clear();
        element.sendKeys(text);
    }

    @Step("Upload file '{absoluteFilePath}' into: {locator}")
    public void uploadFile(By locator, String absoluteFilePath) {
        // File inputs can sometimes be hidden, so we wait for presence rather than visibility
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        element.sendKeys(absoluteFilePath);
    }

    @Step("Read visible text from: {locator}")
    public String getText(By locator) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        scrollToCenter(element);
        return element.getText().trim();
    }

    @Step("Select option '{visibleText}' in dropdown: {locator}")
    public void selectDropdownByText(By locator, String visibleText) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        new Select(element).selectByVisibleText(visibleText);
    }

    public boolean isSelected(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isSelected();
    }

    public void scrollToCenter(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", element);
    }
}
