package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.AcademicYearPage;
import pages.ClassesPage;
import pages.LoginPage;

public class TC_08_CreateClass extends BaseTest {

    @Test
    public void createClassTest() {

        LoginPage login = new LoginPage(driver);
        AcademicYearPage academic = new AcademicYearPage(driver);
        ClassesPage classesPage = new ClassesPage(driver);

        test = extent.createTest(
            "TC08 - Create Class With Valid Information"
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

        // ================= FILL FORM =================

        test.info("Select Level");

        classesPage.selectLevel("Niveau 1");

        test.info("Enter Class Name");

        String className =
            "Classes_A_" + System.currentTimeMillis();

        classesPage.enterClassName(className);

        // ================= CREATE =================

        test.info("Click Create");

        classesPage.clickCreate();

        // attendre création
        try {
            Thread.sleep(6000);
        } catch (Exception e) {}

        // ================= VERIFY CREATED MESSAGE =================

        test.info("Verify Created message");

        boolean created =
            classesPage.isCreatedMessageDisplayed();

        System.out.println(
            "CREATED MESSAGE DISPLAYED = " + created
        );

        Assert.assertTrue(
            created,
            "❌ Created message not displayed"
        );

        // ================= VERIFY CLASS EXISTS =================

        test.info("Verify class exists in table");

        boolean classExists =
            classesPage.isClassPresent(className);

        System.out.println(
            "CLASS FOUND = " + classExists
        );

        Assert.assertTrue(
            classExists,
            "❌ Class not found in list"
        );
    }
}