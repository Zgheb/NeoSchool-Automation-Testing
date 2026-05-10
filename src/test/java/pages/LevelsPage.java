package pages;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class LevelsPage {

    WebDriver driver;
    WebDriverWait wait;

    public LevelsPage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
    }

    // ================= LOCATORS =================

    private final By levelsMenu =
        By.xpath("//span[normalize-space()='Levels']");

    private final By newLevelsBtn =
        By.xpath("//span[normalize-space()='New Levels']");

    private final By levelName =
        By.id("data.name");

    private final By createBtn =
        By.xpath("//button[.//span[contains(text(),'Create')]]");

    // ================= NAVIGATION =================

    public void goToLevels() {

        wait.until(driver ->
            ((JavascriptExecutor) driver)
                .executeScript("return document.readyState")
                .equals("complete")
        );

        safeClick(levelsMenu);
    }

    public void clickNewLevel() {

        safeClick(newLevelsBtn);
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

        throw new RuntimeException("Unable to click element");
    }

    // ================= FORM =================

    public void enterLevelName(String name) {

        WebElement input = wait.until(
            ExpectedConditions.visibilityOfElementLocated(levelName)
        );

        input.clear();

        if (!name.isEmpty()) {

            input.sendKeys(name);
        }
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

    // ================= VALIDATION ERROR =================

    public boolean isErrorDisplayed() {

        try {

            WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(levelName)
            );

            String validationMessage =
                input.getAttribute("validationMessage");

            System.out.println(
                "VALIDATION MESSAGE = "
                    + validationMessage
            );

            return validationMessage != null
                && !validationMessage.trim().isEmpty();

        } catch (Exception e) {

            return false;
        }
    }

    // ================= VERIFY LEVEL =================

    public boolean isLevelPresent(String name) {

        try {

            WebElement row = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath(
                        "//table//tr//td[contains(normalize-space(),'"
                            + name
                            + "')]"
                    )
                )
            );

            return row.isDisplayed();

        } catch (Exception e) {

            return false;
        }
    }
}