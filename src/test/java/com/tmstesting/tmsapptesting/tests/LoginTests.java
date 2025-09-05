package com.tmstesting.tmsapptesting.tests;

import com.tmstesting.tmsapptesting.ui.pages.OtpService;
import com.tmstesting.tmsapptesting.ui.pages.TMSDashBoard;
import com.tmstesting.tmsapptesting.ui.util.BaseClass;
import com.tmstesting.tmsapptesting.ui.util.TestListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.context.support.SpringBeanAutowiringSupport;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.tmstesting.tmsapptesting.ui.pages.LoginPage;

@Listeners(TestListener.class)
@SpringBootTest
public class LoginTests extends BaseClass {

    @Autowired
    private OtpService otpService;

    @BeforeClass
    public void initSpring() {
        // Let Spring inject the dependencies manually
        SpringBeanAutowiringSupport.processInjectionBasedOnCurrentContext(this);
    }


    @Test(groups = {"initialization","sanity","regression"})
    public void testValidLogin() {
        LoginPage login = new LoginPage(driver);
        login.open();
        login.login("vamshikstest1436@gmail.com");
        Assert.assertTrue(login.isPageLoaded(), "Login page should show OTP input for valid user");
    }
    @Test(groups = {"initialization","sanity","regression"})
    public void testInvalidLogin() {
        LoginPage login = new LoginPage(driver);
        login.open();
        login.login("abcdefg@gmail.com");
        Assert.assertFalse(login.isPageLoaded(), "Invalid user should not see OTP input");
    }

    @Test(groups = {"initialization","sanity","regression"})
    public void testOtp() {
        LoginPage login = new LoginPage(driver);
        TMSDashBoard dashboard = new TMSDashBoard(driver);
        login.open();
        login.login("vamshikstest1436@gmail.com");

        String otp = otpService.getOTPFromDatabase("vamshikstest1436@gmail.com");
        Assert.assertNotNull(otp, "OTP should not be null");

        login.enterOtp(otp);
        Assert.assertTrue(dashboard.isPageLoaded(), "Dashboard should load after entering valid OTP");
    }
}
