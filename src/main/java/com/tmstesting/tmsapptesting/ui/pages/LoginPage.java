package com.tmstesting.tmsapptesting.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By username = By.xpath("//*[@id='mat-input-0']");
    private By loginBtn = By.xpath("//*[@class='mdc-button__label']");
    private By otp = By.xpath("//*[@id='mat-input-6']");
    private By otpSignInBtn = By.xpath("//*[@class='mdc-button__label']");


    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public void open() {
        //  driver.get("http://69.216.19.140/tms/#/register-login");
        //  driver.get("http://10.10.0.200/tms/#/register-login");
        driver.get("http://localhost:4200/#/register-login");
    }

    public void login(String user) {
        driver.findElement(username).sendKeys(user);
        driver.findElement(loginBtn).click();

    }
    public boolean isPageLoaded() {
        //return driver.findElement(otp).isSelected();
        try {
          //  WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='mat-input-6']")));
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(otp));
            return element.isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }
    public void enterOtp(String otpCode) {
        driver.findElement(otp).sendKeys(otpCode);
        driver.findElement(otpSignInBtn).click();
    }
}
