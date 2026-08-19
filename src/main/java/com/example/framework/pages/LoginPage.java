package com.example.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Example Page Object for a Login page.
 * Pattern: Page Object Model (POM). Each page encapsulates its locators and actions.
 * OOP: Encapsulation - details of locators are hidden and exposed via methods.
 */
public class LoginPage extends BasePage {

    // Locators (kept private to encapsulate implementation)
    private final By usernameField = By.id("username");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("loginBtn");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // Action method - returns next Page object (demonstrates fluent usage)
    public HomePage loginAs(String username, String password) {
        driver.findElement(usernameField).clear();
        driver.findElement(usernameField).sendKeys(username);
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(loginButton).click();
        return new HomePage(driver);
    }
}
