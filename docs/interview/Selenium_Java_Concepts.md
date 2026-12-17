# Selenium & Java Concepts Used in This Framework

A quick revision guide connecting core **Java**, **Selenium WebDriver 4**, and **TestNG** concepts directly to the files in this repository.

---

## 1. Object-Oriented Programming (OOP) in Java

| Concept | Where It Is Used | How It Works |
|---------|------------------|--------------|
| **Inheritance** | `BaseTest` -> `LoginTests`, `ProductsTests`, `CartTests`, `CheckoutTests`; `BasePage` -> all 6 Page classes | Child test classes inherit `getDriver()`, `setUp()`, `tearDown()`, and `loginAsStandardUser()`. Child pages inherit `driver`, `wait`, `click()`, `type()`, `getText()`. |
| **Abstraction** | `abstract class BasePage` | `BasePage` cannot be instantiated directly; it provides a blueprint and shared protected helpers for concrete pages. |
| **Encapsulation** | `private static final By ...` locators in every Page class | Locators are hidden (`private`) inside Page classes; tests interact only through public business methods like `loginAs()` or `addProductToCart()`. |
| **Polymorphism / Interface Implementation** | `TestListener implements ITestListener` | TestNG invokes `onStart`, `onTestStart`, `onTestSuccess`, `onTestFailure`, and `onFinish` polymorphically via the `ITestListener` contract. |

---

## 2. Core Java Features Used

- **`ThreadLocal<T>`** (`BaseTest.java`, `TestListener.java`): Gives each thread its own `WebDriver` and `ExtentTest` instance, preventing race conditions.
- **Generics & Collections (`List<String>`, `List<Double>`, `Map<String, Object>`)**:
  - `ProductsTests` uses `ArrayList` and `Collections.sort()` / `Collections.reverseOrder()` to verify product price and name sorting.
  - `BaseTest` uses `HashMap` to pass Chrome preferences.
- **`Properties` & Try-With-Resources** (`ConfigReader.java`): Safely loads `config.properties` from the classpath and closes the `InputStream` automatically.
- **Modern `switch` Expression** (`BaseTest.java`): Cleanly selects `ChromeDriver`, `FirefoxDriver`, or `EdgeDriver` without fall-through bugs.
- **Pattern Matching `instanceof`** (`TestListener.java`): `if (testInstance instanceof BaseTest baseTest)` cleanly retrieves `getDriver()` without redundant casting.
- **Java NIO (`Path`, `Paths`, `Files`) & `java.time` (`LocalDateTime`, `DateTimeFormatter`)** (`ScreenshotUtils.java`, `ExtentReportManager.java`): OS-independent path handling and timestamped failure screenshot filenames.

---

## 3. Selenium WebDriver 4 Concepts Used

- **Selenium Manager**: Automatically resolves the right browser driver binary when `new ChromeDriver(options)`, `new FirefoxDriver(options)`, or `new EdgeDriver(options)` is called—no `System.setProperty()` needed.
- **Browser Options (`ChromeOptions`, `FirefoxOptions`, `EdgeOptions`)**: Configures `--headless=new` / `-headless`, window sizes, incognito/inprivate mode, and disabled password-manager popups.
- **Locator Strategies (`By.id`, `By.cssSelector`, `By.tagName`)**: Targets stable IDs and `[data-test='...']` attributes across SauceDemo screens.
- **Explicit Waits (`WebDriverWait` + `ExpectedConditions`)** (`WaitUtils.java`):
  - `visibilityOfElementLocated`
  - `elementToBeClickable`
  - `visibilityOfAllElementsLocatedBy`
  - `urlContains`
- **Dropdown Handling (`Select`)** (`ProductsPage.java`): Uses `new Select(dropdown).selectByVisibleText(...)` on `<select class="product_sort_container">`.
- **Screenshots (`TakesScreenshot`)** (`ScreenshotUtils.java`): Captures PNG files using `((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE)`.

---

## 4. TestNG & Maven Concepts Used

- **Lifecycle Annotations**: `@BeforeMethod(alwaysRun = true)` and `@AfterMethod(alwaysRun = true)` guarantee isolated browser sessions per `@Test`.
- **Assertions**: `Assert.assertTrue(...)` and `Assert.assertEquals(...)` with descriptive failure messages.
- **Listeners**: `<listeners><listener class-name="com.saucedemo.utilities.TestListener"/></listeners>` in `testng.xml`.
- **Maven Profiles / Properties**: `<systemPropertyVariables>` in `pom.xml` passes `-Dbrowser=...`, `-Dheadless=...`, and `-DbaseUrl=...` from the terminal straight into `ConfigReader`.
