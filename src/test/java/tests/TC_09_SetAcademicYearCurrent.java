package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.AcademicYearPage;
import pages.LoginPage;

public class TC_09_SetAcademicYearCurrent extends BaseTest {

    @Test
    public void SuiteDeTest9() {

        LoginPage login = new LoginPage(driver);
        AcademicYearPage academic = new AcademicYearPage(driver);

        test = extent.createTest("TC009 - Définir une année académique comme courante");

        // 🔐 Login
        test.info("Ouvrir NeoSchool");
        login.openUrl();

        test.info("Entrer School Code");
        login.enterSchoolCode("neoschool");

        test.info("Entrer Email");
        login.enterEmail("admin@neoschool.test");

        test.info("Entrer Password");
        login.enterPassword("edupassword!");

        test.info("Cliquer Login");
        login.clickLogin();

        // 📂 Navigation
        test.info("Accéder à Academic Years");
        academic.goToAcademicYears();

        // 🔥 ACTION PRINCIPALE
        test.info("Définir 2026/2027 comme année courante");
        academic.setAcademicYearAsCurrent("2026/2027");

        // 🔍 Vérifications
        test.info("Vérifier message succès");
        Assert.assertTrue(
            academic.isSwitchSuccessDisplayed(),
            "❌ Le message de succès ne s'affiche pas"
        );

        test.info("Vérifier bannière verte");
        Assert.assertTrue(
            academic.isBannerDisplayed("2026/2027"),
            "❌ La bannière ne contient pas l'année 2026/2027"
        );
    }
}