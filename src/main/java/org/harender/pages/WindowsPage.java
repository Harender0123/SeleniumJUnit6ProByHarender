package org.harender.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.util.Set;

public class WindowsPage extends BasePage {
    private final By clickHereLink = By.cssSelector("a[href='/windows/new']");
    private final By headingText = By.tagName("h3");

    public WindowsPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open new browser tab and read heading")
    public String openNewTabAndGetHeading() {
        String parentWindow = driver.getWindowHandle();
        actions.click(clickHereLink);

        Set<String> allWindows = driver.getWindowHandles();
        for (String windowHandle : allWindows) {
            if (!windowHandle.equals(parentWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
        String newTabHeading = actions.getText(headingText);
        driver.close();
        driver.switchTo().window(parentWindow);
        return newTabHeading;
    }
}
