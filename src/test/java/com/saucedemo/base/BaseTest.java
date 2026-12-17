package com.saucedemo.base;

import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import com.saucedemo.utilities.ConfigReader;
import com.saucedemo.utilities.TestListener;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.util.HashMap;
import java.util.Map;

/**
 * Base class for all TestNG test classes.
 * Launches an isolated browser session before each test method and tears it down afterwards.
 * Supports Chrome, Firefox, and Edge using Selenium 4's built-in Selenium Manager.
 */
public class BaseTest {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    /** Returns the WebDriver instance for the current test thread. */
    public WebDriver getDriver() {
        return DRIVER.get();
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        String browser = ConfigReader.get("browser");
        boolean headless = ConfigReader.getBoolean("headless");
        String baseUrl = ConfigReader.get("baseUrl");

        TestListener.logInfo("Launching browser='" + browser + "', headless=" + headless);
        WebDriver webDriver = createDriver(browser, headless);

        if (!headless) {
            webDriver.manage().window().maximize();
        }

        DRIVER.set(webDriver);
        TestListener.logInfo("Navigating to " + baseUrl);
        webDriver.get(baseUrl);
    }

    /**
     * Shared precondition helper for tests that begin after standard user login.
     */
    protected ProductsPage loginAsStandardUser() {
        TestListener.logInfo("Logging in with configured demo credentials");
        return new LoginPage(getDriver()).loginAs(
                ConfigReader.get("username"),
                ConfigReader.get("password")
        );
    }

    private WebDriver createDriver(String browser, boolean headless) {
        String normalizedBrowser = browser == null ? "chrome" : browser.trim().toLowerCase();

        switch (normalizedBrowser) {
            case "chrome" -> {
                ChromeOptions chromeOptions = new ChromeOptions();
                // Incognito and disabled password-manager prefs prevent breach/save popups on demo sites
                chromeOptions.addArguments("--incognito", "--window-size=1920,1080");
                Map<String, Object> prefs = new HashMap<>();
                prefs.put("credentials_enable_service", false);
                prefs.put("profile.password_manager_enabled", false);
                prefs.put("profile.password_manager_leak_detection", false);
                chromeOptions.setExperimentalOption("prefs", prefs);
                if (headless) {
                    chromeOptions.addArguments("--headless=new");
                }
                return new ChromeDriver(chromeOptions);
            }
            case "firefox" -> {
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                firefoxOptions.addArguments("--width=1920", "--height=1080");
                if (headless) {
                    firefoxOptions.addArguments("-headless");
                }
                return new FirefoxDriver(firefoxOptions);
            }
            case "edge" -> {
                EdgeOptions edgeOptions = new EdgeOptions();
                edgeOptions.addArguments("--inprivate", "--window-size=1920,1080");
                if (headless) {
                    edgeOptions.addArguments("--headless=new");
                }
                return new EdgeDriver(edgeOptions);
            }
            default -> throw new IllegalArgumentException(
                    "Unsupported browser '" + browser + "'. Supported values: chrome, firefox, edge.");
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        WebDriver webDriver = DRIVER.get();
        if (webDriver != null) {
            webDriver.quit();
            DRIVER.remove();
        }
    }
}
