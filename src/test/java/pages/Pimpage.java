package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Pimpage {
	WebDriverWait wait;
	WebDriver driver;
	public Pimpage (WebDriver driver){
			this.driver=driver;
			this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}
	
	private final By Employeename = By.xpath("(//input[@placeholder='Type for hints...'])[1]");
	private final By listedesuggestion = By.xpath("//div[@role='option']");
	private final By Boutonsearch = By.xpath("//button[normalize-space()='Search']");
	private final By resultfound = By.xpath("//span[contains(.,'Found')]");
	private final By Tableauresultat = By.xpath("//div[@class='orangehrm-container']");
	private final By Firstrow = By.xpath("//div[@class='oxd-table-row oxd-table-row--with-border oxd-table-row--clickable']");
	
	public void ClikSursearch() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(Boutonsearch)).click();
	}
	
	public List <WebElement> islistedesuggestionisdisplayed (){
		return wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(listedesuggestion, 0));
	}
	
	public void selectfirstemploye () {
		wait.until(ExpectedConditions.visibilityOfElementLocated(listedesuggestion)).findElements(listedesuggestion).get(0).click();
		
	}
	public void EntrerEmployeename(String EmployeenameValue) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(Employeename)).clear();
		wait.until(ExpectedConditions.visibilityOfElementLocated(Employeename)).sendKeys(EmployeenameValue);
	}
	
	public String isrecordfound () {
		wait.until(ExpectedConditions.visibilityOfElementLocated(resultfound)).isDisplayed();
		String valueofrecord = driver.findElement(resultfound).getText();
		return valueofrecord;
		
		
	}
	
	public boolean tableauresultatisdisplayed () {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(Tableauresultat)).isDisplayed();
		
	}
	
	public List <WebElement> getresult (){
		return driver.findElements(Firstrow);
	}
	
	
	
	public boolean isOnPIM() {
		String PimUrl=driver.getCurrentUrl();
		return PimUrl.contains("pim");
		}
	

}
