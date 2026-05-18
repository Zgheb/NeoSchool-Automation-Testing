package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BNPLPage {

    WebDriver driver;

    // ===== Form Fields =====

    By fullNameField =
            By.id("fullName");

    By emailField =
            By.id("email");

    By mobileField =
            By.id("mobile");

    By montantAchatField =
            By.id("montantAchat");

    By montantAuComptantField =
            By.id("montantAuComptant");

    By nombreEcheancesField =
            By.id("nombreEcheances");

    By dateField =
            By.id("date");

    // ===== Buttons =====

    By validateButton =
            By.xpath(
                    "//button[normalize-space()='Valider']"
            );

    By resetButton =
            By.xpath(
                    "//button[normalize-space()='Réinitialiser']"
            );

    // ===== Transaction Details =====

    By montantGlobal =
            By.xpath(
                    "//div[contains(text(),'Montant Global')]/following-sibling::div"
            );

    // ===== Échéancier =====

    By echeancierRows =
            By.xpath(
                    "//h2[contains(text(),'Échéancier')]/following-sibling::div//div[contains(@class,'row py-2')]"
            );

    // ===== Constructor =====

    public BNPLPage(WebDriver driver) {

        this.driver = driver;
    }

    // ===== Verify form loaded =====

    public boolean isBNPLFormLoaded() {

        try {

            WebDriverWait wait =
                    new WebDriverWait(
                            driver,
                            Duration.ofSeconds(20)
                    );

            wait.until(
                    ExpectedConditions
                            .visibilityOfElementLocated(
                                    mobileField
                            )
            );

            System.out.println(
                    "BNPL form loaded successfully"
            );

            return true;

        } catch (Exception e) {

            System.out.println(
                    "BNPL form not loaded"
            );

            return false;
        }
    }

    // ===== Fill fields =====

    public void enterFullName(
            String fullName
    ) {

        driver.findElement(fullNameField)
                .clear();

        driver.findElement(fullNameField)
                .sendKeys(fullName);
    }

    public void enterEmail(
            String email
    ) {

        driver.findElement(emailField)
                .clear();

        driver.findElement(emailField)
                .sendKeys(email);
    }

    public void enterMobile(
            String mobile
    ) {

        driver.findElement(mobileField)
                .clear();

        driver.findElement(mobileField)
                .sendKeys(mobile);
    }

    public void enterMontantAchat(
            String amount
    ) {

        driver.findElement(montantAchatField)
                .clear();

        driver.findElement(montantAchatField)
                .sendKeys(amount);
    }

    public void enterMontantAuComptant(
            String amount
    ) {

        driver.findElement(montantAuComptantField)
                .clear();

        driver.findElement(montantAuComptantField)
                .sendKeys(amount);
    }

    public void enterNombreEcheances(
            String nb
    ) {

        driver.findElement(nombreEcheancesField)
                .clear();

        driver.findElement(nombreEcheancesField)
                .sendKeys(nb);
    }

    // ===== FIX DATE FIELD =====

    public void enterDate(String date) {

        WebElement dateInput =
                driver.findElement(dateField);

        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].value=arguments[1];",
                        dateInput,
                        date
                );
    }

    // ===== Buttons =====

    public void clickValidate() {

        driver.findElement(validateButton)
                .click();
    }

    public void clickReset() {

        driver.findElement(resetButton)
                .click();
    }

    // ===== Fill valid form =====

    public void fillValidBNPLForm() {

        enterMontantAchat("2000");

        enterMontantAuComptant("100");

        enterNombreEcheances("6");

        enterEmail(
                "hadil.zgheb@esprit.tn"
        );

        enterFullName(
                "Test Merchant"
        );

        enterMobile("24262449");

        // FIXED DATE
        enterDate("2026-05-13");
    }

    // ===== Montant global =====

    public String getMontantGlobal() {

        return driver.findElement(
                montantGlobal
        ).getText();
    }

    // ===== Échéancier rows =====

    public int getNombreEcheancierRows() {

        List<WebElement> rows =
                driver.findElements(
                        echeancierRows
                );

        return rows.size();
    }

    // ===== Verify échéancier =====

    public boolean isEcheancierGenerated() {

        return getNombreEcheancierRows() > 0;
    }
}