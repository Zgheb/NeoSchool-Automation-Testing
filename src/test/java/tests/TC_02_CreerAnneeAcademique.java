package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.AcademicYearPage;
import pages.LoginPage;

public class TC_02_CreerAnneeAcademique extends BaseTest {

    @Test
    public void SuiteDeTest2() {

        LoginPage login = new LoginPage(driver);
        AcademicYearPage academic = new AcademicYearPage(driver);

        test = extent.createTest("TC002 - Créer une année académique");
////////les variables!!
        test.info("Login");
        login.enterSchoolCode("neoschool");
        login.enterEmail("admin@neoschool.test");
        login.enterPassword("edupassword!");
        login.clickLogin();

        try { Thread.sleep(3000); } catch (Exception e) {}////eviter thread

        test.info("Menu Academic Years");
        academic.goToAcademicYears();

        test.info("New");
        academic.clickNew();

        test.info("Select Academic Year");
        academic.selectAcademicYear("2026/2027");

        test.info("Enter details");
        academic.enterDetails("Test automatisé");

        test.info("Uncheck import");
        academic.uncheckImport();

        test.info("Click Create");
        academic.clickCreate();

        test.info("Verify success message");
        Assert.assertTrue(academic.isSuccessDisplayed());
    }
}