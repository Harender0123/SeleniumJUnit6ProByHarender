package org.harender.pages;

import org.harender.utils.ElementActions;
import org.openqa.selenium.WebDriver;

/**
 * Parent class for all Page Objects. Provides shared WebDriver and ElementActions.
 */
public abstract class BasePage {
    protected final WebDriver driver;
    protected final ElementActions actions;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.actions = new ElementActions(driver);
    }
}
