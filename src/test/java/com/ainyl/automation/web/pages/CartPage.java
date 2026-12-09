package com.ainyl.automation.web.pages;

import com.ainyl.automation.web.components.PlaceOrderModal;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartPage extends BasePage {

    private static final By ITEM_TITLES = By.cssSelector("#tbodyid tr.success td:nth-child(2)");
    private static final By TOTAL_PRICE = By.id("totalp");
    private static final By PLACE_ORDER_BUTTON = By.cssSelector("button[data-target='#orderModal']");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public List<String> getItemTitles() {
        return driver.findElements(ITEM_TITLES).stream()
                .map(WebElement::getText)
                .toList();
    }

    public boolean waitUntilItemListed(String productName) {
        try {
            return waitFor(d -> getItemTitles().contains(productName));
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean waitUntilItemRemoved(String productName) {
        try {
            return waitFor(d -> !getItemTitles().contains(productName));
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void removeItem(String productName) {
        click(By.xpath(String.format(
                "//tr[td[normalize-space()='%s']]//a[text()='Delete']", productName)));
    }

    public boolean waitUntilTotalIs(int expectedTotal) {
        try {
            return waitFor(d -> d.findElement(TOTAL_PRICE).getText().trim().equals(String.valueOf(expectedTotal)));
        } catch (TimeoutException e) {
            return false;
        }
    }

    public String getTotalText() {
        return driver.findElement(TOTAL_PRICE).getText();
    }

    public PlaceOrderModal placeOrder() {
        click(PLACE_ORDER_BUTTON);
        return new PlaceOrderModal(driver);
    }
}
