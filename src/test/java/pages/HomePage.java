package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    WebDriver driver;

    // Transactions BNPL parent menu
    By transactionBNPLMenu =
            By.xpath("//div[normalize-space()='Transactions BNPL']/parent::a");

    // Nouvelle transaction BNPL
    By newTransactionBNPL =
            By.xpath("//a[contains(@href,'/bnpl/formulaire')]");

    // Constructor
    public HomePage(WebDriver driver) {

        this.driver = driver;
    }

    // Open Transactions BNPL menu
    public void openTransactionBNPLMenu() {

        WebDriverWait wait =
                new WebDriverWait(driver,
                        Duration.ofSeconds(15));

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        transactionBNPLMenu
                )
        );

        driver.findElement(transactionBNPLMenu).click();

        System.out.println(
                "Transactions BNPL menu opened"
        );
    }

    // Click Nouvelle transaction BNPL
    public void clickNewBNPLTransaction() {

        WebDriverWait wait =
                new WebDriverWait(driver,
                        Duration.ofSeconds(20));

        WebElement element =
                wait.until(
                        ExpectedConditions
                                .elementToBeClickable(
                                        newTransactionBNPL
                                )
                );

        // Scroll to element
        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].scrollIntoView(true);",
                        element
                );

        // Small wait
        try {

            Thread.sleep(1500);

        } catch (InterruptedException e) {

            e.printStackTrace();
        }

        // Normal click
        try {

            element.click();

        } catch (Exception e) {

            // JS click fallback
            ((JavascriptExecutor) driver)
                    .executeScript(
                            "arguments[0].click();",
                            element
                    );
        }

        // Wait URL change
        wait.until(
                ExpectedConditions.urlContains(
                        "/bnpl/formulaire"
                )
        );

        System.out.println(
                "Navigation to BNPL form successful"
        );
    }
}