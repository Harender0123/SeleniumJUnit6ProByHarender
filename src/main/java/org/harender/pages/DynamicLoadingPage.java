package org.harender.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DynamicLoadingPage extends BasePage {
    private final By example1Link = By.cssSelector("a[href='/dynamic_loading/1']");
    private final By startBtn = By.cssSelector("#start button");
    private final By finishText = By.cssSelector("#finish h4");

    public DynamicLoadingPage(WebDriver driver) {
        super(driver);
    }

    @Step("Start dynamic loading and wait for hidden text")
    public String loadHiddenElement() {
        actions.click(example1Link);
        actions.click(startBtn);
        return actions.getText(finishText);
    }
}
