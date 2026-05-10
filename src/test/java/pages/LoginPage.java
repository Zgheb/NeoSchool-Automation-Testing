package pages;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    private final By schoolCode = By.cssSelector("input[id='data.school_code']");
    private final By email = By.cssSelector("input[id='data.email']");
    private final By password = By.cssSelector("input[id='data.password']");
    private final By loginBtn = By.xpath("//button[@type='submit']");
//eviter OperURL
    public void openUrl() {
        driver.get("https://app.neoschool.innoteam.tn/neoschool");
    }

    public void enterSchoolCode(String value) {
        wait.until(ExpectedConditions.elementToBeClickable(schoolCode)).sendKeys(value);
      //  el.clear();//valeur par defaut 
        
    }

    public void enterEmail(String value) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(email));
        el.clear();
        el.sendKeys(value);
    }

    public void enterPassword(String value) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(password));
        el.clear();
        el.sendKeys(value);
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginBtn)).click();
    }
}