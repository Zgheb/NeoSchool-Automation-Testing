package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class TeachersPage {

    WebDriver driver;
    WebDriverWait wait;

    public TeachersPage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    // ================= LOCATORS =================

    private final By teachersMenu =
        By.xpath("//span[normalize-space()='Teachers']");

    private final By newTeachersBtn =
        By.xpath("//span[normalize-space()='New Teachers']");

    private final By firstName =
        By.id("data.first_name");

    private final By lastName =
        By.id("data.last_name");

    private final By dob =
        By.id("data.dob");

    private final By email =
        By.id("data.email");

    private final By gender =
        By.id("data.gender");

    private final By phone =
        By.id("data.phone");

    private final By postalCode =
        By.id("data.postal_code");

    private final By address =
        By.id("data.address");

    private final By status =
        By.id("data.status");

    private final By employeeNumber =
        By.id("data.employee_number");

    private final By successMsg =
        By.xpath("//*[contains(text(),'Created')]");

    // ================= SAFE CLICK =================

    public void safeClick(By locator) {

        for (int i = 0; i < 3; i++) {

            try {

                WebElement element = wait.until(
                    ExpectedConditions.refreshed(
                        ExpectedConditions.elementToBeClickable(locator)
                    )
                );

                ((JavascriptExecutor) driver)
                    .executeScript(
                        "arguments[0].scrollIntoView({block:'center'});",
                        element
                    );

                element.click();

                return;

            } catch (StaleElementReferenceException e) {

                System.out.println("Retry stale element...");
            }
        }

        throw new RuntimeException("Unable to click element");
    }

    // ================= NAVIGATION =================

    public void goToTeachers() {

        wait.until(
            webDriver ->
                ((JavascriptExecutor) webDriver)
                    .executeScript("return document.readyState")
                    .equals("complete")
        );

        safeClick(teachersMenu);
    }

    public void clickNewTeacher() {

        safeClick(newTeachersBtn);
    }

    // ================= FORM =================

    public void fillTeacherForm(
            String fName,
            String lName,
            String birth,
            String teacherEmail,
            String genderValue,
            String teacherPhone,
            String postal,
            String teacherAddress,
            String statusValue
    ) {

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(firstName)
        ).sendKeys(fName);

        driver.findElement(lastName).sendKeys(lName);

        driver.findElement(dob).sendKeys(birth);

        driver.findElement(email).sendKeys(teacherEmail);

        new Select(driver.findElement(gender))
            .selectByVisibleText(genderValue);

        driver.findElement(phone).sendKeys(teacherPhone);

        driver.findElement(postalCode).sendKeys(postal);

        driver.findElement(address).sendKeys(teacherAddress);

        new Select(driver.findElement(status))
            .selectByValue(statusValue);
    }

    // ================= EMPLOYEE NUMBER =================

    public void updateEmployeeNumber() {

        WebElement empField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(employeeNumber)
        );

        empField.sendKeys(Keys.CONTROL + "a");

        empField.sendKeys(Keys.DELETE);

        String uniqueEmployeeNumber =
            String.valueOf((int)(Math.random() * 9000) + 1000);

        empField.sendKeys(uniqueEmployeeNumber);
    }

    // ================= PHOTO =================

    public void uploadTeacherPhoto(String imagePath) {

        WebElement fileInput = wait.until(
            ExpectedConditions.presenceOfElementLocated(
                By.xpath("//input[@type='file']")
            )
        );

        fileInput.sendKeys(imagePath);
    }

    // ================= CREATE =================

    public void clickCreate() {

        By createBtn =
            By.xpath(
                "//button[@type='submit' and .//span[normalize-space()='Create']]"
            );

        WebElement btn = wait.until(
            ExpectedConditions.elementToBeClickable(createBtn)
        );

        ((JavascriptExecutor) driver)
            .executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                btn
            );

        try {

            // attendre upload image / stabilisation
            Thread.sleep(2000);

            btn.click();

        } catch (Exception e) {

            ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", btn);
        }
    }

    // ================= SUCCESS MESSAGE =================

    public boolean isCreatedMessageDisplayed() {

        try {

            WebDriverWait longWait =
                new WebDriverWait(driver, Duration.ofSeconds(30));

            WebElement msg = longWait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    successMsg
                )
            );

            System.out.println(
                "SUCCESS MESSAGE = " + msg.getText()
            );

            return msg.isDisplayed();

        } catch (Exception e) {

            System.out.println(
                "NO CREATED MESSAGE FOUND"
            );

            // afficher erreurs validation
            try {

                List<WebElement> errors =
                    driver.findElements(
                        By.xpath(
                            "//*[contains(@class,'error') or contains(@class,'danger') or contains(text(),'invalid') or contains(text(),'taken')]"
                        )
                    );

                for (WebElement error : errors) {

                    System.out.println(
                        "ERROR FOUND: " + error.getText()
                    );
                }

            } catch (Exception ex) {
            }

            return false;
        }
    }

    // ================= VERIFY =================

    public boolean isTeacherPresent(
            String firstNameValue,
            String lastNameValue
    ) {

        String fullName =
            firstNameValue + " " + lastNameValue;

        try {

            WebElement row = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath(
                        "//table//tr//td[contains(normalize-space(),'"
                            + fullName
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