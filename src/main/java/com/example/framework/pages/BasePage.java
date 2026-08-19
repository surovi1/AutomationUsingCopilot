package com.example.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * BasePage contains common page-level utilities and holds a reference to WebDriver.
 * This supports the Page Object Model (POM) design where each page object extends BasePage.
 * OOP: Inheritance (pages inherit from BasePage)
 */
public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        // Explicit waits helper
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getTitle() {
        return driver.getTitle();
    }
}
