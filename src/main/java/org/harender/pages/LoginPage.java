package org.harender.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private final By usernameInput = By.id("username");
    private final By passwordInput = By.id("password");
    private final By submitButton = By.cssSelector("button[type='submit']");
    private final By flashMessage = By.id("flash");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Submit login form with username: {username}")
    public void login(String username, String password) {
        actions.type(usernameInput, username);
        actions.type(passwordInput, password);
        actions.click(submitButton);
    }

    public String getFlashText() {
        return actions.getText(flashMessage);
    }
}
