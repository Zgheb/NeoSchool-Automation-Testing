package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

import pages.BNPLPage;
import pages.HomePage;
import pages.LoginPage;

public class BNPLEcheancierTest
        extends BaseTest {

    @Test
    public void verifyBNPLEcheancierTest() {

        // ===== Login =====

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.loginMerchant();

        System.out.println(
                "Merchant login successful"
        );

        // ===== Navigation =====

        HomePage homePage =
                new HomePage(driver);

        homePage.openTransactionBNPLMenu();

        homePage.clickNewBNPLTransaction();

        // ===== BNPL Page =====

        BNPLPage bnplPage =
                new BNPLPage(driver);

        Assert.assertTrue(
                bnplPage.isBNPLFormLoaded(),
                "BNPL form not loaded"
        );

        // ===== Fill form =====

        bnplPage.fillValidBNPLForm();

        System.out.println(
                "BNPL form filled successfully"
        );

        // ===== Verify échéancier =====

        Assert.assertTrue(
                bnplPage.isEcheancierGenerated(),
                "Échéancier non généré"
        );

        int rows =
                bnplPage.getNombreEcheancierRows();

        System.out.println(
                "Nombre échéances : "
                        + rows
        );

        Assert.assertEquals(
                rows,
                6,
                "Nombre échéances incorrect"
        );

        // ===== Verify montant global =====

        String montantGlobal =
                bnplPage.getMontantGlobal();

        System.out.println(
                "Montant global : "
                        + montantGlobal
        );

        Assert.assertFalse(
                montantGlobal.isEmpty(),
                "Montant global vide"
        );

        System.out.println(
                "BNPL échéancier test passed"
        );
    }
}