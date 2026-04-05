package tests;

import base.BaseTest;
import pages.DashboardPages;
import pages.LoginPage;
import pages.Pimpage;

public class TC5_chercherunemploye extends BaseTest{
	
	public void tc5 () {
		
	
	LoginPage loginpage=new LoginPage(driver);
	DashboardPages dashboardpages = new DashboardPages(driver);
	Pimpage pimpage=new Pimpage (driver);
	
	test = extent.createTest("Chercher un employé"); 
	
	test.info(" Entrer un nom d'utilisateur valide");
	String Username = "Admin";
	loginpage.EntrerNomUtilisateur(Username);

	test.info(" Entrer un mot de passe valide");
	String Motdepasse = "admin123";
	loginpage.EntrerMotDePasse(Motdepasse);
	
	test.info("Cliquer sur le bouton login");
	loginpage.ClikSurLogin();

	test.info("cliquer sur PIM");
	dashboardpages.clickpim();
	
	test.info("La page Employee Information s'affiche");
	pimpage.isOnPIM();
	
	
	
}
	
}
