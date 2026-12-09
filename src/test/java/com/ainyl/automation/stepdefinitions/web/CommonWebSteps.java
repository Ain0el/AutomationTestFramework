package com.ainyl.automation.stepdefinitions.web;

import com.ainyl.automation.web.pages.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

import static org.assertj.core.api.Assertions.assertThat;

public class CommonWebSteps {

    private final WebContext context;

    public CommonWebSteps(WebContext context) {
        this.context = context;
    }

    @Given("I open the Demoblaze home page")
    public void iOpenTheDemoblazeHomePage() {
        new HomePage(context.getDriver()).open();
    }

    @Then("I should see the alert message {string}")
    public void iShouldSeeTheAlertMessage(String expectedMessage) {
        assertThat(context.getLastAlertText())
                .as("teks alert terakhir")
                .isNotNull()
                .contains(expectedMessage);
    }

    @Then("I should be redirected to the home page")
    public void iShouldBeRedirectedToTheHomePage() {
        assertThat(new HomePage(context.getDriver()).isOnHomePage())
                .as("halaman home ditampilkan")
                .isTrue();
    }
}
