# SauceDemo E-Commerce QA Automation Framework

A portfolio-ready **Selenium WebDriver 4 + Java + TestNG + Maven** QA automation framework built with the **Page Object Model (POM)** design pattern for [SauceDemo](https://www.saucedemo.com/).

---

## Highlights

- **Page Object Model (POM):** Clean separation between page locators/actions (`pages/`) and test assertions (`tests/`).
- **Zero `Thread.sleep()`:** Uses `WebDriverWait` + `ExpectedConditions` via `WaitUtils`.
- **Automatic Driver Management:** Uses Selenium 4's built-in **Selenium Manager** (no manual `chromedriver.exe` / `geckodriver.exe` downloads).
- **Cross-Browser & Headless Ready:** Supports `chrome`, `firefox`, and `edge` via `config.properties` or `-Dbrowser` / `-Dheadless` CLI flags.
- **Rich HTML Reporting & Failure Screenshots:** Generates `reports/ExtentReport.html` via Extent Reports 5 and attaches PNG screenshots from `screenshots/` automatically when a test fails.
- **Complete QA Portfolio Docs:** Includes CSV test cases, bug report template, manual testing checklist, test execution summary, and interview preparation notes.

---

## Framework Architecture

```text
E-Commerce-QA-Automation/
├── pom.xml                                        # Dependencies (Selenium 4, TestNG, ExtentReports) & Surefire plugin
├── testng.xml                                     # TestNG suite definition & TestListener registration
├── .gitignore                                     # Excludes target/, IDE files, and generated reports/screenshots
├── README.md                                      # Project guide & execution instructions
├── docs/
│   ├── TestCases.csv                              # Detailed manual/automated test case repository (TC01–TC11)
│   ├── BugReport_Template.csv                     # Defect reporting template with Severity & Priority
│   ├── ManualTestingChecklist.md                  # Exploratory & smoke QA checklist
│   ├── TestExecutionSummary.md                    # Latest verified execution summary
│   └── interview/
│       ├── QA_Interview_Questions.md              # 30 QA, Selenium, Java & TestNG Q&As
│       ├── Project_Explanation.md                 # How to present this project in an interview
│       └── Selenium_Java_Concepts.md              # Java & Selenium concepts mapped to this repo
├── reports/
│   ├── .gitkeep
│   └── ExtentReport.html                          # Generated Extent HTML report after test execution
├── screenshots/
│   └── .gitkeep                                   # PNG screenshots captured automatically on test failure
└── src/test/
    ├── resources/
    │   └── config.properties                      # Base URL, demo credentials, browser, headless & wait timeout
    └── java/com/saucedemo/
        ├── base/
        │   └── BaseTest.java                      # Thread-safe WebDriver setup/teardown & shared login helper
        ├── pages/
        │   ├── BasePage.java                      # Common explicit wait, click, type & card lookup helpers
        │   ├── LoginPage.java                     # Login screen locators & actions
        │   ├── ProductsPage.java                  # Catalog, sorting, add/remove & logout actions
        │   ├── CartPage.java                      # Cart verification & checkout navigation
        │   ├── CheckoutStepOnePage.java           # Customer info form & validation error retrieval
        │   ├── CheckoutStepTwoPage.java           # Order overview & finish action
        │   └── CheckoutCompletePage.java          # Order confirmation verification
        ├── utilities/
        │   ├── ConfigReader.java                  # Loads config.properties with -D CLI override support
        │   ├── WaitUtils.java                     # Reusable WebDriverWait helpers
        │   ├── ScreenshotUtils.java               # Captures PNG failure screenshots
        │   ├── ExtentReportManager.java           # Configures ExtentSparkReporter HTML output
        │   └── TestListener.java                  # Hooks TestNG lifecycle into Extent Reports & screenshots
        └── tests/
            ├── LoginTests.java                    # TC01, TC02, TC03, TC11
            ├── ProductsTests.java                 # TC04, TC05
            ├── CartTests.java                     # TC06, TC07, TC08
            └── CheckoutTests.java                 # TC09, TC10
```

---

## Prerequisites & Installation

1. **Java JDK 17+** (verified on JDK `23.0.2`)
2. **Apache Maven 3.8+** (verified on Maven `3.9.11`)
3. **Browser installed** (Google Chrome `158` verified locally; Edge or Firefox also supported by `BaseTest`)
4. Clone or open the project folder:
   ```bash
   cd E-Commerce-QA-Automation
   ```
   No manual Selenium JAR or ChromeDriver installation is needed—Maven downloads dependencies and Selenium Manager handles the driver binary automatically.

---

## Configuration (`config.properties`)

Default settings live in [`src/test/resources/config.properties`](src/test/resources/config.properties):
- `baseUrl=https://www.saucedemo.com/`
- `username=standard_user`
- `password=secret_sauce`
- `browser=chrome` (`chrome`, `firefox`, or `edge`)
- `headless=false`
- `explicitWaitSeconds=10`

Any property can be overridden from the command line using `-Dkey=value`.

---

## How to Run Tests

### Run full suite (clean build + Chrome)
```bash
mvn clean test
```

### Run in headless Chrome (ideal for CI/CD)
```bash
mvn clean test -Dheadless=true
```

### Run on another browser (Edge or Firefox)
```bash
mvn clean test -Dbrowser=edge
mvn clean test -Dbrowser=firefox -Dheadless=true
```

### Override target URL or run a single test class
```bash
mvn test -DbaseUrl=https://www.saucedemo.com/
mvn test -Dtest=LoginTests
```

---

## Automated Test Coverage

| ID | Class | Test Method | Description |
|----|-------|-------------|-------------|
| TC01 | `LoginTests` | `testSuccessfulLogin` | Valid login redirects to Products page |
| TC02 | `LoginTests` | `testLoginWithIncorrectPassword` | Incorrect password displays mismatch error |
| TC03 | `LoginTests` | `testLoginWithEmptyUsernameAndPassword` | Empty credentials display required username error |
| TC04 | `ProductsTests` | `testVerifyProductsPageAfterLogin` | Verifies `"Products"` title, 6 items, sort dropdown & cart icon |
| TC05 | `ProductsTests` | `testVerifyProductSorting` | Verifies `Price (low to high)` and `Name (Z to A)` sorting |
| TC06 | `CartTests` | `testAddProductToCart` | Adds item to cart and verifies badge count `1` & `Remove` button |
| TC07 | `CartTests` | `testRemoveProductFromCart` | Removes item from cart and verifies badge resets to `0` |
| TC08 | `CartTests` | `testVerifyCartContents` | Verifies two cart items and their prices on `/cart.html` |
| TC09 | `CheckoutTests` | `testCheckoutWithValidInformation` | Completes order and verifies `"Thank you for your order!"` |
| TC10 | `CheckoutTests` | `testCheckoutWithMissingInformation` | Verifies First Name, Last Name & Postal Code validation errors |
| TC11 | `LoginTests` | `testLogoutSuccessfully` | Logs out via sidebar menu and returns to Login page |

---

## Reports & Failure Screenshots

- **Extent HTML Report:** `reports/ExtentReport.html` (open in any browser after execution)
- **TestNG / Surefire Reports:** `target/surefire-reports/testng-results.xml` and `target/surefire-reports/index.html`
- **Failure Screenshots:** Saved automatically in `screenshots/<testName>_<timestamp>.png` and embedded inside `reports/ExtentReport.html` whenever a test fails.
