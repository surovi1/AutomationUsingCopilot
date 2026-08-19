package com.example.tests;

import com.example.framework.pages.HomePage;
import com.example.framework.pages.LoginPage;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.InputStreamReader;
import java.io.Reader;

/**
 * Example UI test using Page Object Model and external test data (JSON).
 */
public class LoginTest extends BaseTest {

    @Test
    public void testValidLogin() throws Exception {
        // Read test data from JSON file (test data separated from test scripts)
        try (Reader reader = new InputStreamReader(getClass().getClassLoader().getResourceAsStream("testdata/login.json"))) {
            JsonObject json = new Gson().fromJson(reader, JsonObject.class);
            JsonObject validUser = json.getAsJsonObject("validUser");
            String username = validUser.get("username").getAsString();
            String password = validUser.get("password").getAsString();

            LoginPage loginPage = new LoginPage(driver);
            HomePage homePage = loginPage.loginAs(username, password);

            // Simple assertion to illustrate test logic
            Assert.assertTrue(homePage.isLoaded(), "Home page should be loaded after login");
        }
    }
}
