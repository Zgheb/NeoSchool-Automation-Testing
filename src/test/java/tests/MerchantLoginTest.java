package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class MerchantLoginTest extends BaseTest {

    @Test
    public void merchantValidLoginTest() {

        // Create LoginPage object
        LoginPage loginPage = new LoginPage(driver);

        // Merchant login
        loginPage.loginMerchant();

        // Print current URL
        System.out.println("Current URL : "
                + driver.getCurrentUrl());

        // Validation
        Assert.assertTrue(
                loginPage.isMerchantLoginSuccessful(),
                "Merchant login failed"
        );

        System.out.println("Merchant login successful");
    }
}