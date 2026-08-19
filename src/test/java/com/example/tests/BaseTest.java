package com.example.tests;

import com.example.framework.drivers.WebDriverFactory;
import com.example.framework.config.ConfigManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * BaseTest provides setup and teardown for tests. Tests should extend BaseTest.
 * OOP: Inheritance for sharing common test lifecycle code.
 */
public abstract class BaseTest {
    protected WebDriver driver;
    protected final ConfigManager config = ConfigManager.getInstance();

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        // Obtain thread-safe WebDriver instance from factory
        driver = WebDriverFactory.getDriver();
        driver.get(config.getOrDefault("base.url", "https://example.com"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        WebDriverFactory.quitDriver();
    }
}
