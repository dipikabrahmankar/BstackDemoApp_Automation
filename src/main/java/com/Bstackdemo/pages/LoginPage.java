package com.Bstackdemo.pages;

import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;

import com.Bstackdemo.utilities.WaitUtils;

public class LoginPage {

    private WebDriver driver;

    private By userIcon = By.id("signin");
    private By usernameDropdown = By.cssSelector("div#username div.css-1hwfws3");
    private By usernameOption = By.xpath("//div[contains(text(),'demouser')]");
    private By passwordDropdown = By.cssSelector("div#password div.css-1hwfws3");
    private By passwordOption = By.xpath("//div[contains(text(),'testingisfun99')]");
    private By loginBtn = By.id("login-btn");
    private By userName = By.xpath("//span[text()='demouser']");

    private By loginError = By.className("api-error");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // TC_001: Login with valid credentials
    public void loginValidUser() {
        driver.findElement(userIcon).click();
        WaitUtils.waitForElementClickable(driver, usernameDropdown, 10).click();
        WaitUtils.waitForElementClickable(driver, usernameOption, 10).click();
        WaitUtils.waitForElementClickable(driver, passwordDropdown, 10).click();
        WaitUtils.waitForElementClickable(driver, passwordOption, 10).click();
        driver.findElement(loginBtn).click();
    }

    // TC_002 & TC_003: Login with custom credentials using Robot class
    public void loginWithCustomCredentials(String username, String password) throws Exception {

        Robot robot = new Robot();

        driver.findElement(userIcon).click();

        WaitUtils.waitForElementClickable(driver, usernameDropdown, 10).click();
        Thread.sleep(1000);
        typeWithRobot(robot, username);
        
     //   Thread.sleep(2000);
       // WaitUtils.waitForElementClickable(driver, passwordDropdown, 10).click();
        Thread.sleep(1000);
        typeWithRobot(robot, password);

        driver.findElement(loginBtn).click();
    }

    private void typeWithRobot(Robot robot, String input) {
        for (char c : input.toCharArray()) {
            int keyCode = KeyEvent.getExtendedKeyCodeForChar(c);
            if (KeyEvent.CHAR_UNDEFINED == keyCode) {
                throw new RuntimeException("Cannot type character: " + c);
            }
            robot.keyPress(keyCode);
            robot.keyRelease(keyCode);
            robot.delay(100);
        }
    }

    public void loginWithEmptyCredentials() {
        driver.findElement(userIcon).click();
        WaitUtils.waitForElementClickable(driver, usernameDropdown, 10);
        driver.findElement(loginBtn).click();
    }

    public boolean isLoginSuccessful() {
        try {
            return WaitUtils.waitForElementVisible(driver, userName, 5).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isLoginFailed() {
        try {
            return WaitUtils.waitForElementVisible(driver, loginError, 5).isDisplayed();
        } catch (TimeoutException e) {
            return true;
        }
    }
}
