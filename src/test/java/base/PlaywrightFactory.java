package base;

import com.microsoft.playwright.*;

public class PlaywrightFactory {

    private static Playwright playwright;
    private static Browser browser;
    private static BrowserContext context;
    private static Page page;

    public static Page initBrowser() {
        playwright = Playwright.create();

        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false) // 🔥 HEADED MODE
                        .setSlowMo(700)
        );

        context = browser.newContext();
        page = context.newPage();
        page.setDefaultTimeout(10000);
        return page;
    }

    public static void closeBrowser() {
        if (playwright != null) {
            playwright.close();
        }
    }
}
