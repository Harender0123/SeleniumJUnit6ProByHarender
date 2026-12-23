package org.harender.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SecureAreaPage extends BasePage {
    private final By flashBanner = By.id("flash");
    private final By logoutButton = By.cssSelector("a[href='/logout']");

    public SecureAreaPage(WebDriver driver) {
        super(driver);
    }

    public String getSuccessBanner() {
        return actions.getText(flashBanner);
    }

    @Step("Click Logout button")
    public LoginPage logout() {
        actions.click(logoutButton);
        return new LoginPage(driver);
    }
}
