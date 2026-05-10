package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ClassesPage {

    WebDriver driver;
    WebDriverWait wait;

    public ClassesPage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
    }

    // ================= LOCATORS =================

    private final By classesMenu =
        By.xpath("//span[normalize-space()='Classes']");

    private final By newClassesBtn =
        By.xpath("//span[normalize-space()='New Classes']");

    private final By levelSelect =
        By.id("data.level_id");

    private final By className =
        By.id("data.name");

    private final By createBtn =
        By.xpath("//button[.//span[contains(text(),'Create')]]");

    private final By createdMessage =
        By.xpath("//*[contains(text(),'Created')]");

    // ================= NAVIGATION =================

    public void goToClasses() {

        wait.until(driver ->
            ((JavascriptExecutor) driver)
                .executeScript("return document.readyState")
                .equals("complete")
        );

        safeClick(classesMenu);
    }

    public void clickNewClass() {

        safeClick(newClassesBtn);
    }

    // ================= SAFE CLICK =================

    public void safeClick(By locator) {

        for (int i = 0; i < 3; i++) {

            try {

                WebElement element = wait.until(
                    ExpectedConditions.presenceOfElementLocated(locator)
                );

                ((JavascriptExecutor) driver)
                    .executeScript(
                        "arguments[0].scrollIntoView({block:'center'});",
                        element
                    );

                ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", element);

                return;

            } catch (Exception e) {

                System.out.println("Retry click...");
            }
        }

        throw new RuntimeException(
            "Impossible de cliquer sur l'élément"
        );
    }

    // ================= FORM =================

    public void enterClassName(String value) {

        WebElement input = wait.until(
            ExpectedConditions.visibilityOfElementLocated(className)
        );

        input.clear();

        input.sendKeys(value);
    }

    public void clearClassName() {

        WebElement input = wait.until(
            ExpectedConditions.visibilityOfElementLocated(className)
        );

        input.clear();
    }

    public void selectLevel(String level) {

        WebElement dropdown = wait.until(
            ExpectedConditions.visibilityOfElementLocated(levelSelect)
        );

        Select select = new Select(dropdown);

        select.selectByVisibleText(level);
    }

    // ================= CREATE =================

    public void clickCreate() {

        try {
            Thread.sleep(1500);
        } catch (Exception e) {}

        WebElement btn = wait.until(
            ExpectedConditions.presenceOfElementLocated(createBtn)
        );

        ((JavascriptExecutor) driver)
            .executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                btn
            );

        ((JavascriptExecutor) driver)
            .executeScript("arguments[0].click();", btn);
    }

    // ================= SUCCESS MESSAGE =================

    public boolean isCreatedMessageDisplayed() {

        try {

            WebElement msg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    createdMessage
                )
            );

            return msg.isDisplayed();

        } catch (Exception e) {

            return false;
        }
    }

    // ================= VERIFY CLASS EXISTS =================

    public boolean isClassPresent(String classNameValue) {

        try {

            WebElement row = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath(
                        "//table//tr//td[contains(normalize-space(),'"
                            + classNameValue + "')]"
                    )
                )
            );

            return row.isDisplayed();

        } catch (Exception e) {

            return false;
        }
    }

    // ================= LEVEL VALIDATION =================

    public boolean isLevelErrorDisplayed() {

        try {

            WebElement select = wait.until(
                ExpectedConditions.visibilityOfElementLocated(levelSelect)
            );

            String validationMessage =
                select.getAttribute("validationMessage");

            return validationMessage != null
                && !validationMessage.trim().isEmpty();

        } catch (Exception e) {

            return false;
        }
    }

    // ================= NAME VALIDATION =================

    public boolean isNameErrorDisplayed() {

        try {

            WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(className)
            );

            String validationMessage =
                input.getAttribute("validationMessage");

            return validationMessage != null
                && !validationMessage.trim().isEmpty();

        } catch (Exception e) {

            return false;
        }
    }
}