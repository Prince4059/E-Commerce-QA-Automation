# QA Automation Interview Questions & Answers (30 Q&A)

Beginner-to-intermediate questions focused on **Manual QA, Selenium WebDriver 4, Java, TestNG, Maven, and Page Object Model**.

---

### 1. What is the Page Object Model (POM), and why did you use it?
POM is a design pattern where each web page is represented by a dedicated Java class containing its element locators and user actions. It keeps test scripts clean, avoids duplicate locators, and makes maintenance easy when UI selectors change.

### 2. Why should assertions stay in Test classes instead of Page Object classes?
Page Objects represent *how* to interact with a page, while Test classes define *what* business rule is being verified. Keeping assertions in tests lets the same Page Object method be reused for both positive and negative test cases.

### 3. How does Selenium 4 manage browser drivers without manual `chromedriver.exe` setup?
Selenium 4 includes **Selenium Manager**, which automatically detects the installed browser version, downloads the matching driver binary if missing, and caches it locally.

### 4. What is the difference between Implicit Wait and Explicit Wait?
- **Implicit Wait** tells WebDriver to poll the DOM globally for a fixed time whenever `findElement` is called.
- **Explicit Wait** (`WebDriverWait` + `ExpectedConditions`) waits for a specific condition (such as visibility or clickability) on a targeted element. Mixing both can cause unpredictable wait delays, so this framework uses only Explicit Waits.

### 5. Why should you avoid `Thread.sleep()` in test automation?
`Thread.sleep()` pauses execution for a hardcoded duration regardless of whether the page is ready, slowing down suites and causing flakiness on slower networks. Explicit waits continue as soon as the condition is met.

### 6. What does `By.id` vs `By.cssSelector` vs `By.xpath` mean? Which is preferred?
- `By.id` is fastest and most reliable when IDs are unique and static.
- `By.cssSelector` is clean and fast for class, attribute (`[data-test='error']`), and structural selectors.
- `By.xpath` is useful for complex hierarchy or text-based lookups, though slightly more verbose.

### 7. Why did you use `data-test` and dynamic card lookups in your framework?
In `ProductsPage` and `CartPage`, items are located by matching the visible product name inside `.inventory_item` / `.cart_item` cards instead of hardcoding index positions. This prevents tests from breaking when product sorting changes.

### 8. What is `ThreadLocal<WebDriver>` and why use it in `BaseTest`?
`ThreadLocal` stores a separate `WebDriver` instance per execution thread. Even when tests run sequentially today, it keeps the framework thread-safe and ready for parallel execution in TestNG without browser sessions interfering with each other.

### 9. Explain the difference between `driver.close()` and `driver.quit()`.
`driver.close()` closes only the currently focused browser tab/window, whereas `driver.quit()` closes all windows opened by that session and terminates the WebDriver background process cleanly.

### 10. How do `@BeforeMethod` and `@AfterMethod` ensure test independence?
Each `@Test` gets a brand-new browser instance (`@BeforeMethod`) and tears it down afterwards (`@AfterMethod(alwaysRun = true)`). No cookies, cart items, or login sessions leak from one test to another.

### 11. Why did you add `alwaysRun = true` to `@BeforeMethod` and `@AfterMethod`?
`alwaysRun = true` ensures setup and teardown still execute even if TestNG filters tests by groups or a test fails mid-execution, preventing orphaned browser processes.

### 12. How does `TestListener` capture screenshots automatically on failure?
`TestListener` implements TestNG's `ITestListener`. When `onTestFailure(ITestResult result)` fires, it retrieves the current `BaseTest` instance's `WebDriver`, casts it to `TakesScreenshot`, saves a PNG in `screenshots/`, and attaches it to Extent Reports.

### 13. What is the difference between `Assert` (Hard Assert) and `SoftAssert` in TestNG?
- **Hard `Assert`** stops the current test method immediately if the assertion fails.
- **`SoftAssert`** records all assertion failures and waits until `assertAll()` is called at the end. Hard assertions are used here when subsequent steps depend on the previous step (e.g., landing on the Products page).

### 14. How do you handle dropdowns in Selenium WebDriver?
Using `org.openqa.selenium.support.ui.Select` on `<select>` elements—for example `new Select(dropdown).selectByVisibleText("Price (low to high)")` in `ProductsPage`.

