package base;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import io.github.bonigarcia.wdm.WebDriverManager;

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

    protected WebDriver driver;

    protected ExtentReports extent;

    protected ExtentTest test;

    protected final String baseUrl =
            "https://test.easy-pay.tn/auth/connexion";

    private static final String reportDir =
            System.getProperty("user.dir")
                    + File.separator
                    + "test-output"
                    + File.separator
                    + "custom-report";

    @BeforeSuite
    public void beforeSuite() {

        new File(reportDir).mkdirs();

        String timestamp =
                new SimpleDateFormat("yyyy-MM-dd HH-mm-ss")
                        .format(new Date());

        ExtentHtmlReporter htmlReporter =
                new ExtentHtmlReporter(
                        reportDir
                                + File.separator
                                + "Execution Results - "
                                + timestamp
                                + ".html"
                );

        htmlReporter.config()
                .setDocumentTitle("Automation Report");

        htmlReporter.config()
                .setReportName("EasyPay Automation");

        htmlReporter.config()
                .setTheme(Theme.DARK);

        extent = new ExtentReports();

        extent.attachReporter(htmlReporter);
    }

    @BeforeMethod
    public void setUp() {

        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(10));

        driver.get(baseUrl);
    }

    @AfterMethod
    public void tearDown(ITestResult result)
            throws IOException {

        if (test != null) {

            if (result.getStatus()
                    == ITestResult.FAILURE) {

                test.fail("FAILED: "
                        + result.getName());

                test.fail(result.getThrowable());

                String path =
                        takeScreenshot(result.getName());

                test.addScreenCaptureFromPath(path);

            } else if (result.getStatus()
                    == ITestResult.SKIP) {

                test.skip("SKIPPED: "
                        + result.getName());

            } else {

                test.pass("PASSED: "
                        + result.getName());
            }
        }

        if (driver != null) {

            driver.quit();
        }
    }

    @AfterSuite
    public void afterSuite() {

        if (extent != null) {

            extent.flush();
        }
    }

    private String takeScreenshot(String name)
            throws IOException {

        String date =
                new SimpleDateFormat("yyyy-MM-dd HH-mm-ss")
                        .format(new Date());

        File source =
                ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.FILE);

        String destination =
                reportDir
                        + File.separator
                        + name
                        + "_"
                        + date
                        + ".png";

        FileUtils.copyFile(source,
                new File(destination));

        return destination;
    }
}