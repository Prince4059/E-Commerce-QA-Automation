package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for Checkout Step One ("Checkout: Your Information").
 */
public class CheckoutStepOnePage extends BasePage {

    private static final By FIRST_NAME_INPUT = By.id("first-name");
    private static final By LAST_NAME_INPUT = By.id("last-name");
    private static final By POSTAL_CODE_INPUT = By.id("postal-code");
    private static final By CONTINUE_BUTTON = By.id("continue");
    private static final By ERROR_MESSAGE = By.cssSelector("[data-test='error']");

    public CheckoutStepOnePage(WebDriver driver) {
        super(driver);
    }

    public void fillCustomerInformation(String firstName, String lastName, String postalCode) {
        type(FIRST_NAME_INPUT, firstName);
        type(LAST_NAME_INPUT, lastName);
        type(POSTAL_CODE_INPUT, postalCode);
    }

    public CheckoutStepTwoPage clickContinue() {
        click(CONTINUE_BUTTON);
        return new CheckoutStepTwoPage(driver);
    }

    public CheckoutStepOnePage submitIncompleteInformation(String firstName, String lastName, String postalCode) {
        fillCustomerInformation(firstName, lastName, postalCode);
        click(CONTINUE_BUTTON);
        return this;
    }

    public String getErrorMessage() {
        return getText(ERROR_MESSAGE);
    }
}
