package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for Checkout Complete ("Checkout: Complete!").
 */
public class CheckoutCompletePage extends BasePage {

    private static final By COMPLETE_HEADER = By.cssSelector(".complete-header");
    private static final By COMPLETE_TEXT = By.cssSelector(".complete-text");
    private static final By BACK_HOME_BUTTON = By.id("back-to-products");

    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }

    public boolean isOnCompletePage() {
        return wait.waitForUrlContains("checkout-complete.html") && isDisplayed(COMPLETE_HEADER);
    }

    public String getConfirmationHeader() {
        return getText(COMPLETE_HEADER);
    }

    public String getConfirmationText() {
        return getText(COMPLETE_TEXT);
    }

    public ProductsPage clickBackHome() {
        click(BACK_HOME_BUTTON);
        return new ProductsPage(driver);
    }
}
