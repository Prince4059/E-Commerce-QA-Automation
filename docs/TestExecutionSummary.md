# Test Execution Summary

## 1. Overview
- **Application Under Test:** SauceDemo E-Commerce ([https://www.saucedemo.com/](https://www.saucedemo.com/))
- **Framework:** Java + Selenium WebDriver 4 + TestNG + Maven + Page Object Model + Extent Reports
- **Test Suite:** `testng.xml` (`SauceDemo E-Commerce Automation Suite`)

## 2. Test Environment
- **Operating System:** Windows 11 (`amd64`)
- **Java JDK:** `23.0.2` (compiled with release `17`)
- **Apache Maven:** `3.9.11`
- **Browser Executed:** Google Chrome `158.0.8127.108` (managed via Selenium Manager)
- **Execution Command:** `mvn clean test`

## 3. Execution Metrics
- **Executed At:** `2026-12-16 20:07:55 IST`
- **Total Tests Executed:** 11
- **Passed:** 11
- **Failed:** 0
- **Skipped:** 0
- **Pass Rate:** 100%
- **TestNG Suite Duration:** `63.31 s` (`01:10 min` total Maven build & test time)

## 4. Test Case Breakdown
| ID | Test Class | Method | Status |
|----|------------|--------|--------|
| TC01 | `LoginTests` | `testSuccessfulLogin` | PASS |
| TC02 | `LoginTests` | `testLoginWithIncorrectPassword` | PASS |
| TC03 | `LoginTests` | `testLoginWithEmptyUsernameAndPassword` | PASS |
| TC04 | `ProductsTests` | `testVerifyProductsPageAfterLogin` | PASS |
| TC05 | `ProductsTests` | `testVerifyProductSorting` | PASS |
| TC06 | `CartTests` | `testAddProductToCart` | PASS |
| TC07 | `CartTests` | `testRemoveProductFromCart` | PASS |
| TC08 | `CartTests` | `testVerifyCartContents` | PASS |
| TC09 | `CheckoutTests` | `testCheckoutWithValidInformation` | PASS |
| TC10 | `CheckoutTests` | `testCheckoutWithMissingInformation` | PASS |
| TC11 | `LoginTests` | `testLogoutSuccessfully` | PASS |

## 5. Artifacts & Reports
- **Extent HTML Report:** `reports/ExtentReport.html`
- **Surefire Reports:** `target/surefire-reports/testng-results.xml`
- **Failure Screenshots:** `screenshots/` (empty when all tests pass; populated automatically on any test failure)
