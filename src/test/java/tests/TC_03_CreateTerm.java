package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.TermsPage;
import pages.AcademicYearPage;

public class TC_03_CreateTerm extends BaseTest {

    @Test
    public void createTermTest() {

        LoginPage login = new LoginPage(driver);
        TermsPage terms = new TermsPage(driver);
        AcademicYearPage academic = new AcademicYearPage(driver);

        test = extent.createTest("TC03 - Créer un trimestre");

        // 🔐 Login
        login.openUrl();
        login.enterSchoolCode("neoschool");
        login.enterEmail("admin@neoschool.test");
        login.enterPassword("edupassword!");
        login.clickLogin();

        // 🔥 Prérequis TC09
        academic.goToAcademicYears();
        academic.setAcademicYearAsCurrent("2027/2028");

        // 📂 Aller à Terms
        test.info("Accéder à Terms");
        terms.goToTerms();

        // ➕ Nouveau trimestre
        test.info("Cliquer New Terms");
        terms.clickNewTerm();

        // 📝 Remplir formulaire
        test.info("Remplir les champs");
        terms.fillTermForm(
            "Premier Trimestre",
            "Premier trimestre de l'année académique 2027/2028",
            "15/09/2027"
        );

        // 🔍 Vérifier auto End Date
        test.info("Vérifier date fin auto");//les message plus claire comme resultat attendut
        String endDate = terms.getEndDateValue();
        Assert.assertTrue(
            endDate.contains("15/12/2027"),
            "❌ End date incorrecte"
        );

        // ✅ Créer
        test.info("Cliquer Create");
        terms.clickCreate();

        // 🔍 Vérifications
        test.info("Vérifier message Created");
        Assert.assertTrue(
            terms.isCreatedMessageDisplayed(),
            "❌ Message Created non affiché"
        );

        test.info("Vérifier présence du trimestre");
        Assert.assertTrue(
            terms.isTermPresent("Premier Trimestre"),
            "❌ Le trimestre n'est pas dans la liste"
        );
    }
}