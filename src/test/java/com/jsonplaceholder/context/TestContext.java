package com.jsonplaceholder.context;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.HashMap;
import java.util.Map;

import static com.jsonplaceholder.support.ApiConfig.requestSpec;

/**
 * Per-scenario shared state, injected into every step class by PicoContainer DI.
 * Holds the request being built and the last response received so that generic
 * "When I …" and "Then …" steps can hand data to each other.
 */
public class TestContext {

    private RequestSpecification request = requestSpec();
    private final Map<String, Object> body = new HashMap<>();
    private Response response;

    public RequestSpecification request() {
        return request;
    }

    public void resetRequest() {
        this.request = requestSpec();
        this.body.clear();
    }

    public Map<String, Object> body() {
        return body;
    }

    public Response response() {
        return response;
    }

    public void setResponse(Response response) {
        this.response = response;
    }
}
