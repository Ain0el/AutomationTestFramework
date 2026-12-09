package com.ainyl.automation.stepdefinitions.api;

import io.cucumber.java.en.Then;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.assertj.core.api.Assertions.assertThat;

/** Step validasi response yang dipakai oleh semua feature API. */
public class CommonApiSteps {

    private final ApiContext context;

    public CommonApiSteps(ApiContext context) {
        this.context = context;
    }

    @Then("the response status code should be {int}")
    public void theResponseStatusCodeShouldBe(int expectedStatus) {
        assertThat(context.getResponse().statusCode())
                .as("HTTP status code. Response body: %s", context.getResponse().asString())
                .isEqualTo(expectedStatus);
    }

    @Then("the response should match the {string} schema")
    public void theResponseShouldMatchTheSchema(String schemaName) {
        context.getResponse().then().assertThat()
                .body(matchesJsonSchemaInClasspath("schemas/" + schemaName + "-schema.json"));
    }

    @Then("the response error should be {string}")
    public void theResponseErrorShouldBe(String expectedError) {
        assertThat(context.getResponse().jsonPath().getString("error"))
                .as("error code. Response body: %s", context.getResponse().asString())
                .isEqualTo(expectedError);
    }

    @Then("the response time should be less than {int} ms")
    public void theResponseTimeShouldBeLessThan(int maxMillis) {
        assertThat(context.getResponse().time())
                .as("response time (ms)")
                .isLessThan((long) maxMillis);
    }
}
