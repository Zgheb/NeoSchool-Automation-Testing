package pages;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class TermsPage {

    WebDriver driver;
    WebDriverWait wait;

    public TermsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // ================= MENU =================
    private final By menuTerms =
        By.xpath("//span[contains(text(),'Terms')]");

    private final By newTermBtn =
        By.xpath("//a[contains(.,'New') or contains(.,'New Term')]");

    // ================= FORM =================
    private final By nameField =
        By.cssSelector("input[name='data.name']");

    private final By descField =
        By.cssSelector("textarea[name='data.description']");

    private final By startDate =
        By.cssSelector("input[name='data.starts_at']");

    private final By endDate =
        By.cssSelector("input[name='data.ends_at']");

    private final By createBtn =
        By.xpath("//button[.//span[normalize-space()='Create'] or normalize-space()='Create']");

    private final By successMsg =
        By.xpath("//*[contains(text(),'Created')]");

    // ================= ACTIONS =================

    public void goToTerms() {
        wait.until(ExpectedConditions.elementToBeClickable(menuTerms)).click();
    }

    public void clickNewTerm() {
        wait.until(ExpectedConditions.elementToBeClickable(newTermBtn)).click();
    }

    public void fillTermForm(String name, String desc, String start) {//(champ plus claire ex start day ..)

        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField)).sendKeys(name);

        driver.findElement(descField).sendKeys(desc);

      driver.findElement(startDate).sendKeys(start);
        
    }

    public String getEndDateValue() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(endDate))
                   .getAttribute("value");
    }

    public void clickCreate() {
        wait.until(ExpectedConditions.elementToBeClickable(createBtn)).click();
    }

    public boolean isCreatedMessageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successMsg)).isDisplayed();
    }

    public boolean isTermPresent(String name) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'" + name + "')]")
        )).isDisplayed();
    }
}