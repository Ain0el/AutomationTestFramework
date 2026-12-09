package com.ainyl.automation.web.components;

import com.ainyl.automation.web.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignUpModal extends BasePage {

    private static final By USERNAME = By.id("sign-username");
    private static final By PASSWORD = By.id("sign-password");
    private static final By SIGN_UP_BUTTON = By.cssSelector("#signInModal button[onclick='register()']");

    public SignUpModal(WebDriver driver) {
        super(driver);
    }

    /** Sign up selalu memunculkan alert (berhasil maupun gagal), jadi teks alert dikembalikan. */
    public String signUp(String username, String password) {
        type(USERNAME, username);
        type(PASSWORD, password);
        click(SIGN_UP_BUTTON);
        return acceptAlert();
    }
}
