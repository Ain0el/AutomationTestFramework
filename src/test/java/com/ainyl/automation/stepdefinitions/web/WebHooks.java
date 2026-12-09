package com.ainyl.automation.stepdefinitions.web;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class WebHooks {

    private final WebContext context;

    public WebHooks(WebContext context) {
        this.context = context;
    }

    /** Kalau scenario gagal, screenshot ditempel ke report. Browser selalu ditutup. */
    @After
    public void tearDown(Scenario scenario) {
        if (!context.hasDriver()) {
            return;
        }
        try {
            if (scenario.isFailed()) {
                byte[] screenshot = ((TakesScreenshot) context.getDriver()).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", scenario.getName());
            }
        } finally {
            context.quitDriver();
        }
    }
}
