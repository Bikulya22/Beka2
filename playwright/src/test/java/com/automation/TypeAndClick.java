package com.automation;

import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class TypeAndClick {
    public static void main(String[] args) {
        Playwright playwright = Playwright.create();
        Browser browser =   playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );
        BrowserContext context = browser.newContext();
        Page page = context.newPage();
        page.navigate("https://www.saucedemo.com/");

        Locator usernameInput = page.getByPlaceholder("Username");
        Locator passwordInput = page.getByPlaceholder("Password");
        Locator signInBtn = page.locator("//input[@id='login-button']");

        usernameInput.fill("standard_user");
        passwordInput.fill("secret_sauce");
        signInBtn.click();

        Locator shoppingCartIcon = page.locator(".shopping_cart_link");
        PlaywrightAssertions.assertThat(shoppingCartIcon).isVisible();
        playwright.close();
    }
}
