package com.example.framework.api;

import com.example.framework.config.ConfigManager;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

/**
 * Simple API client wrapper using Rest-Assured.
 * OOP: Encapsulation of Rest-Assured configuration and common request methods.
 */
public class ApiClient {
    private static final String baseUrl = ConfigManager.getInstance().getOrDefault("api.base.url", "https://api.example.com");

    static {
        RestAssured.baseURI = baseUrl;
    }

    public static Response get(String path) {
        return given()
                .when()
                .get(path)
                .then()
                .extract()
                .response();
    }

    public static Response post(String path, Object body) {
        return given()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .post(path)
                .then()
                .extract()
                .response();
    }
}
