package pages;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class StudentsPage {

    WebDriver driver;
    WebDriverWait wait;

    public StudentsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
    }

    // ================= LOCATORS =================

    private final By studentsMenu =
        By.xpath("//span[contains(@class,'fi-sidebar-item-label') and normalize-space()='Students']");

    private final By newStudentsBtn =
        By.xpath("//span[normalize-space()='New Students']");

    private final By firstName =
        By.cssSelector("input[id='data.first_name']");

    private final By lastName =
        By.cssSelector("input[id='data.last_name']");

    private final By dob =
        By.xpath("//input[@id='data.dob']");

    private final By gender =
        By.cssSelector("select[id='data.gender']");

    private final By admissionNumber =
        By.xpath("//input[@id='data.admission_number']");

    private final By createBtn =
        By.xpath("//button[normalize-space()='Create']");

    private final By successMsg =
        By.xpath("//*[contains(text(),'Created')]");

    // ================= ACTIONS =================

    public void goToStudents() {

        WebElement menu = wait.until(
            ExpectedConditions.visibilityOfElementLocated(studentsMenu)
        );

        wait.until(ExpectedConditions.elementToBeClickable(studentsMenu));

        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollIntoView({block:'center'});",
            menu
        );

        menu.click();
    }

    public void clickNewStudent() {

        WebElement btn = wait.until(
            ExpectedConditions.visibilityOfElementLocated(newStudentsBtn)
        );

        wait.until(ExpectedConditions.elementToBeClickable(newStudentsBtn));

        btn.click();
    }

    public void fillStudentForm(
            String fName,
            String lName,
            String birth,
            String genderValue,
            String admission
    ) {

        WebElement first = wait.until(
            ExpectedConditions.visibilityOfElementLocated(firstName)
        );
        first.clear();
        first.sendKeys(fName);

        WebElement last = driver.findElement(lastName);
        last.clear();
        last.sendKeys(lName);

        WebElement dobField = driver.findElement(dob);
        dobField.clear();
        dobField.sendKeys(birth);

        Select select = new Select(driver.findElement(gender));
        select.selectByVisibleText(genderValue);

        WebElement admissionField = driver.findElement(admissionNumber);
        admissionField.clear();
        admissionField.sendKeys(admission);
    }

    public void uploadStudentPhoto(String imagePath) {

        WebElement fileInput = wait.until(
            ExpectedConditions.presenceOfElementLocated(
                By.xpath("//input[@type='file']")
            )
        );

        fileInput.sendKeys(imagePath);

        // attendre upload réel
        wait.until(ExpectedConditions.not(
            ExpectedConditions.attributeToBe(fileInput, "value", "")
        ));
    }

    public void clickCreate() {

        WebElement btn = wait.until(
            ExpectedConditions.elementToBeClickable(createBtn)
        );

        btn.click();
    }

    // ================= ASSERTIONS =================

    public boolean isCreatedMessageDisplayed() {
        try {
            return wait.until(
                ExpectedConditions.visibilityOfElementLocated(successMsg)
            ).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isStudentPresent(String name) {
        try {
            return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[contains(text(),'" + name + "')]")
                )
            ).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}