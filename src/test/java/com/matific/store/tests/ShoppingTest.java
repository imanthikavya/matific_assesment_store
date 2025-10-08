package com.matific.store.tests;

import com.matific.store.BaseTest;
import com.matific.store.pages.LandingPage;
import com.matific.store.pages.ShoppingPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ShoppingTest extends BaseTest {

    @Test
    public void testAddProductToCart() {
        LandingPage landingPage = new LandingPage(driver);
        ShoppingPage shoppingPage = new ShoppingPage(driver);

        landingPage.selectCountry("Albania");
        landingPage.enterName("Kavya");
        landingPage.selectGender("Female");

        landingPage.clickLetsShop();

        String productName = "Air Jordan 9 Retro";
        shoppingPage.addProductToCart(productName);

        shoppingPage.clickCartButton();

        Assert.assertTrue(shoppingPage.isProductInCart(productName),
                "Product '" + productName + "' was not found in the cart!");
    }
}
