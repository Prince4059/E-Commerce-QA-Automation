package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import com.saucedemo.utilities.ConfigReader;
import com.saucedemo.utilities.TestListener;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Automated tests covering SauceDemo authentication flows:
 * valid login, invalid password, empty credentials, and logout.
 */
public class LoginTests extends BaseTest {

    @Test(description = "TC01: Verify user can log in successfully with valid credentials")
    public void testSuccessfulLogin() {
        TestListener.logInfo("Entering valid credentials and submitting login form");
        LoginPage loginPage = new LoginPage(getDriver());
        ProductsPage productsPage = loginPage.loginAs(
                ConfigReader.get("username"),
                ConfigReader.get("password")
        );

        Assert.assertTrue(productsPage.isOnProductsPage(),
                "Expected user to land on the Products page after valid login.");
    }

    @Test(description = "TC02: Verify error message is displayed when logging in with an incorrect password")
    public void testLoginWithIncorrectPassword() {
        TestListener.logInfo("Submitting valid username with an invalid password");
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.loginExpectingError(ConfigReader.get("username"), "wrong_password_123");

        String actualError = loginPage.getErrorMessage();
        TestListener.logInfo("Captured error banner: " + actualError);
        Assert.assertTrue(actualError.contains("Username and password do not match"),
                "Unexpected error message for invalid password: " + actualError);
    }

    @Test(description = "TC03: Verify validation message is displayed when username and password are empty")
    public void testLoginWithEmptyUsernameAndPassword() {
        TestListener.logInfo("Submitting empty username and password");
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.loginExpectingError("", "");

        String actualError = loginPage.getErrorMessage();
        TestListener.logInfo("Captured validation banner: " + actualError);
        Assert.assertTrue(actualError.contains("Username is required"),
                "Unexpected error message for empty credentials: " + actualError);
    }

    @Test(description = "TC11: Verify logged-in user can log out successfully and return to Login page")
    public void testLogoutSuccessfully() {
        ProductsPage productsPage = loginAsStandardUser();
        Assert.assertTrue(productsPage.isOnProductsPage(),
                "Precondition failed: user should be on the Products page before logging out.");

        TestListener.logInfo("Opening burger menu and clicking Logout");
        LoginPage returnedLoginPage = productsPage.logout();

        Assert.assertTrue(returnedLoginPage.isLoginPageDisplayed(),
                "Expected Login page to be displayed after logout.");

        String expectedUrl = ConfigReader.get("baseUrl");
        String actualUrl = getDriver().getCurrentUrl();
        Assert.assertTrue(actualUrl.startsWith(expectedUrl),
                "Expected URL (" + actualUrl + ") to return to base URL (" + expectedUrl + ") after logout.");
    }
}
