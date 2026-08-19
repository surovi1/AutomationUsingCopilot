package com.example.framework.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Simple wait utilities.
 */
public final class WaitUtils {
    private WaitUtils() {}

    public static <T> T waitFor(WebDriver driver, ExpectedCondition<T> condition, long seconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(seconds)).until(condition);
    }
}
