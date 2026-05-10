package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.AcademicYearPage;
import pages.LevelsPage;
import pages.LoginPage;

public class TC_06_CreateLevel extends BaseTest {

    @Test
    public void createLevelTest() {

        LoginPage login = new LoginPage(driver);
        AcademicYearPage academic = new AcademicYearPage(driver);
        LevelsPage levels = new LevelsPage(driver);

        test = extent.createTest("TC06 - Create Level");

        // ================= LOGIN =================

        test.info("Login");

        login.openUrl();
        login.enterSchoolCode("neoschool");
        login.enterEmail("admin@neoschool.test");
        login.enterPassword("edupassword!");
        login.clickLogin();

        // ================= ACADEMIC YEAR =================

        test.info("Set Academic Year");

        academic.goToAcademicYears();
        academic.setAcademicYearAsCurrent("2027/2028");

        try {
            Thread.sleep(3000);
        } catch (Exception e) {}

        // ================= OPEN LEVELS =================

        test.info("Open Levels");

        levels.goToLevels();

        test.info("Click New Levels");

        levels.clickNewLevel();

        // =====================================================
        // STEP 1 : EMPTY FIELD
        // =====================================================

        test.info("Leave Name empty");

        levels.enterLevelName("");

        test.info("Click Create with empty field");

        levels.clickCreate();

        // temps pour voir le message navigateur
        try {
            Thread.sleep(5000);
        } catch (Exception e) {}

        test.info("Verify error message displayed");

        Assert.assertTrue(
            levels.isErrorDisplayed(),
            "❌ Error message not displayed"
        );

        // =====================================================
        // STEP 2 : CREATE VALID LEVEL
        // =====================================================

        String levelName = "Niveau 1";

        test.info("Enter Level Name");

        levels.enterLevelName(levelName);

        test.info("Click Create");

        levels.clickCreate();

        try {
            Thread.sleep(3000);
        } catch (Exception e) {}

        // ================= ASSERT LEVEL CREATED =================

        test.info("Verify level added to list");

        Assert.assertTrue(
            levels.isLevelPresent(levelName),
            "❌ Level not found in list"
        );
    }
}