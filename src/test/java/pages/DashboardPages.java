package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DashboardPages {
	WebDriverWait wait;
	WebDriver driver;
	public DashboardPages (WebDriver driver){
			this.driver=driver;
			this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}
	private final By PhotoDeprofil = By.cssSelector(".oxd-topbar-header-userarea");
	private final By BarrePrincipale = By.xpath("//a[@class='oxd-brand']");
	private final By PIM = By.xpath("//span[normalize-space()='PIM']");
	
	public void clickpim () {
		wait.until(ExpectedConditions.visibilityOfElementLocated(PIM)).click();
	}
	public boolean isPhotoDeprofilDisplayed() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(PhotoDeprofil)).isDisplayed();
	}
	
	public boolean isBarrePrincipaleDisplayed() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(BarrePrincipale)).isDisplayed();
	}
	public boolean isOnDashboard() {
	String DashboardUrl=driver.getCurrentUrl();
	return DashboardUrl.contains("dashboard");
	}
}
