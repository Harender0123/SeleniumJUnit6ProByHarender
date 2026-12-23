package org.harender.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FramesPage extends BasePage {
    private final By bodyTag = By.tagName("body");

    public FramesPage(WebDriver driver) {
        super(driver);
    }

    @Step("Switch into nested frame (top -> middle) and read text")
    public String getMiddleFrameText() {
        driver.switchTo().frame("frame-top");
        driver.switchTo().frame("frame-middle");
        String text = actions.getText(bodyTag);
        driver.switchTo().defaultContent();
        return text;
    }
}