### 15. How do you verify sorting on an e-commerce page?
Extract the displayed product prices (or names) into a `List<Double>` (or `List<String>`), copy it into a second list, sort the copy using `Collections.sort()` (or `Collections.reverseOrder()`), and assert `Assert.assertEquals(actual, expected)`.

### 16. What happens if `driver.findElements()` finds no matching element vs `driver.findElement()`?
`findElement()` throws `NoSuchElementException`, whereas `findElements()` returns an empty `List` (`size() == 0`). This is useful for checking optional elements like the shopping cart badge when the cart is empty.

### 17. What is `testng.xml` and why do we use it with Maven?
`testng.xml` defines the test suite, test classes to run, and listeners (`TestListener`). Maven's Surefire plugin reads `testng.xml` to execute the entire suite consistently via `mvn test`.

### 18. How do you pass environment values like browser or headless mode from the command line?
Using Maven `-D` system properties (e.g., `mvn test -Dbrowser=edge -Dheadless=true`). `ConfigReader` checks `System.getProperty(key)` first and falls back to `config.properties`.

### 19. What is headless browser testing and when is it useful?
Headless mode runs Chrome/Firefox/Edge without rendering a visible UI window (`--headless=new` in Chrome). It is faster and ideal for CI/CD servers like GitHub Actions or Jenkins that have no display.

### 20. What is Maven Surefire Plugin?
`maven-surefire-plugin` runs unit/functional tests (TestNG or JUnit) during Maven's `test` lifecycle phase and generates XML/HTML test summaries in `target/surefire-reports/`.

### 21. Why did you create a `BasePage` class?
`BasePage` holds common `WebDriver` and `WaitUtils` references plus reusable methods (`click`, `type`, `getText`, `isDisplayed`, `findCardByProductName`), eliminating duplicated boilerplate across all 6 page classes.

### 22. What is Extent Reports?
Extent Reports is a reporting library (`ExtentSparkReporter`) that generates a modern, filterable HTML dashboard showing test categories, step logs, timestamps, environment details, and embedded failure screenshots.

### 23. What is the difference between Smoke Testing and Regression Testing?
- **Smoke Testing** verifies core critical flows (e.g., login and checkout) after a new build to ensure the app is stable enough for deeper testing.
- **Regression Testing** runs the broader test suite to verify existing functionality did not break after code changes.

### 24. What is the difference between Severity and Priority in a Bug Report?
- **Severity** measures technical/business impact on the system (e.g., crash or payment failure = Critical).
- **Priority** measures how urgently the team must fix it (e.g., P1 = fix immediately). A typo on the homepage logo has Low Severity but could have High Priority.

### 25. What is a `StaleElementReferenceException` and how do you avoid it?
It occurs when a `WebElement` reference was found before the DOM refreshed or re-rendered (common in React apps). Storing `By` locators and re-locating via explicit waits instead of caching stale `WebElement` instances prevents it.

### 26. How do you handle browser popups like Chrome's "Save password" or password leak alerts during automation?
Configure `ChromeOptions` with `--incognito` and experimental preferences disabling `credentials_enable_service`, `profile.password_manager_enabled`, and `profile.password_manager_leak_detection`.

### 27. What is the difference between Verification and Validation?
- **Verification** checks whether we are building the product right (reviews, static checks).
- **Validation** checks whether we built the right product by executing tests against the running application.

### 28. Why do we ignore `target/`, `reports/*.html`, and `screenshots/*.png` in `.gitignore`?
Generated build outputs and local run artifacts change on every run and bloat Git history. Tracking source code, `pom.xml`, `testng.xml`, `.gitkeep` folders, and documentation keeps the repository clean.

### 29. How would you integrate this Maven project into CI/CD (e.g., GitHub Actions)?
Configure a GitHub Actions workflow with Java JDK, Maven, and Chrome installed, run `mvn clean test -Dheadless=true`, and upload `reports/ExtentReport.html` and `screenshots/` as workflow artifacts.

### 30. If a test fails in CI, how do you distinguish a real application bug from a flaky automation script?
Inspect the Extent Report stack trace and attached failure screenshot:
- If the UI actually shows wrong behavior or an unexpected error, it is an **application bug**.
- If the failure is due to a changed locator or missing wait before the page rendered, it is a **framework/script issue**.
