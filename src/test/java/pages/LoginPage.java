package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    WebDriver driver;

    // Locators
    By emailField =
            By.xpath("//input[@id='email']");

    By passwordField =
            By.xpath("//input[@id='password']");

    By userTypeDropdown =
            By.xpath("//select[@id='userType']");

    By loginButton =
            By.xpath("//button[normalize-space()='Se connecter']");

    // Merchant menu verification
    By transactionBNPLMenu =
            By.xpath("//div[normalize-space()='Transactions BNPL']");

    // Constructor
    public LoginPage(WebDriver driver) {

        this.driver = driver;
    }

    // Enter email
    public void enterEmail(String email) {

        driver.findElement(emailField).sendKeys(email);
    }

    // Enter password
    public void enterPassword(String password) {

        driver.findElement(passwordField).sendKeys(password);
    }

    // Select EasyPay profile
    public void selectEasyPayUser() {

        Select select =
                new Select(driver.findElement(userTypeDropdown));

        select.selectByValue("easypay");
    }

    // Click login
    public void clickLogin() {

        driver.findElement(loginButton).click();
    }

    // Complete Merchant login
    public void loginMerchant() {

        enterEmail("zoom@yopmail.com");

        enterPassword("Easy1234567*");

        selectEasyPayUser();

        clickLogin();
    }

    // Verify Merchant login success
    public boolean isMerchantLoginSuccessful() {

        try {

            WebDriverWait wait =
                    new WebDriverWait(driver, Duration.ofSeconds(15));

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            transactionBNPLMenu
                    )
            );

            return true;

        } catch (Exception e) {

            return false;
        }
    }
}