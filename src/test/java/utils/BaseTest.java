package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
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

        // Setup browser
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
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