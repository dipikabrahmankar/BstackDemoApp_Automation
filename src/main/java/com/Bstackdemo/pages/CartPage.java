package com.Bstackdemo.pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.Bstackdemo.utilities.WaitUtils;

public class CartPage {

    private WebDriver driver;

    private By cartItem = By.cssSelector(".shelf-item__details");
    private By removeBtn = By.cssSelector(".shelf-item__del");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isItemPresentInCart() {
        return WaitUtils.waitForElementVisible(driver, cartItem, 10).isDisplayed();
    }

    public void removeItem() {
        WaitUtils.waitForElementClickable(driver, removeBtn, 10).click();
    }
}
