package com.ainyl.automation.stepdefinitions.web;

import com.ainyl.automation.support.TestDataGenerator;
import com.ainyl.automation.web.components.NavigationBar;
import com.ainyl.automation.web.pages.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.assertj.core.api.Assertions.assertThat;

public class AuthenticationSteps {

    private final WebContext context;

    public AuthenticationSteps(WebContext context) {
        this.context = context;
    }

    // ---------- sign up ----------

    @When("I sign up with a new random username and password")
    public void iSignUpWithANewRandomUsernameAndPassword() {
        String username = TestDataGenerator.randomUsername();
        String password = TestDataGenerator.defaultPassword();
        signUp(username, password);
        context.setCredentials(username, password);
    }

    @Given("a registered user exists")
    public void aRegisteredUserExists() {
        String username = TestDataGenerator.randomUsername();
        String password = TestDataGenerator.defaultPassword();
        signUp(username, password);
        assertThat(context.getLastAlertText())
                .as("precondition: sign up harus berhasil")
                .contains("Sign up successful");
        context.setCredentials(username, password);
        // muat ulang halaman supaya modal sign up tertutup bersih
        new HomePage(context.getDriver()).open();
    }

    @When("I try to sign up again with the same username")
    public void iTryToSignUpAgainWithTheSameUsername() {
        signUp(context.getUsername(), context.getPassword());
    }

    private void signUp(String username, String password) {
        NavigationBar navbar = new NavigationBar(context.getDriver());
        String alertText = navbar.openSignUpModal().signUp(username, password);
        context.setLastAlertText(alertText);
    }

    // ---------- login ----------

    @When("I log in with the registered credentials")
    public void iLogInWithTheRegisteredCredentials() {
        new NavigationBar(context.getDriver())
                .openLoginModal()
                .login(context.getUsername(), context.getPassword());
    }

    @When("I try to log in with the registered username and password {string}")
    public void iTryToLogInWithTheRegisteredUsernameAndPassword(String password) {
        logInExpectingAlert(context.getUsername(), password);
    }

    @When("I try to log in with username {string} and password {string}")
    public void iTryToLogInWithUsernameAndPassword(String username, String password) {
        logInExpectingAlert(username, password);
    }

    private void logInExpectingAlert(String username, String password) {
        String alertText = new NavigationBar(context.getDriver())
                .openLoginModal()
                .loginExpectingAlert(username, password);
        context.setLastAlertText(alertText);
    }

    @Then("I should see the welcome message for the registered user")
    public void iShouldSeeTheWelcomeMessageForTheRegisteredUser() {
        String welcomeText = new NavigationBar(context.getDriver()).getWelcomeText();
        assertThat(welcomeText).isEqualTo("Welcome " + context.getUsername());
    }

    // ---------- logout ----------

    @When("I log out")
    public void iLogOut() {
        new NavigationBar(context.getDriver()).logout();
    }

    @Then("I should see the login link")
    public void iShouldSeeTheLoginLink() {
        assertThat(new NavigationBar(context.getDriver()).isLoginLinkDisplayed())
                .as("link Log in tampil setelah logout")
                .isTrue();
    }
}
