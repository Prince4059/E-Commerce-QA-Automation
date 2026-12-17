package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

/**
 * Page Object for the SauceDemo Shopping Cart page.
 */
public class CartPage extends BasePage {

    private static final By PAGE_TITLE = By.cssSelector(".title");
    private static final By CART_ITEMS = By.cssSelector(".cart_item");
    private static final By ITEM_NAME = By.cssSelector(".inventory_item_name");
    private static final By ITEM_PRICE = By.cssSelector(".inventory_item_price");
    private static final By REMOVE_BUTTON = By.tagName("button");
    private static final By CHECKOUT_BUTTON = By.id("checkout");
    private static final By CONTINUE_SHOPPING_BUTTON = By.id("continue-shopping");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOnCartPage() {
        return wait.waitForUrlContains("cart.html") && "Your Cart".equals(getText(PAGE_TITLE));
    }

    public int getCartItemCount() {
        wait.waitForVisibility(PAGE_TITLE);
        return driver.findElements(CART_ITEMS).size();
    }

    public List<String> getCartItemNames() {
        wait.waitForVisibility(PAGE_TITLE);
        List<WebElement> items = driver.findElements(ITEM_NAME);
        List<String> names = new ArrayList<>();
        for (WebElement item : items) {
            names.add(item.getText().trim());
        }
        return names;
    }

    public String getProductPrice(String productName) {
        WebElement card = findCardByProductName(CART_ITEMS, ITEM_NAME, productName);
        return card.findElement(ITEM_PRICE).getText().trim();
    }

    public void removeProduct(String productName) {
        WebElement card = findCardByProductName(CART_ITEMS, ITEM_NAME, productName);
        wait.waitForClickability(card.findElement(REMOVE_BUTTON)).click();
    }

    public CheckoutStepOnePage clickCheckout() {
        click(CHECKOUT_BUTTON);
        return new CheckoutStepOnePage(driver);
    }

    public ProductsPage clickContinueShopping() {
        click(CONTINUE_SHOPPING_BUTTON);
        return new ProductsPage(driver);
    }
}
