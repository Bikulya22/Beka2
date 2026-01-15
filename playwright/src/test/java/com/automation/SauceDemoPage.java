package com.automation;

import com.microsoft.playwright.*;

import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Random;

public class SauceDemoPage {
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

        Random random = new Random();
        int num = random.nextInt();

        page.screenshot(new Page.ScreenshotOptions()
                .setFullPage(true)
                .setMask(Arrays.asList(usernameInput, passwordInput))
                        .setMaskColor("Grey")
                .setPath(Paths.get("./target/screenshot" + num + ".png"))
        );
        playwright.close();

    }
}