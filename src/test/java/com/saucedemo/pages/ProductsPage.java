package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

/**
 * Page Object for the SauceDemo Products (Inventory) page.
 */
public class ProductsPage extends BasePage {

    private static final By PAGE_TITLE = By.cssSelector(".title");
    private static final By INVENTORY_ITEMS = By.cssSelector(".inventory_item");
    private static final By ITEM_NAME = By.cssSelector(".inventory_item_name");
    private static final By ITEM_PRICE = By.cssSelector(".inventory_item_price");
    private static final By ITEM_BUTTON = By.tagName("button");
    private static final By SORT_DROPDOWN = By.cssSelector(".product_sort_container");
    private static final By CART_LINK = By.cssSelector(".shopping_cart_link");
    private static final By CART_BADGE = By.cssSelector(".shopping_cart_badge");
    private static final By MENU_BUTTON = By.id("react-burger-menu-btn");
    private static final By LOGOUT_LINK = By.id("logout_sidebar_link");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOnProductsPage() {
        return wait.waitForUrlContains("inventory.html") && "Products".equals(getPageTitle());
    }

    public String getPageTitle() {
        return getText(PAGE_TITLE);
    }

    public int getProductCount() {
        return wait.waitForAllVisible(INVENTORY_ITEMS).size();
    }

    public boolean isSortDropdownDisplayed() {
        return isDisplayed(SORT_DROPDOWN);
    }

    public boolean isCartIconDisplayed() {
        return isDisplayed(CART_LINK);
    }

    public List<String> getProductNames() {
        List<WebElement> elements = wait.waitForAllVisible(ITEM_NAME);
        List<String> names = new ArrayList<>();
        for (WebElement element : elements) {
            names.add(element.getText().trim());
        }
        return names;
    }

    public List<Double> getProductPrices() {
        List<WebElement> elements = wait.waitForAllVisible(ITEM_PRICE);
        List<Double> prices = new ArrayList<>();
        for (WebElement element : elements) {
            String rawPrice = element.getText().replace("$", "").trim();
            prices.add(Double.parseDouble(rawPrice));
        }
        return prices;
    }

    public void sortProductsBy(String visibleText) {
        WebElement dropdown = wait.waitForClickability(SORT_DROPDOWN);
        new Select(dropdown).selectByVisibleText(visibleText);
    }

    public void addProductToCart(String productName) {
        WebElement card = findCardByProductName(INVENTORY_ITEMS, ITEM_NAME, productName);
        WebElement button = card.findElement(ITEM_BUTTON);
        if ("Add to cart".equalsIgnoreCase(button.getText().trim())) {
            wait.waitForClickability(button).click();
        }
    }

    public void removeProductFromCart(String productName) {
        WebElement card = findCardByProductName(INVENTORY_ITEMS, ITEM_NAME, productName);
        WebElement button = card.findElement(ITEM_BUTTON);
        if ("Remove".equalsIgnoreCase(button.getText().trim())) {
            wait.waitForClickability(button).click();
        }
    }

    public String getProductButtonText(String productName) {
        WebElement card = findCardByProductName(INVENTORY_ITEMS, ITEM_NAME, productName);
        return card.findElement(ITEM_BUTTON).getText().trim();
    }

    /** Returns the number shown on the shopping cart badge, or 0 if the badge is absent. */
    public int getCartItemCount() {
        List<WebElement> badges = driver.findElements(CART_BADGE);
        if (badges.isEmpty()) {
            return 0;
        }
        return Integer.parseInt(badges.get(0).getText().trim());
    }

    public CartPage goToCart() {
        click(CART_LINK);
        return new CartPage(driver);
    }

    public LoginPage logout() {
        click(MENU_BUTTON);
        click(LOGOUT_LINK);
        return new LoginPage(driver);
    }
}
