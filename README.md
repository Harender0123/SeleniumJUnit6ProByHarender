# 🚀 Selenium + JUnit 6 Automation Framework (Java 25)

A production-ready, modular **Page Object Model (POM)** UI test automation framework built using **Java 25 LTS**, **Selenium WebDriver 4.55**, **JUnit 6.1.3**, **Apache POI 6.0**, and **Allure Report 3.2**.

Automated against **[The Internet (Herokuapp)](https://the-internet.herokuapp.com/)** covering authentication, data-driven testing, dynamic synchronization, alerts, frames, file uploads, and multi-window handling.

---

## 🛠️ Tech Stack & Versions
| Component | Technology / Version | Purpose |
| :--- | :--- | :--- |
| **Language** | Java 25 (LTS) | Core programming language |
| **Test Engine** | JUnit 6.1.3 (`junit-jupiter`) | Test execution, `@ParameterizedTest`, `TestWatcher`, & assertions |
| **Browser Automation** | Selenium WebDriver 4.55.0 | Web UI interaction with built-in Selenium Manager |
| **Data-Driven Testing** | Apache POI 6.0.1 (`poi-ooxml`) | Reading test datasets dynamically from `.xlsx` Excel sheets |
| **Reporting** | Allure Report 3.2.0 + Maven Surefire | Interactive HTML reports with `@Step` logs & Pass/Fail screenshots |
| **Build Tool** | Apache Maven | Dependency management and CLI execution |

---

## ✨ Key Framework Features
* **Resilient Element Wrapper (`ElementActions`):** Uses `FluentWait` with custom polling, smooth auto-scroll to center, automatic retry on `StaleElementReferenceException`, and JavaScript click fallback to eliminate flaky failures.
* **Thread-Safe Driver Management (`DriverFactory`):** Uses `ThreadLocal<WebDriver>` with `PageLoadStrategy.EAGER` and stability flags across Chrome, Firefox, and Edge.
* **Auto-Refresh Navigation (`BaseTest`):** Automatically retries page loads if the target server responds slowly on cold start.
* **Visual Verification Reporting (`TestLifecycleWatcher`):** Custom JUnit 6 `TestWatcher` extension that captures and embeds screenshots into Allure Report on **both Passed and Failed** tests, plus saves failure PNGs locally.
* **Excel Data-Driven Suite (`ExcelUtils`):** Reads test rows via JUnit 6 `@MethodSource` and auto-generates sample test data if missing.

---

## 📁 Project Structure
```text
SeleniumJUnit6ProByHarender/
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   ├── java/org/harender/
    │   │   ├── config/          # ConfigReader for config.properties
    │   │   ├── driver/          # ThreadLocal DriverFactory
    │   │   ├── pages/           # Page Object Model classes (Home, Login, Alerts, Frames, etc.)
    │   │   └── utils/           # ElementActions, ExcelUtils, ScreenshotUtils
    │   └── resources/
    │       └── config.properties
    └── test/
        ├── java/org/harender/
        │   ├── base/            # BaseTest lifecycle & auto-refresh setup
        │   ├── extensions/      # JUnit 6 TestLifecycleWatcher (Allure screenshots)
        │   └── tests/           # LoginExcelTest & ComprehensiveUiTest
        └── resources/
            ├── allure.properties
            ├── junit-platform.properties
            └── testdata/
                └── LoginData.xlsx
