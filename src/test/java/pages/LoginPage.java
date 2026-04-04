package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	WebDriverWait wait; // Ce variable permet de gérer l'attente sur la page web
	WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}

	private final By NomUtilisateur = By.name("username");
	private final By MotDePasse = By.name("password");
	private final By BouttonDeLogin = By.xpath("//button[@type='submit']");

	public boolean isUserNameDisplayed() { // cette fonction permet de vérifier l'affichage du champ username
		return wait.until(ExpectedConditions.visibilityOfElementLocated(NomUtilisateur)).isDisplayed();
//Boolean veut dire vrai ou faux : s'affiche ou ne s'affiche pas	

	}

	public boolean isPassWordDisplayed() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(MotDePasse)).isDisplayed();// cette fonction
																									// permet de
																									// vérifier
																									// l'affichage du
																									// champ password

	}

	public boolean isLoginDisplayed() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(BouttonDeLogin)).isDisplayed();
	}

	public boolean isLoginEnabled() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(BouttonDeLogin)).isEnabled(); // cette fonction
																										// permet de
																										// vérifier si
																										// le boutton
																										// est actif ou
																										// pas
	}

	public void EntrerNomUtilisateur(String UsernameValue) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(NomUtilisateur)).sendKeys(UsernameValue); // cette
																											// fonction
																											// permet de
																											// saisir
																											// une
																											// valeur
																											// dans un
																											// champ
																											// Input
	}

	public void EntrerMotDePasse(String PasswordValue) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(MotDePasse)).sendKeys(PasswordValue); // cette fonction
																										// permet de
																										// saisir une
																										// valeur dans
																										// un champ
																										// Input
	}

	public void ClikSurLogin() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(BouttonDeLogin)).click();// cette fonction permet de
																							// cliquer sur un boutton
	}

}
