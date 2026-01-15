package com.automation;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.SelectOption;

public class SelectDropdownValue {
    public static void main(String[] args) {
        Playwright playwright = Playwright.create();
        Browser browser =   playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );
        BrowserContext context = browser.newContext();
        Page page = context.newPage();
        page.navigate("https://www.ebay.com/");

        Locator catDropdown = page.locator("//select[@id='gh-cat']");

        catDropdown.selectOption("Books");
        page.waitForTimeout(3000);
        catDropdown.selectOption(new SelectOption().setIndex(10));
        page.waitForTimeout(3000);
        catDropdown.selectOption(new SelectOption().setValue("11700"));
        page.waitForTimeout(3000);
        playwright.close();

    }
}
