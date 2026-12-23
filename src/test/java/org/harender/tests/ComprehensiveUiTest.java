package org.harender.tests;

import io.qameta.allure.*;
import org.harender.base.BaseTest;
import org.harender.pages.HomePage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

@Epic("Web UI Scenarios")
@Feature("Dynamic Waits, Alerts, Controls, Windows, Frames & Upload")
public class ComprehensiveUiTest extends BaseTest {

    @Test
    @Tag("regression")
    @DisplayName("1. Verify Dynamic Loading waits for hidden element")
    void testDynamicLoading() {
        String text = new HomePage(driver).goToDynamicLoadingPage().loadHiddenElement();
        assertEquals("Hello World!", text);
    }

    @Test
    @Tag("smoke")
    @DisplayName("2. Verify JavaScript Prompt Alert input and accept")
    void testJsPromptAlert() {
        String result = new HomePage(driver).goToAlertsPage().handleJsPrompt("Harender QA");
        assertEquals("You entered: Harender QA", result);
    }

    @Test
    @Tag("regression")
    @DisplayName("3. Verify Dropdown selection")
    void testDropdown() {
        String selected = new HomePage(driver).goToDropdownPage().selectDropdownOption("Option 2");
        assertEquals("Option 2", selected);
    }

    @Test
    @Tag("regression")
    @DisplayName("4. Verify Checkbox toggle")
    void testCheckbox() {
        boolean checked = new HomePage(driver).goToCheckboxesPage().toggleFirstCheckbox();
        assertTrue(checked);
    }

    @Test
    @Tag("regression")
    @DisplayName("5. Verify File Upload functionality")
    void testFileUpload() throws Exception {
        // Creates a temporary text file dynamically so test works on any machine
        Path tempFile = Files.createTempFile("sample_upload_", ".txt");
        Files.writeString(tempFile, "Selenium JUnit 6 Automation Test File");

        String uploadedFileName = new HomePage(driver)
                .goToFileUploadPage()
                .uploadDocument(tempFile.toAbsolutePath().toString());

        assertEquals(tempFile.getFileName().toString(), uploadedFileName);
    }

    @Test
    @Tag("regression")
    @DisplayName("6. Verify Multiple Browser Windows switching")
    void testMultipleWindows() {
        String newWindowText = new HomePage(driver).goToWindowsPage().openNewTabAndGetHeading();
        assertEquals("New Window", newWindowText);
    }

    @Test
    @Tag("regression")
    @DisplayName("7. Verify Nested Iframes switching")
    void testNestedFrames() {
        String middleText = new HomePage(driver).goToNestedFramesPage().getMiddleFrameText();
        assertEquals("MIDDLE", middleText);
    }
}
