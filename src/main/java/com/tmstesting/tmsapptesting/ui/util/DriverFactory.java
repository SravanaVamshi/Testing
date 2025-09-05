package com.tmstesting.tmsapptesting.ui.util;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class DriverFactory {

    private static final ThreadLocal<WebDriver> tldriver = new ThreadLocal<>();

    public static WebDriver getDriver() {
        return tldriver.get();
    }

    public static WebDriver initdriver(String browser) {
        if(browser == null){
            browser = "chrome";
        }
        else{
            WebDriver driver;
            switch (browser.toLowerCase()) {
                case "chrome":
                    WebDriverManager.chromedriver().setup();
                    driver = new ChromeDriver();

                    break;

                case "edge":
                case "microsoft edge":
                    WebDriverManager.edgedriver().setup();
                    driver = new EdgeDriver();
                    break;

                default:
                    throw new IllegalArgumentException("browser not supported " + browser);
            }
            driver.manage().window().maximize();
            tldriver.set(driver);
        }
        return getDriver();
    }

    public static void quitdriver() {
        WebDriver toCloseDriver = tldriver.get();
        if(toCloseDriver != null){
            toCloseDriver.quit();
            tldriver.remove();
        }
    }
}
