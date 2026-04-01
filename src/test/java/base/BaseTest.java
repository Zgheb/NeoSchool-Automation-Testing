package base;



import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

public class BaseTest {
//(1 seule classe pour : driver + Extent + screenshot + teardown)
    protected WebDriver driver;
    protected  ExtentReports extent;
    protected ExtentTest test;
//le variable baseUrl désigne l'adresse du site web
    protected final String baseUrl =
            "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
// le variable reportDir contient le chemin du rapport d'exécution final du test
    private static final String reportDir =
            System.getProperty("user.dir") + File.separator + "test-output" + File.separator + "custom-report";

    //@BeforeSuite est une annotation TestNG permet a la methode beforesuite de s'executer une seule fois avant tout les tests @Test
    @BeforeSuite
    public void beforeSuite() {
    	//cette fonction va créer un rapport d'éxécution dans le dossier test-output/custom-report, elle va s'éxécuter une seule fois avant tous les tests
        new File(reportDir).mkdirs();

        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH-mm-ss").format(new Date());
        ExtentHtmlReporter htmlReporter = new ExtentHtmlReporter(
                reportDir + File.separator + "Execution Results - " + timestamp + ".html"
        );
        htmlReporter.config().setDocumentTitle("Automation Report");
        htmlReporter.config().setReportName("Functional Testing");
        htmlReporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(htmlReporter);
    }

    //@BeforeMethod  est une annotation TestNG permet a la methode setUp de s'executer avant chaque test
    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get(baseUrl);
    }
    
    //@AfterMethod est une annotation TestNG permet a la methode tearDown de s'executer apres chaque test
    @AfterMethod
    public void tearDown(ITestResult result) throws IOException {
        if (test != null) {
            if (result.getStatus() == ITestResult.FAILURE) {
                test.fail("FAILED: " + result.getName());
                test.fail(result.getThrowable());

                String path = takeScreenshot(result.getName());
                test.addScreenCaptureFromPath(path);

            } else if (result.getStatus() == ITestResult.SKIP) {
                test.skip("SKIPPED: " + result.getName());
            } else {
                test.pass("PASSED: " + result.getName());
            }
        }

        if (driver != null) driver.quit();
    }
    
    // @AfterSuite est une annotation TestNG permet la methode afterSuite de s'executer une seule fois a la fin de tous les tests
    @AfterSuite
    public void afterSuite() {
        if (extent != null) extent.flush();
    }
//
    private String takeScreenshot(String screenshotName) throws IOException {
        String dateName = new SimpleDateFormat("yyyy-MM-dd HH-mm-ss").format(new Date());
        File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        String destination = reportDir + File.separator + screenshotName + "_" + dateName + ".png";
        FileUtils.copyFile(source, new File(destination));
        return destination;
    }
}

