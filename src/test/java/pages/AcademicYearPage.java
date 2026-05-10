package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class AcademicYearPage {

    WebDriver driver;
    WebDriverWait wait;

    public AcademicYearPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // ================= MENU =================

    private final By menuAcademic =
        By.xpath("//span[contains(text(),'Academic Years')]");

    // ================= CREATE =================

    private final By newBtn =
        By.xpath("//a[contains(.,'New')]");

    private final By dropdown =
        By.xpath("//div[contains(@class,'choices__inner')]");

    private final By details =
        By.cssSelector("textarea[id='data.description']");

    private final By checkbox =
        By.cssSelector("button[id='data.import_data']");

    private final By createBtn =
        By.xpath("//button[.//span[normalize-space()='Create'] or normalize-space()='Create']");

    private final By success =
        By.xpath("//h3[contains(text(),'Academic Year has been created successfully')]");

    // ================= TC09 =================

    private final By setAsCurrentBtns =
        By.xpath("//span[normalize-space()='Set as Current']");

    private final By confirmBtn =
        By.xpath("//button[normalize-space()='Confirm']");

    private final By successSwitchMsg =
        By.xpath("//*[contains(text(),'Academic Year Switched Successfully')]");

    private final By greenBanner =
        By.xpath("//*[contains(text(),\"You're working in the Current Academic Year\")]");

    // ================= ACTIONS =================

    public void goToAcademicYears() {

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(menuAcademic)
        ).click();
    }

    public void clickNew() {// nom de fonction plus  claire (new academic year)

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(newBtn)
        ).click();
    }

    public void selectAcademicYear(String value) { // nom de variable(value) plus  claire 

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(dropdown)
        ).click();

        By option = By.xpath(
            "//div[contains(@class,'choices__list')]//div[contains(text(),'"
            + value + "')]"
        );

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(option)
        ).click();
    }

    public void enterDetails(String value) {

        WebElement el = wait.until(
            ExpectedConditions.elementToBeClickable(details)
        );

        el.clear();//modifier (eviter clear!!)
        el.sendKeys(value);
    }

    public void uncheckImport() {

        wait.until(
            ExpectedConditions.elementToBeClickable(checkbox)//(import data checkbox)
        ).click();
    }
  //modifier en seule ligne la fonction (clickCreate)

    public void clickCreate() {

        WebElement btn = wait.until(
            ExpectedConditions.elementToBeClickable(createBtn)
        );

        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollIntoView(true);",
            btn
        );

        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].click();",
            btn
        );
    }

    public boolean isSuccessDisplayed() {

        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(success)
        ).isDisplayed();
    }

    // ================= 🔥 FIX FINAL TC09 =================

    public void setAcademicYearAsCurrent(String year) {

        // 🔹 attendre boutons visibles
        List<WebElement> list = wait.until(
            ExpectedConditions.visibilityOfAllElementsLocatedBy(
                setAsCurrentBtns
            )
        );

        // 🔹 prendre premier bouton disponible
        WebElement btn = list.get(0);

        // 🔹 scroll
        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollIntoView({block:'center'});",
            btn
        );

        // 🔹 fermer overlay search
        driver.findElement(By.tagName("body"))
              .sendKeys(Keys.ESCAPE);

        // 🔥 JS CLICK
        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].click();",
            btn
        );

        // 🔹 popup confirm
        WebElement confirm = wait.until(
            ExpectedConditions.elementToBeClickable(confirmBtn)
        );

        // 🔥 JS CLICK confirm
        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].click();",
            confirm
        );
    }

    // ================= ASSERTIONS =================

    public boolean isSwitchSuccessDisplayed() {

        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(successSwitchMsg)
        ).isDisplayed();
    }

    public boolean isBannerDisplayed(String year) {

        String text = wait.until(
            ExpectedConditions.visibilityOfElementLocated(greenBanner)
        ).getText();

        return text.contains(year);
    }
}