package com.Bstackdemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.Bstackdemo.utilities.WaitUtils;

public class CheckoutPage {

    private WebDriver driver;

    private By submitButton = By.xpath("//button[text()='Submit']");
    private By orderPlacedMsg = By.id("confirmation-message");
    private By firstNameInput = By.id("firstNameInput");
    private By lastNameInput = By.id("lastNameInput");
    private By addressInput = By.id("addressLine1Input");
    private By stateInput = By.id("provinceInput");
    private By postalCode = By.id("postCodeInput");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void fillCheckoutForm(String firstName, String lastName,
                                 String address, String state, String zip) {

        WaitUtils.waitForElementVisible(driver, firstNameInput, 10)
                .sendKeys(firstName);
        driver.findElement(lastNameInput).sendKeys(lastName);
        driver.findElement(addressInput).sendKeys(address);
        driver.findElement(stateInput).sendKeys(state);
        driver.findElement(postalCode).sendKeys(zip);
    }

    public void clickCheckout() {
        WaitUtils.waitForElementClickable(driver, submitButton, 10).click();
    }

    public boolean isOrderPlaced() {
        return WaitUtils.waitForElementVisible(driver, orderPlacedMsg, 10)
                .isDisplayed();
    }
}
