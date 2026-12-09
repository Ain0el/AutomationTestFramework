package com.ainyl.automation.stepdefinitions.web;

import com.ainyl.automation.web.driver.DriverFactory;
import org.openqa.selenium.WebDriver;

import java.util.ArrayList;
import java.util.List;

/**
 * Data yang dibagikan antar step dalam satu scenario (driver, akun, alert, harga).
 * Browser baru dibuka saat pertama kali dibutuhkan, dan ditutup di WebHooks.
 */
public class WebContext {

    private WebDriver driver;
    private String username;
    private String password;
    private String lastAlertText;
    private final List<Integer> addedPrices = new ArrayList<>();

    public WebDriver getDriver() {
        if (driver == null) {
            driver = DriverFactory.createDriver();
        }
        return driver;
    }

    public boolean hasDriver() {
        return driver != null;
    }

    public void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    public void setCredentials(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getLastAlertText() {
        return lastAlertText;
    }

    public void setLastAlertText(String lastAlertText) {
        this.lastAlertText = lastAlertText;
    }

    public void addPrice(int price) {
        addedPrices.add(price);
    }

    public int getAddedPricesTotal() {
        return addedPrices.stream().mapToInt(Integer::intValue).sum();
    }
}
