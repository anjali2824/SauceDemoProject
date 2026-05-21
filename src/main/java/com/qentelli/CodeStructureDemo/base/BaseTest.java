package com.qentelli.CodeStructureDemo.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.qentelli.CodeStructureDemo.utils.ConfigReader;

public class BaseTest {

    protected static WebDriver driver;

    @BeforeSuite
    public void setup() {

        ConfigReader.loadConfig();

        String browser = ConfigReader.getProperty("browser");
        String url = ConfigReader.getProperty("url");
        int implicitWait =
                Integer.parseInt(ConfigReader.getProperty("implicitWait"));

        if (browser.equalsIgnoreCase("chrome")) {

            ChromeOptions options = new ChromeOptions();

            options.addArguments("--disable-notifications");
            options.addArguments("--disable-popup-blocking");
            options.addArguments("--disable-save-password-bubble");
            options.addArguments("--incognito");

            driver = new ChromeDriver(options);
        }

        driver.manage().window().maximize();
        driver.manage().timeouts()
              .implicitlyWait(Duration.ofSeconds(implicitWait));

        driver.get(url);
    }

    @AfterSuite
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
    public static WebDriver getDriver() {
        return driver;
    }
}