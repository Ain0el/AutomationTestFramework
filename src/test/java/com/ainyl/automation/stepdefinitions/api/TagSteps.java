package com.ainyl.automation.stepdefinitions.api;

import com.ainyl.automation.api.client.TagApiClient;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class TagSteps {

    private final ApiContext context;
    private final TagApiClient tagApi = new TagApiClient();

    public TagSteps(ApiContext context) {
        this.context = context;
    }

    @When("I request the list of tags")
    public void iRequestTheListOfTags() {
        context.setResponse(tagApi.getTags());
    }

    @When("I request the list of tags without an app-id header")
    public void iRequestTheListOfTagsWithoutAppId() {
        context.setResponse(tagApi.getTags(null));
    }

    @Then("the tag list should not be empty")
    public void theTagListShouldNotBeEmpty() {
        List<String> tags = context.getResponse().jsonPath().getList("data", String.class);
        assertThat(tags).as("tags in response").isNotEmpty();
        assertThat(tags)
                .as("minimal ada satu tag yang berisi teks")
                .anySatisfy(tag -> assertThat(tag).isNotBlank());
    }
}
