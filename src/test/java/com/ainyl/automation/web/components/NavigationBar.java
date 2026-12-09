package com.ainyl.automation.web.components;

import com.ainyl.automation.web.pages.BasePage;
import com.ainyl.automation.web.pages.CartPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Navbar yang tampil di semua halaman Demoblaze. */
public class NavigationBar extends BasePage {

    private static final By LOGIN_LINK = By.id("login2");
    private static final By SIGN_UP_LINK = By.id("signin2");
    private static final By LOGOUT_LINK = By.id("logout2");
    private static final By WELCOME_TEXT = By.id("nameofuser");
    private static final By CART_LINK = By.id("cartur");

    public NavigationBar(WebDriver driver) {
        super(driver);
    }

    public LoginModal openLoginModal() {
        click(LOGIN_LINK);
        return new LoginModal(driver);
    }

    public SignUpModal openSignUpModal() {
        click(SIGN_UP_LINK);
        return new SignUpModal(driver);
    }

    public CartPage openCart() {
        click(CART_LINK);
        return new CartPage(driver);
    }

    public void logout() {
        click(LOGOUT_LINK);
    }

    public String getWelcomeText() {
        return textOf(WELCOME_TEXT);
    }

    public boolean isLoginLinkDisplayed() {
        return isVisible(LOGIN_LINK);
    }
}
