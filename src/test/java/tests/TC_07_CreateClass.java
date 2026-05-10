package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.AcademicYearPage;
import pages.ClassesPage;
import pages.LoginPage;

public class TC_07_CreateClass extends BaseTest {

    @Test
    public void createClassTest() {

        LoginPage login = new LoginPage(driver);
        AcademicYearPage academic = new AcademicYearPage(driver);
        ClassesPage classesPage = new ClassesPage(driver);

        test = extent.createTest(
            "TC07 - Create Class With Incomplete Information"
        );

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

        // ================= OPEN CLASSES =================

        test.info("Open Classes");

        classesPage.goToClasses();

        test.info("Click New Classes");

        classesPage.clickNewClass();

        // =====================================================
        // STEP 1 : LEVEL EMPTY + NAME FILLED
        // =====================================================

        test.info("Leave Levels empty");

        test.info("Enter Class Name");

        classesPage.enterClassName("Classes A");

        test.info("Click Create");

        classesPage.clickCreate();

        try {
            Thread.sleep(5000);
        } catch (Exception e) {}

        test.info("Verify Levels error message");

        boolean levelError =
            classesPage.isLevelErrorDisplayed();

        System.out.println(
            "LEVEL ERROR DISPLAYED = " + levelError
        );

        Assert.assertTrue(
            levelError,
            "❌ Level validation message not displayed"
        );

        // =====================================================
        // STEP 2 : LEVEL SELECTED + NAME EMPTY
        // =====================================================

        test.info("Select Level");

        classesPage.selectLevel("Niveau 1");

        test.info("Clear Name field");

        classesPage.clearClassName();

        try {
            Thread.sleep(1000);
        } catch (Exception e) {}

        test.info("Click Create");

        classesPage.clickCreate();

        try {
            Thread.sleep(5000);
        } catch (Exception e) {}

        test.info("Verify Name error message");

        boolean nameError =
            classesPage.isNameErrorDisplayed();

        System.out.println(
            "NAME ERROR DISPLAYED = " + nameError
        );

        Assert.assertTrue(
            nameError,
            "❌ Name validation message not displayed"
        );
    }
}