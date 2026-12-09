package com.ainyl.automation.stepdefinitions.web;

import com.ainyl.automation.web.components.NavigationBar;
import com.ainyl.automation.web.pages.CartPage;
import com.ainyl.automation.web.pages.HomePage;
import com.ainyl.automation.web.pages.ProductPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.assertj.core.api.Assertions.assertThat;

public class CartSteps {

    private final WebContext context;

    public CartSteps(WebContext context) {
        this.context = context;
    }

    @When("I add the current product to the cart")
    public void iAddTheCurrentProductToTheCart() {
        addCurrentProductToCart();
    }

    @Given("I add the product {string} to the cart")
    public void iAddTheProductToTheCart(String productName) {
        new HomePage(context.getDriver()).open().openProduct(productName);
        addCurrentProductToCart();
    }

    private void addCurrentProductToCart() {
        ProductPage productPage = new ProductPage(context.getDriver());
        int price = productPage.getPrice();
        String alertText = productPage.addToCart();
        context.addPrice(price);
        context.setLastAlertText(alertText);
    }

    @When("I open the cart page")
    public void iOpenTheCartPage() {
        new NavigationBar(context.getDriver()).openCart();
    }

    @When("I remove {string} from the cart")
    public void iRemoveFromTheCart(String productName) {
        CartPage cartPage = new CartPage(context.getDriver());
        assertThat(cartPage.waitUntilItemListed(productName))
                .as("precondition: '%s' ada di cart", productName)
                .isTrue();
        cartPage.removeItem(productName);
    }

    @Then("the cart should contain {string}")
    public void theCartShouldContain(String productName) {
        CartPage cartPage = new CartPage(context.getDriver());
        assertThat(cartPage.waitUntilItemListed(productName))
                .as("'%s' ada di cart, isi cart saat ini: %s", productName, cartPage.getItemTitles())
                .isTrue();
    }

    @Then("the cart should not contain {string}")
    public void theCartShouldNotContain(String productName) {
        CartPage cartPage = new CartPage(context.getDriver());
        assertThat(cartPage.waitUntilItemRemoved(productName))
                .as("'%s' sudah tidak ada di cart, isi cart saat ini: %s", productName, cartPage.getItemTitles())
                .isTrue();
    }

    @Then("the cart total should equal the sum of the added products")
    public void theCartTotalShouldEqualTheSumOfTheAddedProducts() {
        CartPage cartPage = new CartPage(context.getDriver());
        int expectedTotal = context.getAddedPricesTotal();
        assertThat(cartPage.waitUntilTotalIs(expectedTotal))
                .as("total di cart seharusnya %d, tampil: %s", expectedTotal, cartPage.getTotalText())
                .isTrue();
    }
}
