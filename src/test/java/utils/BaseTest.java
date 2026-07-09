package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class BaseTest {

    public WebDriver driver;
    public Properties config;

    @BeforeMethod
    public void setUp() throws IOException {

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
            // CI mode — headless (no visible browser)
            options.addArguments("--headless");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--disable-gpu");
            options.addArguments("--window-size=1920,1080");
            System.out.println("🤖 Running in CI headless mode");
        } else {
            // Local mode — normal visible browser
            System.out.println("💻 Running in local normal mode");
        }

        // Setup browser
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get(config.getProperty("baseUrl"));
        driver.manage().timeouts().implicitlyWait(
                java.time.Duration.ofSeconds(10));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}