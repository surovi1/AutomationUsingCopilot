package com.example.api;

import com.example.framework.api.ApiClient;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Simple API smoke test using Rest-Assured wrapper.
 */
public class ApiTest {

    @Test
    public void testGetRoot() {
        Response resp = ApiClient.get("/");
        // Dummy assertion for learning purposes; in real tests validate body/status/headers
        Assert.assertTrue(resp.statusCode() == 200 || resp.statusCode() == 404);
    }
}
