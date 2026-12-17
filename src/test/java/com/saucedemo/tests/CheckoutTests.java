package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckoutCompletePage;
import com.saucedemo.pages.CheckoutStepOnePage;
import com.saucedemo.pages.CheckoutStepTwoPage;
import com.saucedemo.pages.ProductsPage;
import com.saucedemo.utilities.TestListener;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Automated tests verifying valid checkout completion and checkout form validation.
 */
public class CheckoutTests extends BaseTest {

    private static final String BACKPACK = "Sauce Labs Backpack";

    @Test(description = "TC09: Verify user can complete checkout with valid customer information")
    public void testCheckoutWithValidInformation() {
        ProductsPage productsPage = loginAsStandardUser();
        productsPage.addProductToCart(BACKPACK);

        CartPage cartPage = productsPage.goToCart();
        CheckoutStepOnePage stepOnePage = cartPage.clickCheckout();

        TestListener.logInfo("Entering valid customer checkout details");
        stepOnePage.fillCustomerInformation("John", "Doe", "10001");

        CheckoutStepTwoPage stepTwoPage = stepOnePage.clickContinue();
        Assert.assertTrue(stepTwoPage.isOnOverviewPage(),
                "Expected Checkout: Overview page to load.");
        Assert.assertTrue(stepTwoPage.getOverviewItemNames().contains(BACKPACK),
                "Order overview should include " + BACKPACK);

        TestListener.logInfo("Completing order on Checkout: Overview page");
        CheckoutCompletePage completePage = stepTwoPage.clickFinish();
        Assert.assertTrue(completePage.isOnCompletePage(),
                "Expected Checkout: Complete! page to load.");
        Assert.assertEquals(completePage.getConfirmationHeader(), "Thank you for your order!",
                "Order confirmation header mismatch.");
    }

    @Test(description = "TC10: Verify validation message appears when checkout information is missing")
    public void testCheckoutWithMissingInformation() {
        ProductsPage productsPage = loginAsStandardUser();
        productsPage.addProductToCart(BACKPACK);

        CartPage cartPage = productsPage.goToCart();
        CheckoutStepOnePage stepOnePage = cartPage.clickCheckout();

        TestListener.logInfo("Validating missing First Name error");
        stepOnePage.submitIncompleteInformation("", "", "");
        Assert.assertEquals(stepOnePage.getErrorMessage(), "Error: First Name is required",
                "Expected validation error when First Name is missing.");

        TestListener.logInfo("Validating missing Last Name error");
        stepOnePage.submitIncompleteInformation("John", "", "");
        Assert.assertEquals(stepOnePage.getErrorMessage(), "Error: Last Name is required",
                "Expected validation error when Last Name is missing.");

        TestListener.logInfo("Validating missing Postal Code error");
        stepOnePage.submitIncompleteInformation("John", "Doe", "");
        Assert.assertEquals(stepOnePage.getErrorMessage(), "Error: Postal Code is required",
                "Expected validation error when Postal Code is missing.");
    }
}
