package tests;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.BaseTest;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(
                config.getProperty("username"),// reads "Admin" from config
                config.getProperty("password"));  // reads "admin123" from config

        git add .
        // Verify login was successful - explicit wait for dashboard
        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(30));
        wait.until(ExpectedConditions.urlContains("dashboard"));
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("dashboard"),
                "Login failed! Dashboard not loaded.");
        System.out.println("✅ Valid Login Test PASSED!");
    }

    @Test
    public void invalidLoginTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("wrongUser", "wrongPass");

        // Verify error message appears
        String currentUrl = driver.getCurrentUrl();
        Assert.assertFalse(currentUrl.contains("dashboard"),
                "Invalid login should not reach dashboard!");
        System.out.println("✅ Invalid Login Test PASSED!");
    }

    @Test
    public void emptyUsernameTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("", config.getProperty("password"));
        Assert.assertFalse(
                driver.getCurrentUrl().contains("dashboard"),
                "Empty username should fail!");
        System.out.println("✅ Empty Username Test PASSED!");
    }

    @Test
    public void emptyPasswordTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(config.getProperty("username"), "");
        Assert.assertFalse(
                driver.getCurrentUrl().contains("dashboard"),
                "Empty password should fail!");
        System.out.println("✅ Empty Password Test PASSED!");
    }

    @Test
    public void emptyBothFieldsTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("", "");
        Assert.assertFalse(
                driver.getCurrentUrl().contains("dashboard"),
                "Empty fields should fail!");
        System.out.println("✅ Empty Both Fields Test PASSED!");
    }
}