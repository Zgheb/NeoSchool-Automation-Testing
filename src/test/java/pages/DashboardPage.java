package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DashboardPage {

    WebDriver driver;
    WebDriverWait wait;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    private final By dashboardTitle = By.xpath("//h1[contains(text(),'Dashboard')]");
    private final By mainBar = By.xpath("//header");
    private final By profileImage = By.xpath("//img");

    public boolean isDashboardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardTitle)).isDisplayed();
    }

    public boolean isMainBarDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(mainBar)).isDisplayed();
    }

    public boolean isProfileImageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(profileImage)).isDisplayed();
    }
}