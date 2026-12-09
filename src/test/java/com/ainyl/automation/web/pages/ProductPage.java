package com.ainyl.automation.web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ProductPage extends BasePage {

    private static final By NAME = By.cssSelector("h2.name");
    private static final By PRICE = By.cssSelector("h3.price-container");
    private static final By ADD_TO_CART_BUTTON = By.cssSelector("a[onclick^='addToCart']");

    private static final Pattern PRICE_PATTERN = Pattern.compile("\\$(\\d+)");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public String getName() {
        return textOf(NAME);
    }

    /** Contoh teks di web: "$360 *includes tax". */
    public String getPriceText() {
        return textOf(PRICE);
    }

    public int getPrice() {
        String priceText = getPriceText();
        Matcher matcher = PRICE_PATTERN.matcher(priceText);
        if (!matcher.find()) {
            throw new IllegalStateException("Format harga tidak dikenali: " + priceText);
        }
        return Integer.parseInt(matcher.group(1));
    }

    /** Add to cart memunculkan alert "Product added", teksnya dikembalikan. */
    public String addToCart() {
        click(ADD_TO_CART_BUTTON);
        return acceptAlert();
    }
}
