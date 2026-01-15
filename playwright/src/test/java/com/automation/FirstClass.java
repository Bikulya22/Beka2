package com.automation;

import com.microsoft.playwright.*;

public class FirstClass {
    public static void main(String[] args) {
        Playwright playwright = Playwright.create();
        Browser browser =   playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );
        BrowserContext context = browser.newContext();
        Page page = context.newPage();
        page.navigate("https://www.saucedemo.com/");
        playwright.close();

    }
}
