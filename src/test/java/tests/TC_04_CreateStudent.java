package tests;

import java.io.File;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.AcademicYearPage;
import pages.LoginPage;
import pages.StudentsPage;

public class TC_04_CreateStudent extends BaseTest {

    @Test
    public void createStudentTest() {

        LoginPage login = new LoginPage(driver);
        AcademicYearPage academic = new AcademicYearPage(driver);
        StudentsPage students = new StudentsPage(driver);

        test = extent.createTest("TC04 - Créer un étudiant");

        // ================= LOGIN =================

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

        // ================= PREREQUIS =================

        test.info("Accéder à Academic Years");
        academic.goToAcademicYears();

        test.info("Définir 2027/2028 comme année courante");
        academic.setAcademicYearAsCurrent("2027/2028");

        // attendre stabilisation UI
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // ================= STUDENTS =================

        test.info("Accéder à Students");
        students.goToStudents();

        test.info("Cliquer New Students");
        students.clickNewStudent();

        // ================= DATA =================

       //(dans page)
        int admission = 601 + (int)(Math.random() * 500);

        String firstName = "Ahmed";
        String lastName = "Askri";

        // ================= FORM =================

        test.info("Remplir formulaire étudiant");

        students.fillStudentForm(
            firstName,
            lastName,
            "22/08/2016",
            "Male",
            String.valueOf(admission)
        );

        // ================= PHOTO =================

       //(dans page)
        String imagePath =
            "C:\\Users\\Poste1-PC\\Desktop\\Pinterest\\téléchargement.jfif";

        System.out.println("IMAGE EXISTS : "
                + new File(imagePath).exists());

        test.info("Uploader photo étudiant");

        students.uploadStudentPhoto(imagePath);

        // ================= CREATE =================

        test.info("Cliquer Create");
        students.clickCreate();

        // attendre sauvegarde(page)
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // ================= ASSERTION =================

        test.info("Vérifier présence étudiant");

        Assert.assertTrue(
            students.isStudentPresent(firstName),
            "❌ Étudiant non trouvé dans la liste"
        );
    }
}