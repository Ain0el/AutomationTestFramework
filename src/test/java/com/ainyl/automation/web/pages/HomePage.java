package com.ainyl.automation.web.pages;

import com.ainyl.automation.support.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class HomePage extends BasePage {

    private static final By PRODUCT_TITLES = By.cssSelector("#tbodyid .card-title a");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open() {
        driver.get(ConfigReader.get("web.base.url"));
        waitVisible(PRODUCT_TITLES);
        return this;
    }

    public void selectCategory(String category) {
        click(By.xpath(String.format("//a[@id='itemc' and normalize-space()='%s']", category)));
    }

    public List<String> getProductTitles() {
        return driver.findElements(PRODUCT_TITLES).stream()
                .map(WebElement::getText)
                .toList();
    }

    /** Daftar produk dimuat ulang lewat AJAX setelah kategori dipilih, jadi perlu ditunggu. */
    public boolean waitUntilProductListed(String productName) {
        try {
            return waitFor(d -> getProductTitles().contains(productName));
        } catch (TimeoutException e) {
            return false;
        }
    }

    public ProductPage openProduct(String productName) {
        click(By.xpath(String.format(
                "//div[@id='tbodyid']//a[contains(@class,'hrefch') and normalize-space()='%s']", productName)));
        return new ProductPage(driver);
    }

    public boolean isOnHomePage() {
        try {
            return wait.until(ExpectedConditions.urlContains("index.html"));
        } catch (TimeoutException e) {
            return false;
        }
    }
}
