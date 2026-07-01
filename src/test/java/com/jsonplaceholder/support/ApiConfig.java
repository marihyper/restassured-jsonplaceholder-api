package com.jsonplaceholder.support;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

/**
 * Central REST Assured configuration. The base URI defaults to the live
 * JSONPlaceholder API and can be overridden with {@code -DbaseUri=...}.
 */
public final class ApiConfig {

    public static final String BASE_URI =
            System.getProperty("baseUri", "https://jsonplaceholder.typicode.com");

    private ApiConfig() {
    }

    /** A fresh JSON request spec pinned to the configured base URI. */
    public static RequestSpecification requestSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(BASE_URI)
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .build();
    }
}
