package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.DashboardPages;
import pages.LoginPage;

public class TC001_TesterLaConnexionAvecdesInformationsValides extends BaseTest{
@Test
	public void SuiteDeTest1() {
	LoginPage loginpage=new LoginPage(driver);
	DashboardPages dashboardpages = new DashboardPages(driver);
	test = extent.createTest("testerLaConnexionAvecDesInformationsValides"); // créer un test dans le rapport d'éxécution
	test.info("Vérifier si le champ nom de l'utilisateur s'affiche dans la page d'accueil");
	Assert.assertTrue(loginpage.isUserNameDisplayed(),"Le nom d'utilisateur doit être affiché" );
	
	test.info("Vérifier si le champ mot de passe s'affiche dans la page d'accueil");
	Assert.assertTrue(loginpage.isPassWordDisplayed(),"Le mot de passe doit être affiché" );
	
	test.info("Vérifier si le bouton de login s'affiche dans la page d'accueil");
	Assert.assertTrue(loginpage.isLoginDisplayed(),"Le bouton de login doit être affiché" );
	
	test.info("Vérifier si le bouton de login est actif");
	Assert.assertTrue(loginpage.isLoginDisplayed(),"Le bouton de login doit être actif" );
	
	test.info(" Entrer un nom d'utilisateur valide");
	String Username = "Admin";
	loginpage.EntrerNomUtilisateur(Username);

	test.info(" Entrer un mot de passe valide");
	String Motdepasse = "admin123";
	loginpage.EntrerMotDePasse(Motdepasse);
	
	test.info("Cliquer sur le bouton login");
	loginpage.ClikSurLogin();
	
	test.info("L'utilisateur est redirigé vers la page d'accueil (dashboard)");
	Assert.assertTrue(dashboardpages.isOnDashboard(), "L'utilisateur doit être redirigé vers la page d'accueil (dashboard)");
	
    test.info("Varifier que la barre principale s'affiche");
    Assert.assertTrue(dashboardpages.isBarrePrincipaleDisplayed(),"La barre principale doit être affichée");
    
    test.info("Varifier que la photo de profil s'affiche");
    Assert.assertTrue(dashboardpages.isPhotoDeprofilDisplayed(),"La photo de profil doit être affichée");
	}
}
