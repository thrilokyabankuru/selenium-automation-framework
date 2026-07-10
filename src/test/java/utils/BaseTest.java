package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class BaseTest {

    public WebDriver driver;
    public Properties config;
    public ExtentReports extent;
    public ExtentTest test;

    @BeforeMethod
    public void setUp(java.lang.reflect.Method method) throws IOException {

        // Start ExtentReport for this test
        extent = ExtentReportManager.getInstance();
        test = extent.createTest(method.getName());
        test.log(Status.INFO, "Starting test: " + method.getName());

        // Load config.properties
        config = new Properties();
        FileInputStream fis = new FileInputStream(
                "src/test/resources/config.properties");
        config.load(fis);

        // Setup Chrome options
        ChromeOptions options = new ChromeOptions();

        // Check if running on CI server
        String ciEnvironment = System.getenv("CI");
        if (ciEnvironment != null && ciEnvironment.equals("true")) {
            // CI mode — headless
            options.addArguments("--headless");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--disable-gpu");
            options.addArguments("--window-size=1920,1080");
            System.out.println("Running in CI headless mode");
        } else {
            // Local mode — normal visible browser
            System.out.println("Running in local normal mode");
        }

        // Setup browser
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get(config.getProperty("baseUrl"));
        driver.manage().timeouts().implicitlyWait(
                java.time.Duration.ofSeconds(20));

        test.log(Status.INFO, "Browser launched and navigated to: "
                + config.getProperty("baseUrl"));
    }

    // Level 3 - Log every step with screenshot
    public void logStep(String stepDescription) {
        try {
            String base64Screenshot = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.BASE64);
            test.log(Status.INFO, stepDescription)
                    .addScreenCaptureFromBase64String(base64Screenshot);
        } catch (Exception e) {
            test.log(Status.INFO, stepDescription);
        }
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        // Check if test passed or failed
        if (result.getStatus() == ITestResult.FAILURE) {
            // Capture screenshot on failure
            String base64Screenshot = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.BASE64);
            test.fail("Test FAILED: " + result.getThrowable())
                    .addScreenCaptureFromBase64String(base64Screenshot);
        } else {
            test.pass("Test PASSED: " + result.getName());
        }

        // Flush report — this actually writes to HTML file
        extent.flush();

        // Close browser
        if (driver != null) {
            driver.quit();
        }
    }
}