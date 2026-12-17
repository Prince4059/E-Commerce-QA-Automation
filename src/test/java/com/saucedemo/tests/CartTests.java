package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.ProductsPage;
import com.saucedemo.utilities.TestListener;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

/**
 * Automated tests verifying adding, removing, and inspecting products in the shopping cart.
 */
public class CartTests extends BaseTest {

    private static final String BACKPACK = "Sauce Labs Backpack";
    private static final String BIKE_LIGHT = "Sauce Labs Bike Light";

    @Test(description = "TC06: Verify a product can be added to the cart and badge updates")
    public void testAddProductToCart() {
        ProductsPage productsPage = loginAsStandardUser();

        TestListener.logInfo("Adding '" + BACKPACK + "' to cart");
        productsPage.addProductToCart(BACKPACK);

        Assert.assertEquals(productsPage.getCartItemCount(), 1,
                "Cart badge count should be 1 after adding one product.");
        Assert.assertEquals(productsPage.getProductButtonText(BACKPACK), "Remove",
                "Product button text should change to 'Remove' after adding to cart.");
    }

    @Test(description = "TC07: Verify a product can be removed from the cart")
    public void testRemoveProductFromCart() {
        ProductsPage productsPage = loginAsStandardUser();

        TestListener.logInfo("Adding '" + BACKPACK + "' and then removing it from the Products page");
        productsPage.addProductToCart(BACKPACK);
        Assert.assertEquals(productsPage.getCartItemCount(), 1,
                "Precondition failed: cart count should be 1 before removing.");

        productsPage.removeProductFromCart(BACKPACK);

        Assert.assertEquals(productsPage.getCartItemCount(), 0,
                "Cart badge count should return to 0 after removing the only product.");
        Assert.assertEquals(productsPage.getProductButtonText(BACKPACK), "Add to cart",
                "Product button text should revert to 'Add to cart' after removal.");
    }

    @Test(description = "TC08: Verify added products and their prices appear accurately on the Cart page")
    public void testVerifyCartContents() {
        ProductsPage productsPage = loginAsStandardUser();

        TestListener.logInfo("Adding two products and navigating to Your Cart");
        productsPage.addProductToCart(BACKPACK);
        productsPage.addProductToCart(BIKE_LIGHT);

        CartPage cartPage = productsPage.goToCart();
        Assert.assertTrue(cartPage.isOnCartPage(),
                "Expected to navigate to the Your Cart page.");

        List<String> cartItems = cartPage.getCartItemNames();
        Assert.assertEquals(cartPage.getCartItemCount(), 2,
                "Cart should contain exactly 2 items.");
        Assert.assertTrue(cartItems.contains(BACKPACK),
                "Cart should contain " + BACKPACK);
        Assert.assertTrue(cartItems.contains(BIKE_LIGHT),
                "Cart should contain " + BIKE_LIGHT);
        Assert.assertEquals(cartPage.getProductPrice(BACKPACK), "$29.99",
                "Unexpected price for " + BACKPACK);
        Assert.assertEquals(cartPage.getProductPrice(BIKE_LIGHT), "$9.99",
                "Unexpected price for " + BIKE_LIGHT);
    }
}
