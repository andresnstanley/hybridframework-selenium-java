package com.hybridframework;

import com.hybridframework.core.DriverManager;
import com.hybridframework.utils.ConfigReader;
import com.microsoft.playwright.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import com.hybridframework.utils.TestListener;

@Listeners({TestListener.class}) 
public class BaseTest {

    protected String engine;

    @BeforeMethod
    public void setUp() {
        engine = ConfigReader.getProperty("automation.engine");
        String browser = ConfigReader.getProperty("browser");
        String url = ConfigReader.getProperty("app.url");

        if ("selenium".equalsIgnoreCase(engine)) {
            WebDriver driver;
            switch (browser.toLowerCase()) {
                case "firefox":
                    WebDriverManager.firefoxdriver().setup();
                    driver = new FirefoxDriver();
                    break;
                case "chrome":
                default:
                    WebDriverManager.chromedriver().setup();
                    driver = new ChromeDriver();
                    break;
            }
            driver.manage().window().maximize();
            driver.get(url);
            DriverManager.setWebDriver(driver);
        } else if ("playwright".equalsIgnoreCase(engine)) {
            Playwright playwright = Playwright.create();
            BrowserType browserType;
            switch (browser.toLowerCase()) {
                case "firefox":
                    browserType = playwright.firefox();
                    break;
                case "webkit":
                    browserType = playwright.webkit();
                    break;
                case "chrome":
                default:
                    browserType = playwright.chromium();
                    break;
            }
            Browser pwBrowser = browserType.launch(new BrowserType.LaunchOptions().setHeadless(false));
            Page page = pwBrowser.newPage();
            page.navigate(url);
            DriverManager.setPlaywrightPage(page);
        } else {
            throw new IllegalArgumentException("Motor de automatización no válido: " + engine);
        }
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.cleanup();
    }
}