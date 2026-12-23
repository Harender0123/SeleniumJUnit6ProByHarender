package org.harender.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ControlsPage extends BasePage {
    private final By dropdownSelect = By.id("dropdown");
    private final By firstCheckbox = By.cssSelector("#checkboxes input:nth-of-type(1)");

    public ControlsPage(WebDriver driver) {
        super(driver);
    }

    @Step("Select dropdown option: {optionText}")
    public String selectDropdownOption(String optionText) {
        actions.selectDropdownByText(dropdownSelect, optionText);
        return actions.getText(By.cssSelector("#dropdown option:checked"));
    }

    @Step("Toggle first checkbox")
    public boolean toggleFirstCheckbox() {
        actions.click(firstCheckbox);
        return actions.isSelected(firstCheckbox);
    }
}
