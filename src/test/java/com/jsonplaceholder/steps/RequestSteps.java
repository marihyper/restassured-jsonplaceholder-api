package com.jsonplaceholder.steps;

import com.jsonplaceholder.context.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

import static io.restassured.RestAssured.given;

/**
 * Generic "Given / When" steps that build and fire the HTTP request.
 * They are resource-agnostic so scenarios for posts, users, todos, etc. all
 * compose the same sentences.
 */
public class RequestSteps {

    private final TestContext ctx;

    public RequestSteps(TestContext ctx) {
        this.ctx = ctx;
    }

    @Given("the JSONPlaceholder API is available")
    public void theApiIsAvailable() {
        ctx.resetRequest();
    }

    @When("I add the query parameter {string} with value {string}")
    public void iAddTheQueryParameter(String key, String value) {
        ctx.request().queryParam(key, value);
    }

    @When("I send a GET request to {string}")
    public void iSendAGetRequestTo(String path) {
        ctx.setResponse(given().spec(ctx.request()).when().get(path).then().extract().response());
    }

    @When("I send a DELETE request to {string}")
    public void iSendADeleteRequestTo(String path) {
        ctx.setResponse(given().spec(ctx.request()).when().delete(path).then().extract().response());
    }

    @When("I send a POST request to {string} with body:")
    public void iSendAPostRequestToWithBody(String path, String jsonBody) {
        ctx.setResponse(given().spec(ctx.request()).body(jsonBody)
                .when().post(path).then().extract().response());
    }

    @When("I send a PUT request to {string} with body:")
    public void iSendAPutRequestToWithBody(String path, String jsonBody) {
        ctx.setResponse(given().spec(ctx.request()).body(jsonBody)
                .when().put(path).then().extract().response());
    }

    @When("I send a PATCH request to {string} with body:")
    public void iSendAPatchRequestToWithBody(String path, String jsonBody) {
        ctx.setResponse(given().spec(ctx.request()).body(jsonBody)
                .when().patch(path).then().extract().response());
    }
}
