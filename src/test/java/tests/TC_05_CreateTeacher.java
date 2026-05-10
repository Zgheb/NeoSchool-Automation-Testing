package tests;

import java.io.File;
import java.util.UUID;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.AcademicYearPage;
import pages.LoginPage;
import pages.TeachersPage;

public class TC_05_CreateTeacher extends BaseTest {

    @Test
    public void createTeacherTest() {

        LoginPage login = new LoginPage(driver);
        AcademicYearPage academic = new AcademicYearPage(driver);
        TeachersPage teachers = new TeachersPage(driver);

        test = extent.createTest("TC05 - Create Teacher");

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
        } catch (Exception e) {
        }

        // ================= TEACHERS =================

        test.info("Open Teachers");

        teachers.goToTeachers();

        test.info("Click New Teachers");

        teachers.clickNewTeacher();

        // ================= UNIQUE DATA =================

        String uniqueId =
            UUID.randomUUID().toString().substring(0, 5);

        String firstName = "Mohamed" + uniqueId;

        String lastName = "BenSalah";

        String dob = "12/05/1985";

        // email unique
        String email =
            "mohamed.bensalah"
                + uniqueId
                + "@futureacademy.com";

        // téléphone tunisien unique
        String phone =
            "2165" + (int)(Math.random() * 1000000);

        String gender = "Male";

        String postal = "2000";

        String address = "31 rue picaso";

        String status = "active";

        // ================= FILL FORM =================

        test.info("Fill form");

        teachers.fillTeacherForm(
            firstName,
            lastName,
            dob,
            email,
            gender,
            phone,
            postal,
            address,
            status
        );

        // ================= EMPLOYEE NUMBER =================

        test.info("Update Employee Number");

        teachers.updateEmployeeNumber();

        // ================= PHOTO =================

        String imagePath =
            "C:\\Users\\Poste1-PC\\Desktop\\Pinterest\\téléchargement.jfif";

        Assert.assertTrue(
            new File(imagePath).exists(),
            "❌ Image file not found"
        );

        teachers.uploadTeacherPhoto(imagePath);

        // ================= CREATE =================

        test.info("Click Create");

        teachers.clickCreate();

        // attendre sauvegarde backend
        try {
            Thread.sleep(4000);
        } catch (Exception e) {
        }

        // ================= ASSERTION =================

        test.info("Check teacher in list");

        Assert.assertTrue(
            teachers.isTeacherPresent(firstName, lastName),
            "❌ Teacher not found in list"
        );
    }
}