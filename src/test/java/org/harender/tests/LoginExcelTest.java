package org.harender.tests;

import io.qameta.allure.*;
import org.harender.base.BaseTest;
import org.harender.pages.HomePage;
import org.harender.pages.LoginPage;
import org.harender.pages.SecureAreaPage;
import org.harender.utils.ExcelUtils;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

@Epic("Authentication")
@Feature("Excel Data-Driven Login")
public class LoginExcelTest extends BaseTest {

    static Stream<Object[]> loginDataProvider() {
        String excelPath = "src/test/resources/testdata/LoginData.xlsx";
        return ExcelUtils.getSheetData(excelPath, "LoginTests").stream();
    }

    @ParameterizedTest(name = "Excel Row [{index}] -> User: {0} | Valid: {3}")
    @MethodSource("loginDataProvider")
    @Tag("smoke")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Verify Login & Logout using Apache POI Excel Data")
    void testLoginFromExcel(String username, String password, String expectedMessage, String isValidStr) {
        boolean isValid = Boolean.parseBoolean(isValidStr);

        LoginPage loginPage = new HomePage(driver).goToLoginPage();
        loginPage.login(username, password);

        if (isValid) {
            SecureAreaPage securePage = new SecureAreaPage(driver);
            assertAll("Validate Secure Area Access",
                    () -> assertTrue(securePage.getSuccessBanner().contains(expectedMessage)),
                    () -> assertTrue(driver.getCurrentUrl().contains("/secure"))
            );
            LoginPage loggedOutPage = securePage.logout();
            assertTrue(loggedOutPage.getFlashText().contains("You logged out of the secure area!"));
        } else {
            assertTrue(loginPage.getFlashText().contains(expectedMessage));
        }
    }
}
