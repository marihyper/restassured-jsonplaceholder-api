package com.jsonplaceholder.steps;

import com.jsonplaceholder.context.TestContext;
import io.cucumber.java.en.Then;
import io.restassured.path.json.JsonPath;

import java.util.List;

import static io.restassured.path.json.JsonPath.from;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * Generic "Then" steps that assert against the last response held in TestContext.
 * Everything reads shape/behaviour, because JSONPlaceholder is a live fake API:
 * writes are echoed back, not persisted.
 */
public class AssertionSteps {

    private final TestContext ctx;

    public AssertionSteps(TestContext ctx) {
        this.ctx = ctx;
    }

    private JsonPath json() {
        return from(ctx.response().asString());
    }

    @Then("the response status code is {int}")
    public void theResponseStatusCodeIs(int expected) {
        assertThat(ctx.response().statusCode()).isEqualTo(expected);
    }

    @Then("the response is received within {int} ms")
    public void theResponseIsReceivedWithinMs(long maxMillis) {
        assertThat(ctx.response().time()).isLessThanOrEqualTo(maxMillis);
    }

    @Then("the response is a JSON array with {int} items")
    public void theResponseIsAJsonArrayWithItems(int expected) {
        List<Object> list = json().getList("$");
        assertThat(list).hasSize(expected);
    }

    @Then("the response is a non-empty JSON array")
    public void theResponseIsANonEmptyJsonArray() {
        List<Object> list = json().getList("$");
        assertThat(list).isNotEmpty();
    }

    @Then("the response is an empty JSON object")
    public void theResponseIsAnEmptyJsonObject() {
        assertThat(json().getMap("$")).isEmpty();
    }

    @Then("the response field {string} equals {string}")
    public void theResponseFieldEquals(String path, String expected) {
        Object actual = json().get(path);
        assertThat(String.valueOf(actual)).isEqualTo(expected);
    }

    @Then("the response field {string} equals the number {int}")
    public void theResponseFieldEqualsTheNumber(String path, int expected) {
        assertThat(json().getInt(path)).isEqualTo(expected);
    }

    @Then("the response field {string} is not empty")
    public void theResponseFieldIsNotEmpty(String path) {
        Object value = json().get(path);
        assertThat(value).isNotNull();
        assertThat(String.valueOf(value)).isNotBlank();
    }

    @Then("every item in the response has the field {string}")
    public void everyItemInTheResponseHasTheField(String field) {
        List<Object> values = json().getList(field);
        List<Object> items = json().getList("$");
        assertThat(values).as("field '%s' present on every item", field).hasSameSizeAs(items);
        assertThat(values).doesNotContainNull();
    }

    @Then("every item in the response has {string} equal to the number {int}")
    public void everyItemHasFieldEqualToNumber(String field, int expected) {
        List<Integer> values = json().getList(field);
        assertThat(values).isNotEmpty();
        assertThat(values).allMatch(v -> v == expected);
    }

    @Then("the response matches the JSON schema {string}")
    public void theResponseMatchesTheJsonSchema(String schemaFile) {
        ctx.response().then().assertThat().body(matchesJsonSchemaInClasspath("schemas/" + schemaFile));
    }
}
