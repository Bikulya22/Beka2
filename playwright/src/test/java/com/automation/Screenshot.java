package com.automation;

import com.microsoft.playwright.*;

import java.nio.file.Paths;
import java.util.Random;

public class Screenshot {
    public static void main(String[] args) {
        Playwright playwright = Playwright.create();
        Browser browser =   playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );
        BrowserContext context = browser.newContext();
        Page page = context.newPage();
        page.navigate("https://www.ebay.com/");

        Random random = new Random();
        int num = random.nextInt();

        page.screenshot(new Page.ScreenshotOptions()
                .setFullPage(true)
                .setPath(Paths.get("./target/screenshot" + num + ".png"))
        );
        playwright.close();

    }
}
