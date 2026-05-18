package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

import pages.BNPLPage;
import pages.HomePage;
import pages.LoginPage;

public class MerchantNavigationTest extends BaseTest {

    @Test
    public void navigateToBNPLFormTest() {

        // Login page
        LoginPage loginPage =
                new LoginPage(driver);

        // Merchant login
        loginPage.loginMerchant();

        System.out.println(
                "Merchant login successful"
        );

        // Home page
        HomePage homePage =
                new HomePage(driver);

        // Open Transactions BNPL menu
        homePage.openTransactionBNPLMenu();

        // Click Nouvelle transaction BNPL
        homePage.clickNewBNPLTransaction();

        // Print current URL
        System.out.println(
                "Current URL : "
                        + driver.getCurrentUrl()
        );

        // BNPL page
        BNPLPage bnplPage =
                new BNPLPage(driver);

        // Verify form loaded
        Assert.assertTrue(
                bnplPage.isBNPLFormLoaded(),
                "BNPL form not loaded"
        );

        System.out.println(
                "BNPL navigation test passed"
        );
    }
}