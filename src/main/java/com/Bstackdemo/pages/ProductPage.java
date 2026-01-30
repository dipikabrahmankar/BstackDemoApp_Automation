package com.Bstackdemo.pages;

import org.openqa.selenium.By;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.Bstackdemo.utilities.WaitUtils;

public class ProductPage {

    private WebDriver driver;

    private By firstProductAddBtn = By.xpath("(//p//following-sibling::div[2])[1]");
    private By secondProductAddBtn = By.xpath("(//p//following-sibling::div[2])[2]");
    private By checkOutButton = By.xpath("//div[text()='Checkout']");
    By cartBag = By.className("bag__quantity");
    By closeCart = By.className("float-cart__close-btn");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public void addFirstProductToCart() {
        WaitUtils.waitForElementClickable(driver, firstProductAddBtn, 10).click();
    }

    public void addSecondProductToCart() {
        WaitUtils.waitForElementClickable(driver, secondProductAddBtn, 10).click();
    }

    public void goToCart() {
        WaitUtils.waitForElementClickable(driver, checkOutButton, 10).click();
    }

    public void closeFloatingCart() {
        WaitUtils.waitForElementVisible(driver, closeCart, 5).click();
    }

    public boolean isCheckoutButtonAvailable() {

        boolean result = false;
        try {
            if (driver.findElement(checkOutButton).isDisplayed()) {
                result = true;
            }
        } catch (Exception e) {
        }
        return result;
    }

    public void clickOnBag() {
        WaitUtils.waitForElementVisible(driver, cartBag, 10).click();
    }
}
