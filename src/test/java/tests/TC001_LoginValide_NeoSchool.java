package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.AcademicYearPage;
import pages.LoginPage;

public class TC001_LoginValide_NeoSchool extends BaseTest {

    @Test
    public void SuiteDeTest2() {

        LoginPage login = new LoginPage(driver);
        AcademicYearPage academic = new AcademicYearPage(driver);

        test = extent.createTest("TC002 - Créer une année académique");

        // 🔐 Login
        test.info("Ouvrir la page NeoSchool");
        login.openUrl();

        test.info("Entrer School Code valide");
        login.enterSchoolCode("neoschool");

        test.info("Entrer Email valide");
        login.enterEmail("admin@neoschool.test");

        test.info("Entrer Password valide");
        login.enterPassword("edupassword!");

        test.info("Cliquer sur Login");
        login.clickLogin();

        try { Thread.sleep(3000); } catch (Exception e) {}

        // 📂 Navigation
        test.info("Accéder au menu Academic Years");
        academic.goToAcademicYears();

        test.info("Cliquer sur bouton New");
        academic.clickNew();

        // ✍️ Saisie
        test.info("Sélectionner Academic Year");
        academic.selectAcademicYear("2026/2027");

        test.info("Saisir détails");
        academic.enterDetails("Année académique test automatisé");

        test.info("Décocher Import Data");
        academic.uncheckImport();

        // ✅ CREATE
        test.info("Cliquer sur Create");
        academic.clickCreate();

        // ⏳ attendre message
        try { Thread.sleep(3000); } catch (Exception e) {}

        // 🔍 Vérifier message succès
        test.info("Vérifier message de succès");
        Assert.assertTrue(
            academic.isSuccessDisplayed(),
            "Le message 'Academic Year has been created successfully' doit s'afficher"
        );

        // 🔍 Vérifier ajout dans la liste
        test.info("Vérifier que l'année académique est ajoutée dans la liste");
        Assert.assertTrue(
            driver.getPageSource().contains("2026/2027"),
            "L'année académique doit apparaître dans la liste"
        );
    }
}