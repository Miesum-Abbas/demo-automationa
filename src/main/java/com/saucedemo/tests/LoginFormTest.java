package com.example.tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import com.example.pages.LoginPage;
import com.example.utils.WebDriverFactory;
import com.example.utils.LoggerUtil;

public class LoginFormTest {

    WebDriver driver;
    LoginPage loginPage;

    @BeforeClass
    public void setUp() {
        driver = WebDriverFactory.getDriver();
        driver.get("https://www.saucedemo.com");  // SauceDemo URL
        loginPage = new LoginPage(driver);
        LoggerUtil.info("Test Started");
    }

    @Test(priority = 1)
    public void testLoginWithInvalidCredentials() {
        loginPage.enterUsername("invalid_user");
        loginPage.enterPassword("invalid_password");
        loginPage.clickLoginButton();
        
        String errorMessage = loginPage.getErrorMessage();
        LoggerUtil.info("Error Message: " + errorMessage);

        Assert.assertEquals(errorMessage, "Epic sadface: Username and password do not match any user in this service", 
                            "Error message doesn't match");
    }

    @Test(priority = 2)
    public void testLoginWithValidCredentials() {
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();
        
        // Assuming the next page is a product page, let's assert the title or any element
        Assert.assertTrue(driver.getTitle().contains("Swag Labs"), "Login failed with valid credentials");
        LoggerUtil.info("Login successful with valid credentials");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
        LoggerUtil.info("Test Completed");
    }
}
