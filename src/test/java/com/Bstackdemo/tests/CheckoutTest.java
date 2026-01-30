package com.Bstackdemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.Bstackdemo.base.BaseTest;
import com.Bstackdemo.pages.CheckoutPage;
import com.Bstackdemo.pages.LoginPage;
import com.Bstackdemo.pages.ProductPage;

public class CheckoutTest extends BaseTest {

    @Test(priority = 5)
    // Run | Debug
    public void TC_007_checkoutWithValidDetails() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginValidUser();

        ProductPage productPage = new ProductPage(driver);
        productPage.addFirstProductToCart();
        productPage.goToCart();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.fillCheckoutForm("Dipika", "Harjule", "Siliguri", "West Bengal", "734001");
        checkoutPage.clickCheckout();
        Assert.assertTrue(checkoutPage.isOrderPlaced(),
                "Order was not placed correctly");
    }

    @Test(priority = 6)
    // Run | Debug
    public void TC_008_checkoutWithoutCartItem() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginValidUser();

        ProductPage productPage = new ProductPage(driver);
        productPage.clickOnBag();

        boolean isCheckOutButtonVisible =
                productPage.isCheckoutButtonAvailable();

        Assert.assertFalse(isCheckOutButtonVisible,
                "Checkout button should not be enabled when cart is empty");
    }
}
