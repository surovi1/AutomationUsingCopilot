package com.example.framework.pages;

import org.openqa.selenium.WebDriver;

/**
 * Dummy HomePage returned after a successful login.
 * Demonstrates how page objects can represent navigation flows.
 */
public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    // Example high-level assertion method
    public boolean isLoaded() {
        return getTitle() != null; // Dummy check for learning purposes
    }
}
