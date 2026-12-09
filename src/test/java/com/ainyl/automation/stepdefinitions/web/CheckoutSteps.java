package com.ainyl.automation.stepdefinitions.web;

import com.ainyl.automation.web.components.PlaceOrderModal;
import com.ainyl.automation.web.pages.CartPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class CheckoutSteps {

    private final WebContext context;

    public CheckoutSteps(WebContext context) {
        this.context = context;
    }

    @When("I place an order with the following details")
    public void iPlaceAnOrderWithTheFollowingDetails(DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps().get(0);

        CartPage cartPage = new CartPage(context.getDriver());
        int expectedTotal = context.getAddedPricesTotal();
        // tunggu isi cart selesai dimuat sebelum order, kalau tidak Amount bisa 0
        assertThat(cartPage.waitUntilTotalIs(expectedTotal))
                .as("total cart seharusnya %d sebelum order, tampil: %s", expectedTotal, cartPage.getTotalText())
                .isTrue();

        PlaceOrderModal orderModal = cartPage.placeOrder();
        orderModal.fillForm(
                data.get("name"),
                data.get("country"),
                data.get("city"),
                data.get("card"),
                data.get("month"),
                data.get("year"));
        orderModal.purchase();
    }

    @When("I place an order without filling the form")
    public void iPlaceAnOrderWithoutFillingTheForm() {
        PlaceOrderModal orderModal = new CartPage(context.getDriver()).placeOrder();
        context.setLastAlertText(orderModal.purchaseExpectingAlert());
    }

    @Then("I should see the purchase confirmation {string}")
    public void iShouldSeeThePurchaseConfirmation(String expectedTitle) {
        String title = new PlaceOrderModal(context.getDriver()).getConfirmationTitle();
        assertThat(title).isEqualTo(expectedTitle);
    }

    @Then("the order amount should equal the sum of the added products")
    public void theOrderAmountShouldEqualTheSumOfTheAddedProducts() {
        String details = new PlaceOrderModal(context.getDriver()).getConfirmationDetails();
        assertThat(details).contains("Amount: " + context.getAddedPricesTotal() + " USD");
    }

    @When("I confirm the purchase")
    public void iConfirmThePurchase() {
        new PlaceOrderModal(context.getDriver()).confirm();
    }

    @Then("the purchase confirmation should be closed")
    public void thePurchaseConfirmationShouldBeClosed() {
        assertThat(new PlaceOrderModal(context.getDriver()).isConfirmationClosed())
                .as("dialog konfirmasi tertutup setelah klik OK")
                .isTrue();
    }
}