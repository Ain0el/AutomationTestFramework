package com.ainyl.automation.stepdefinitions.api;

import com.ainyl.automation.api.client.UserApiClient;
import com.ainyl.automation.api.model.UserPayload;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static org.assertj.core.api.Assertions.assertThat;

public class UserSteps {

    private final ApiContext context;
    private final UserApiClient userApi = new UserApiClient();

    public UserSteps(ApiContext context) {
        this.context = context;
    }

    // ---------- Given ----------

    @Given("a user exists")
    public void aUserExists() {
        UserPayload payload = UserPayload.random();
        Response response = userApi.createUser(payload);
        assertThat(response.statusCode())
                .as("Precondition gagal: user tidak bisa dibuat. Body: %s", response.asString())
                .isEqualTo(200);
        context.setLastPayload(payload);
        context.trackUser(response.jsonPath().getString("id"));
    }

    // ---------- When: create ----------

    @When("I create a user with a unique email")
    public void iCreateAUserWithAUniqueEmail() {
        createUser(UserPayload.random());
    }

    @When("I create a user without the {string} field")
    public void iCreateAUserWithoutTheField(String field) {
        createUser(UserPayload.random().without(field));
    }

    @When("I create another user with the same email")
    public void iCreateAnotherUserWithTheSameEmail() {
        String existingEmail = context.getLastPayload().email();
        createUser(UserPayload.random().withEmail(existingEmail));
    }

    private void createUser(UserPayload payload) {
        Response response = userApi.createUser(payload);
        context.setResponse(response);
        context.setLastPayload(payload);
        if (response.statusCode() == 200) {
            context.trackUser(response.jsonPath().getString("id"));
        }
    }

    // ---------- When: read ----------

    @When("I request the user by ID")
    public void iRequestTheUserById() {
        context.setResponse(userApi.getUser(context.getUserId()));
    }

    @When("I request a user with ID {string}")
    public void iRequestAUserWithId(String id) {
        context.setResponse(userApi.getUser(id));
    }

    @When("I request the user with ID {string} without an app-id header")
    public void iRequestTheUserWithoutAppId(String id) {
        context.setResponse(userApi.getUser(id, null));
    }

    @When("I request the user with ID {string} using the app-id {string}")
    public void iRequestTheUserUsingAppId(String id, String appId) {
        context.setResponse(userApi.getUser(id, appId));
    }

    // ---------- When: update & delete ----------

    @When("I update the user's first name to {string} and last name to {string}")
    public void iUpdateTheUsersName(String firstName, String lastName) {
        UserPayload update = new UserPayload(firstName, lastName, null);
        context.setResponse(userApi.updateUser(context.getUserId(), update));
    }

    @When("I delete the user")
    public void iDeleteTheUser() {
        context.setResponse(userApi.deleteUser(context.getUserId()));
    }

    // ---------- Then ----------

    @Then("the user in the response should match the request data")
    public void theUserInTheResponseShouldMatchTheRequestData() {
        JsonPath body = context.getResponse().jsonPath();
        UserPayload sent = context.getLastPayload();

        assertThat(body.getString("id")).as("id").isNotBlank();
        assertThat(body.getString("firstName")).as("firstName").isEqualTo(sent.firstName());
        assertThat(body.getString("lastName")).as("lastName").isEqualTo(sent.lastName());
        assertThat(body.getString("email")).as("email").isEqualTo(sent.email());
    }

    @Then("the response should contain the same user ID")
    public void theResponseShouldContainTheSameUserId() {
        assertThat(context.getResponse().jsonPath().getString("id"))
                .as("user id")
                .isEqualTo(context.getUserId());
    }

    @Then("the response should contain the updated name {string} and {string}")
    public void theResponseShouldContainTheUpdatedName(String firstName, String lastName) {
        JsonPath body = context.getResponse().jsonPath();
        assertThat(body.getString("firstName")).as("firstName").isEqualTo(firstName);
        assertThat(body.getString("lastName")).as("lastName").isEqualTo(lastName);
    }
}
