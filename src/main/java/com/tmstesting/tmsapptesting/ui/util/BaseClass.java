package com.tmstesting.tmsapptesting.ui.util;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseClass {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = DriverFactory.initdriver("chrome");
        //driver = DriverFactory.initdriver("edge");
    }

    @AfterMethod
    public void tearDown() {
        try {
            ExtentManager.getInstance().flush();
        } catch (Exception e) {
            System.err.println("Error flushing ExtentReports: " + e.getMessage());
        }
        DriverFactory.quitdriver();
        driver = null;
    }

}
