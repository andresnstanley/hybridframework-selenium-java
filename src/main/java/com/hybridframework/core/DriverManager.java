package com.hybridframework.core;

import com.microsoft.playwright.Page;
import org.openqa.selenium.WebDriver;

public class DriverManager {

    private static final ThreadLocal<WebDriver> webDriverThreadLocal = new ThreadLocal<>();
    private static final ThreadLocal<Page> playwrightPageThreadLocal = new ThreadLocal<>();

    public static WebDriver getWebDriver() {
        return webDriverThreadLocal.get();
    }

    public static void setWebDriver(WebDriver driver) {
        webDriverThreadLocal.set(driver);
    }

    public static Page getPlaywrightPage() {
        return playwrightPageThreadLocal.get();
    }

    public static void setPlaywrightPage(Page page) {
        playwrightPageThreadLocal.set(page);
    }
    
    public static void cleanup() {
        if (webDriverThreadLocal.get() != null) {
            webDriverThreadLocal.get().quit();
            webDriverThreadLocal.remove();
        }
        if (playwrightPageThreadLocal.get() != null) {
            playwrightPageThreadLocal.get().context().browser().close();
            playwrightPageThreadLocal.remove();
        }
    }
}