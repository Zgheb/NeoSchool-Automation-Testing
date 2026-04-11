package tests;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.DashboardPages;
import pages.LoginPage;
import pages.Pimpage;

public class TC5_chercherunemploye extends BaseTest{
	@Test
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
	
	test.info("dans le champs employee Name sesair un nom");
	String employeeName = "Ranga Akunuri";
	
	pimpage.EntrerEmployeename(employeeName);
	
	test.info("Vérifier que le champ Employee Name propose \r\n"
			+ "une liste de suggestions dynamiques lors de la saisie \r\n"
			+ "du nom.");
	List <WebElement> listesuggestion=pimpage.islistedesuggestionisdisplayed();
	// assert not null veux dire que la liste de suggestion ne doit pas etre vide
	Assert.assertNotNull(listesuggestion, "la liste de suggestion ne doit pas etre null");
	Assert.assertTrue(listesuggestion.size()>0, "la liste de suggestion dynamique dois contenir au moins un element");
	
	test.info("selectionner un employé depuis la liste");
	pimpage.selectfirstemploye();
	
	test.info("cliquer sur Search");
	pimpage.ClikSursearch();
	
	test.info("les résultats correspondent à l'employé sélectionné s'affiche");
	
	String actuelresult = pimpage.isrecordfound();
	String unexpectedResult = "No Records Found";
	Assert.assertNotEquals(actuelresult,  unexpectedResult, "le message affiché doit etre diferent de NO Records Found");
	
	

	
	
}
	
}
