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

        loginPage.enterUsername(config.getProperty("username"));
        logStep("Step 1: Entered username - Admin");

        loginPage.enterPassword(config.getProperty("password"));
        logStep("Step 2: Entered password");

        loginPage.clickLogin();
        logStep("Step 3: Clicked login button");

        WebDriverWait wait = new WebDriverWait(driver,
                java.time.Duration.ofSeconds(30));
        wait.until(ExpectedConditions.urlContains("dashboard"));

        String currentUrl = driver.getCurrentUrl();
        logStep("Step 4: Dashboard loaded - URL: " + currentUrl);

        Assert.assertTrue(currentUrl.contains("dashboard"),
                "Login failed! Dashboard not loaded.");
        System.out.println("✅ Valid Login Test PASSED!");
    }
    @Test
    public void invalidLoginTest() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("wrongUser", "wrongPass");
        logStep("Step 1: Entered wrong credentials - login attempted");

        String currentUrl = driver.getCurrentUrl();
        logStep("Step 2: Verifying login failed - current URL: " + currentUrl);

        Assert.assertFalse(currentUrl.contains("dashboard"),
                "Invalid login should not reach dashboard!");
        System.out.println("✅ Invalid Login Test PASSED!");
    }

    @Test
    public void emptyUsernameTest() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("", config.getProperty("password"));
        logStep("Step 1: Entered empty username with valid password");

        String currentUrl = driver.getCurrentUrl();
        logStep("Step 2: Verifying login failed - current URL: " + currentUrl);

        Assert.assertFalse(currentUrl.contains("dashboard"),
                "Empty username should fail!");
        System.out.println("✅ Empty Username Test PASSED!");
    }

    @Test
    public void emptyPasswordTest() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(config.getProperty("username"), "");
        logStep("Step 1: Entered username with empty password");

        String currentUrl = driver.getCurrentUrl();
        logStep("Step 2: Verifying login failed - current URL: " + currentUrl);

        Assert.assertFalse(currentUrl.contains("dashboard"),
                "Empty password should fail!");
        System.out.println("✅ Empty Password Test PASSED!");
    }

    @Test
    public void emptyBothFieldsTest() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("", "");
        logStep("Step 1: Entered both fields empty");

        String currentUrl = driver.getCurrentUrl();
        logStep("Step 2: Verifying login failed - current URL: " + currentUrl);

        Assert.assertFalse(currentUrl.contains("dashboard"),
                "Empty fields should fail!");
        System.out.println("✅ Empty Both Fields Test PASSED!");
    }
}