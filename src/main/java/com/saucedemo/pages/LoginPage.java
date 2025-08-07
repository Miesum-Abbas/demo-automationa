package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import com.example.utils.LoggerUtil;

public class LoginPage {
    WebDriver driver;

    // Locators for the login page
    private By usernameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginButton = By.id("login-button");
    private By errorMessage = By.cssSelector("h3[data-test='error']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUsername(String username) {
        driver.findElement(usernameField).sendKeys(username);
        LoggerUtil.info("Entered username: " + username);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
        LoggerUtil.info("Entered password");
    }

    public void clickLoginButton() {
        driver.findElement(loginButton).click();
        LoggerUtil.info("Clicked login button");
    }

    public String getErrorMessage() {
        WebElement error = driver.findElement(errorMessage);
        return error.getText();
    }
}
