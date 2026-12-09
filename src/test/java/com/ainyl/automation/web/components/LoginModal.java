package com.ainyl.automation.web.components;

import com.ainyl.automation.web.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginModal extends BasePage {

    private static final By USERNAME = By.id("loginusername");
    private static final By PASSWORD = By.id("loginpassword");
    private static final By LOGIN_BUTTON = By.cssSelector("#logInModal button[onclick='logIn()']");

    public LoginModal(WebDriver driver) {
        super(driver);
    }

    /** Login berhasil: modal tertutup dan nama user tampil di navbar (tidak ada alert). */
    public void login(String username, String password) {
        fillAndSubmit(username, password);
    }

    /** Login gagal: Demoblaze menampilkan alert, teksnya dikembalikan. */
    public String loginExpectingAlert(String username, String password) {
        fillAndSubmit(username, password);
        return acceptAlert();
    }

    private void fillAndSubmit(String username, String password) {
        type(USERNAME, username);
        type(PASSWORD, password);
        click(LOGIN_BUTTON);
    }
}
