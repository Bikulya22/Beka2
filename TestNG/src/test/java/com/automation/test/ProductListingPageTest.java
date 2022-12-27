package com.automation.test;

import org.testng.annotations.Test;

public class ProductListingPageTest extends TestBase {

    @Test(groups = {"Begaiym","smoke"})
    public void verifyEachProductPrice() {
        System.out.println("Test - Verify Each Product Price");
    }

    @Test
    public void verifyEachProductHasStockInformation() {
        System.out.println("Test - Verify Each Product Stock Information");
    }

    @Test(groups = {"Begaiym Test"})
    public void verifyEachProductHasAddToCartButton() {
        System.out.println("Test - Verify Each Product Add To Cart Button");
    }

}