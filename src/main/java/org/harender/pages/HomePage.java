package org.harender.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Home page navigation hub for https://herokuapp.com
 */
public class HomePage extends BasePage {
    private final By loginLink = By.cssSelector("a[href='/login']");
    private final By dynamicLoadingLink = By.cssSelector("a[href='/dynamic_loading']");
    private final By jsAlertsLink = By.cssSelector("a[href='/javascript_alerts']");
    private final By dropdownLink = By.cssSelector("a[href='/dropdown']");
    private final By checkboxesLink = By.cssSelector("a[href='/checkboxes']");
    private final By uploadLink = By.cssSelector("a[href='/upload']");
    private final By windowsLink = By.cssSelector("a[href='/windows']");
    private final By nestedFramesLink = By.cssSelector("a[href='/nested_frames']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public LoginPage goToLoginPage() {
        actions.click(loginLink);
        return new LoginPage(driver);
    }

    public DynamicLoadingPage goToDynamicLoadingPage() {
        actions.click(dynamicLoadingLink);
        return new DynamicLoadingPage(driver);
    }

    public AlertsPage goToAlertsPage() {
        actions.click(jsAlertsLink);
        return new AlertsPage(driver);
    }

    public ControlsPage goToDropdownPage() {
        actions.click(dropdownLink);
        return new ControlsPage(driver);
    }

    public ControlsPage goToCheckboxesPage() {
        actions.click(checkboxesLink);
        return new ControlsPage(driver);
    }

    public FileUploadPage goToFileUploadPage() {
        actions.click(uploadLink);
        return new FileUploadPage(driver);
    }

    public WindowsPage goToWindowsPage() {
        actions.click(windowsLink);
        return new WindowsPage(driver);
    }

    public FramesPage goToNestedFramesPage() {
        actions.click(nestedFramesLink);
        return new FramesPage(driver);
    }
}
