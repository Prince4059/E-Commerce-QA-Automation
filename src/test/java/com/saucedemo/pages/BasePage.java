package com.saucedemo.pages;

import com.saucedemo.utilities.ConfigReader;
import com.saucedemo.utilities.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Shared parent class for all Page Objects.
 * Centralizes WebDriver, explicit waits, and common element interactions.
 */
public abstract class BasePage {

    protected final WebDriver driver;
    protected final WaitUtils wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        int timeoutSeconds = ConfigReader.getInt("explicitWaitSeconds", 10);
        this.wait = new WaitUtils(driver, timeoutSeconds);
    }

    protected void click(By locator) {
        wait.waitForClickability(locator).click();
    }

    protected void type(By locator, String text) {
        WebElement element = wait.waitForVisibility(locator);
        element.clear();
        if (text != null && !text.isEmpty()) {
            element.sendKeys(text);
        }
    }

    protected String getText(By locator) {
        return wait.waitForVisibility(locator).getText().trim();
    }

    protected boolean isDisplayed(By locator) {
        try {
            return wait.waitForVisibility(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Finds a product/cart card matching the exact product name so actions stay independent of DOM order.
     */
    protected WebElement findCardByProductName(By cardLocator, By nameLocator, String productName) {
        List<WebElement> cards = wait.waitForAllVisible(cardLocator);
        for (WebElement card : cards) {
            String currentName = card.findElement(nameLocator).getText().trim();
            if (currentName.equalsIgnoreCase(productName)) {
                return card;
            }
        }
        throw new IllegalArgumentException("Product not found on page: " + productName);
    }
}
