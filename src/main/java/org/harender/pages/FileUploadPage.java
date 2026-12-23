package org.harender.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FileUploadPage extends BasePage {
    private final By fileInput = By.id("file-upload");
    private final By uploadBtn = By.id("file-submit");
    private final By uploadedFileHeader = By.id("uploaded-files");

    public FileUploadPage(WebDriver driver) {
        super(driver);
    }

    @Step("Upload file from path: {absolutePath}")
    public String uploadDocument(String absolutePath) {
        actions.uploadFile(fileInput, absolutePath);
        actions.click(uploadBtn);
        return actions.getText(uploadedFileHeader);
    }
}
