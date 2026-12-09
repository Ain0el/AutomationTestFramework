package com.ainyl.automation.stepdefinitions.web;

import com.ainyl.automation.web.pages.HomePage;
import com.ainyl.automation.web.pages.ProductPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.assertj.core.api.Assertions.assertThat;

public class ProductSteps {

    private final WebContext context;

    public ProductSteps(WebContext context) {
        this.context = context;
    }

    @When("I select the {string} category")
    public void iSelectTheCategory(String category) {
        new HomePage(context.getDriver()).selectCategory(category);
    }

    @Then("the product list should contain {string}")
    public void theProductListShouldContain(String productName) {
        HomePage homePage = new HomePage(context.getDriver());
        assertThat(homePage.waitUntilProductListed(productName))
                .as("produk '%s' tampil di daftar, daftar saat ini: %s", productName, homePage.getProductTitles())
                .isTrue();
    }

    @When("I open the product {string}")
    public void iOpenTheProduct(String productName) {
        new HomePage(context.getDriver()).openProduct(productName);
    }

    @Then("the product page should show the name {string} and a price containing {string}")
    public void theProductPageShouldShowTheNameAndPrice(String expectedName, String expectedPrice) {
        ProductPage productPage = new ProductPage(context.getDriver());
        assertThat(productPage.getName()).isEqualTo(expectedName);
        assertThat(productPage.getPriceText()).contains(expectedPrice);
    }
}
