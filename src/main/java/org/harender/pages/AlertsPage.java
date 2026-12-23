package org.harender.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AlertsPage extends BasePage {
    private final By jsPromptBtn = By.cssSelector("button[onclick='jsPrompt()']");
    private final By resultText = By.id("result");

    public AlertsPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open JS Prompt, enter '{text}', and click OK")
    public String handleJsPrompt(String text) {
        actions.click(jsPromptBtn);
        Alert alert = driver.switchTo().alert();
        alert.sendKeys(text);
        alert.accept();
        return actions.getText(resultText);
    }
}
