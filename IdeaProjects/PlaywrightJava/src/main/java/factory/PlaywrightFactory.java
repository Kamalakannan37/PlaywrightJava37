package factory;


import com.microsoft.playwright.*;

import java.nio.file.Paths;

public class PlaywrightFactory {

    private static ThreadLocal<Playwright> playwright = new ThreadLocal<>();
    private static ThreadLocal<Browser> browser = new ThreadLocal<>();
    private static ThreadLocal<Page> page = new ThreadLocal<>();

    public static Page initBrowser(String browserName) {

        playwright.set(Playwright.create());

        BrowserType.LaunchOptions options =
                new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(700);

        switch (browserName.toLowerCase()) {
            case "firefox":
                browser.set(playwright.get().firefox().launch(options));
                break;

            case "chromium":
            default:
                browser.set(playwright.get().chromium().launch(options));
        }

       // BrowserContext context = browser.get().newContext();
        BrowserContext context = browser.get().newContext(
                new Browser.NewContextOptions()
                        .setViewportSize(null)
                        .setRecordVideoDir(Paths.get("videos/"))
                        .setRecordVideoSize(1280, 720)
        );
        page.set(context.newPage());

        System.out.println(
                "Browser: " + browserName +
                        " | Thread ID: " + Thread.currentThread().getId()
        );

        return page.get();
    }

    public static Page getPage() {
        return page.get();
    }

    public static void closeBrowser() {
        page.get().context().browser().close();
        playwright.get().close();
    }
}
