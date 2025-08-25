package com.hybridframework.pages;

import com.hybridframework.core.DriverManager;
import com.microsoft.playwright.Page;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private String engine;

    // Locators
    private final String usernameField = "#username"; 
    private final String passwordField = "#password"; 
    private final String loginButton = "button[type='submit']"; 

    public LoginPage() {
    
        this.engine = DriverManager.getWebDriver() != null ? "selenium" : "playwright";
    }

    public void enterUsername(String username) {
        if ("selenium".equals(engine)) {
            WebDriver driver = DriverManager.getWebDriver();
            driver.findElement(By.cssSelector(usernameField)).sendKeys(username);
        } else {
            Page page = DriverManager.getPlaywrightPage();
            page.fill(usernameField, username);
        }
    }

    public void enterPassword(String password) {
        if ("selenium".equals(engine)) {
            WebDriver driver = DriverManager.getWebDriver();
            driver.findElement(By.cssSelector(passwordField)).sendKeys(password);
        } else {
            Page page = DriverManager.getPlaywrightPage();
            page.fill(passwordField, password);
        }
    }

    public void clickLoginButton() {
        if ("selenium".equals(engine)) {
            WebDriver driver = DriverManager.getWebDriver();
            driver.findElement(By.cssSelector(loginButton)).click();
        } else {
            Page page = DriverManager.getPlaywrightPage();
            page.click(loginButton);
        }
    }

    public String getSuccessMessageText() {
        String successMessageLocator = "#flash";
        if ("selenium".equals(engine)) {
            return DriverManager.getWebDriver().findElement(By.cssSelector(successMessageLocator)).getText();
        } else {
            return DriverManager.getPlaywrightPage().textContent(successMessageLocator);
        }
    }
}