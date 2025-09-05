package com.tmstesting.tmsapptesting.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TMSDashBoard {

    private WebDriver driver;
    private WebDriverWait wait;

    private By dashboardTitle = By.xpath("//h1[contains(text(), 'Task Management')]");

    public TMSDashBoard(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public boolean isPageLoaded() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardTitle)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }
}
