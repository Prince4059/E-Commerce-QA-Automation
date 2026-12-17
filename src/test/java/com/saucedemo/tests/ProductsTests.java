package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.ProductsPage;
import com.saucedemo.utilities.TestListener;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Automated tests verifying the Products (Inventory) page and product sorting.
 */
public class ProductsTests extends BaseTest {

    @Test(description = "TC04: Verify Products page title, catalog items, sort dropdown, and cart icon after login")
    public void testVerifyProductsPageAfterLogin() {
        ProductsPage productsPage = loginAsStandardUser();

        TestListener.logInfo("Verifying Products page title, catalog size, sort dropdown, and cart icon");
        Assert.assertTrue(productsPage.isOnProductsPage(),
                "Expected Products page to be active after login.");
        Assert.assertEquals(productsPage.getPageTitle(), "Products",
                "Page heading should be 'Products'.");
        Assert.assertEquals(productsPage.getProductCount(), 6,
                "SauceDemo catalog should display 6 products.");
        Assert.assertTrue(productsPage.isSortDropdownDisplayed(),
                "Product sort dropdown should be visible.");
        Assert.assertTrue(productsPage.isCartIconDisplayed(),
                "Shopping cart icon should be visible.");
    }

    @Test(description = "TC05: Verify product sorting by Price (low to high) and Name (Z to A)")
    public void testVerifyProductSorting() {
        ProductsPage productsPage = loginAsStandardUser();

        TestListener.logInfo("Sorting products by 'Price (low to high)'");
        productsPage.sortProductsBy("Price (low to high)");
        List<Double> actualPrices = productsPage.getProductPrices();
        List<Double> expectedSortedPrices = new ArrayList<>(actualPrices);
        Collections.sort(expectedSortedPrices);

        Assert.assertEquals(actualPrices, expectedSortedPrices,
                "Products should be ordered from lowest price to highest price.");

        TestListener.logInfo("Sorting products by 'Name (Z to A)'");
        productsPage.sortProductsBy("Name (Z to A)");
        List<String> actualNames = productsPage.getProductNames();
        List<String> expectedReverseNames = new ArrayList<>(actualNames);
        expectedReverseNames.sort(Collections.reverseOrder());

        Assert.assertEquals(actualNames, expectedReverseNames,
                "Products should be ordered alphabetically from Z to A.");
    }
}
