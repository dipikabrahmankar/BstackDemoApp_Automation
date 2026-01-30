package com.Bstackdemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.Bstackdemo.base.BaseTest;
import com.Bstackdemo.pages.CartPage;
import com.Bstackdemo.pages.LoginPage;
import com.Bstackdemo.pages.ProductPage;

public class AddToCartTest extends BaseTest {

    @Test(priority = 2)
    // Run | Debug
    public void TC_004_addSingleItemToCart() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginValidUser();

        ProductPage productPage = new ProductPage(driver);
        productPage.addFirstProductToCart();
      
        CartPage cartPage = new CartPage(driver);
        Assert.assertTrue(cartPage.isItemPresentInCart(), "Item not present in cart");
    }

    @Test(priority = 3)
    // Run | Debug
    public void TC_005_addMultipleItemsAndVerify() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginValidUser();

        ProductPage productPage = new ProductPage(driver);
        productPage.addFirstProductToCart();
        productPage.closeFloatingCart();
        productPage.addSecondProductToCart();

        CartPage cartPage = new CartPage(driver);
        Assert.assertTrue(cartPage.isItemPresentInCart(), "Items not present in cart");
    }

    @Test(priority = 4)
    // Run | Debug
    public void TC_006_removeItemFromCart() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginValidUser();

        ProductPage productPage = new ProductPage(driver);
        productPage.addFirstProductToCart();

       

        CartPage cartPage = new CartPage(driver);
        cartPage.removeItem();

    }
}
