package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

/**
 * Page Object for Checkout Step Two ("Checkout: Overview").
 */
public class CheckoutStepTwoPage extends BasePage {

    private static final By PAGE_TITLE = By.cssSelector(".title");
    private static final By ITEM_NAME = By.cssSelector(".inventory_item_name");
    private static final By TOTAL_LABEL = By.cssSelector(".summary_total_label");
    private static final By FINISH_BUTTON = By.id("finish");

    public CheckoutStepTwoPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOnOverviewPage() {
        return wait.waitForUrlContains("checkout-step-two.html") && "Checkout: Overview".equals(getText(PAGE_TITLE));
    }

    public List<String> getOverviewItemNames() {
        List<WebElement> items = wait.waitForAllVisible(ITEM_NAME);
        List<String> names = new ArrayList<>();
        for (WebElement item : items) {
            names.add(item.getText().trim());
        }
        return names;
    }

    public String getTotalLabel() {
        return getText(TOTAL_LABEL);
    }

    public CheckoutCompletePage clickFinish() {
        click(FINISH_BUTTON);
        return new CheckoutCompletePage(driver);
    }
}
