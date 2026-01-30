package com.Bstackdemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.Bstackdemo.base.BaseTest;
import com.Bstackdemo.pages.LoginPage;

public class LoginTest extends BaseTest {


    @Test(priority = 1)
    public void TC_001_validLogin() {
        LoginPage loginPage = new LoginPage(driver);
        test.info("Attempting valid login with username: demouser and password: testingisfun99");
        loginPage.loginValidUser();
        Assert.assertTrue(loginPage.isLoginSuccessful(), "Login failed with valid credentials");
        test.pass("Login successful with valid credentials");
    }

    
    @Test(priority = 2)
    public void TC_002_invalidLogin() throws Exception {
        LoginPage loginPage = new LoginPage(driver);
        test.info("Attempting invalid login with incorrect credentials");
        loginPage.loginWithCustomCredentials("invaliduser", "invalidpass");
        Assert.assertTrue(loginPage.isLoginFailed(),
                "Login unexpectedly succeeded with invalid credentials");
        test.pass("Correctly failed to login with invalid credentials");
    }

   
    @Test(priority = 3)
    public void TC_003_emptyCredentials() throws Exception {
        LoginPage loginPage = new LoginPage(driver);
        test.info("Attempting login with empty credentials");
        loginPage.loginWithEmptyCredentials();
        Assert.assertTrue(loginPage.isLoginFailed(),
                "Login unexpectedly succeeded with empty credentials");
        test.pass("Correctly failed to login with empty username/password");
    }
}
