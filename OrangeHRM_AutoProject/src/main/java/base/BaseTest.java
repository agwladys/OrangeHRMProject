package base;

import com.aventstack.extentreports.ExtentReports;
import com.beust.jcommander.Parameters;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;

import utilities.ConfigReader;
import utilities.DriverManager;
import utilities.ExtentReportManager;
import utilities.Log;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;
    protected ExtentReports extent;

    @BeforeSuite(alwaysRun = true)
    public void beforeSuite() {
        // Initialize ExtentReports once per suite
        String reportPath = System.getProperty("user.dir") + "/test-output/ExtentReport.html";
        extent = ExtentReportManager.getInstance(reportPath);
        Log.info("ExtentReports initialized at: " + reportPath);
    }

  
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional String baseUrl) {
        // Load config
        ConfigReader.load();
        String url = (baseUrl != null && !baseUrl.isBlank()) ? baseUrl : ConfigReader.get("baseUrl");
        boolean headless = Boolean.parseBoolean(ConfigReader.get("headless", "false"));
        int implicitWait = Integer.parseInt(ConfigReader.get("implicitWait", "0")); // prefer explicit waits

        // Driver setup
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        if (headless) {
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
        } else {
            options.addArguments("--start-maximized");
        }
        options.addArguments("--disable-gpu");
        options.addArguments("--no-sandbox");        // useful for Linux CI
        options.addArguments("--disable-dev-shm-usage");

        driver = new ChromeDriver(options);
        DriverManager.setDriver(driver);

        // Timeouts
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(
                Long.parseLong(ConfigReader.get("pageLoadTimeout", "60"))));
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(
                Long.parseLong(ConfigReader.get("scriptTimeout", "30"))));

        driver.get(url);
        Log.info("Navigated to: " + url);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        // Optionally log test result to Extent here if you don’t handle it elsewhere
        try {
            if (extent != null) {
                // Example:
                // ExtentReportManager.logResult(extent, result);
            }
        } catch (Exception e) {
            Log.error("Failed to log result to Extent: " + e.getMessage());
        } finally {
            if (driver != null) {
                driver.quit();
                DriverManager.unload();
                Log.info("Browser closed.");
            }
        }
    }

    @AfterSuite(alwaysRun = true)
    public void afterSuite() {
        if (extent != null) {
            extent.flush();
            Log.info("Extent report flushed.");
        }
    }
}

