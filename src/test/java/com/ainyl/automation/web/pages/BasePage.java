package com.ainyl.automation.web.pages;

import com.ainyl.automation.support.ConfigReader;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/** Class dasar untuk semua page dan component: berisi helper explicit wait. */
public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getInt("web.timeout.seconds")));
        this.wait.ignoring(StaleElementReferenceException.class, ElementClickInterceptedException.class);
    }

    protected <T> T waitFor(ExpectedCondition<T> condition) {
        return wait.until(condition);
    }

    protected WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        this.<Boolean>waitFor(d -> {
            WebElement element = d.findElement(locator);
            if (!element.isDisplayed() || !element.isEnabled()) {
                return null;
            }
            element.click();
            return true;
        });
    }

    protected void type(By locator, String text) {
        WebElement element = waitVisible(locator);
        element.clear();
        if (text != null && !text.isEmpty()) {
            element.sendKeys(text);
        }
    }

    /** Menunggu elemen tampil DAN teksnya sudah terisi (banyak konten Demoblaze dimuat lewat AJAX). */
    protected String textOf(By locator) {
        return this.<String>waitFor(d -> {
            WebElement element = d.findElement(locator);
            String text = element.getText();
            return element.isDisplayed() && !text.isBlank() ? text : null;
        });
    }

    protected boolean isVisible(By locator) {
        try {
            waitVisible(locator);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /** Menunggu JavaScript alert muncul, mengambil teksnya, lalu menekan OK. */
    public String acceptAlert() {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String text = alert.getText();
        alert.accept();
        return text;
    }
}
