package com.ainyl.automation.web.components;

import com.ainyl.automation.web.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class PlaceOrderModal extends BasePage {

    private static final By NAME = By.id("name");
    private static final By COUNTRY = By.id("country");
    private static final By CITY = By.id("city");
    private static final By CARD = By.id("card");
    private static final By MONTH = By.id("month");
    private static final By YEAR = By.id("year");
    private static final By PURCHASE_BUTTON = By.cssSelector("#orderModal button[onclick='purchaseOrder()']");

    private static final By CONFIRMATION_TITLE = By.cssSelector(".sweet-alert h2");
    private static final By CONFIRMATION_DETAILS = By.cssSelector(".sweet-alert p");
    private static final By CONFIRMATION_OK_BUTTON = By.cssSelector(".sweet-alert button.confirm");

    public PlaceOrderModal(WebDriver driver) {
        super(driver);
    }

    public void fillForm(String name, String country, String city, String card, String month, String year) {
        type(NAME, name);
        type(COUNTRY, country);
        type(CITY, city);
        type(CARD, card);
        type(MONTH, month);
        type(YEAR, year);
    }

    public void purchase() {
        click(PURCHASE_BUTTON);
    }

    /** Dipakai kalau form kosong: Demoblaze menampilkan alert validasi. */
    public String purchaseExpectingAlert() {
        click(PURCHASE_BUTTON);
        return acceptAlert();
    }

    public String getConfirmationTitle() {
        return textOf(CONFIRMATION_TITLE);
    }

    public String getConfirmationDetails() {
        return textOf(CONFIRMATION_DETAILS);
    }

    public void confirm() {
        click(CONFIRMATION_OK_BUTTON);
    }

    /** Setelah klik OK, dialog konfirmasi harus hilang dari layar. */
    public boolean isConfirmationClosed() {
        try {
            return wait.until(ExpectedConditions.invisibilityOfElementLocated(CONFIRMATION_TITLE));
        } catch (TimeoutException e) {
            return false;
        }
    }
}