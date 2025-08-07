package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.example.utils.LoggerUtil;

public class FormPage {
    WebDriver driver;

    // Form fields and submit button locators
    private By textField = By.id("textField");
    private By submitButton = By.id("submitButton");
    private By confirmationMessage = By.id("confirmationMessage");

    public FormPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterText(String text) {
        driver.findElement(textField).sendKeys(text);
        LoggerUtil.info("Entered text: " + text);
    }

    public void submitForm() {
        driver.findElement(submitButton).click();
        LoggerUtil.info("Submitted the form");
    }

    public String getConfirmationMessage() {
        return driver.findElement(confirmationMessage).getText();
    }
}
