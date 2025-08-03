package Tests;

import Pages.HomePage;
import Pages.LoginPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class LogoutTest extends BaseTest {

    @Test(description = "User can log out successfully")
    public void testLogout() {
        // 1. Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("john", "demo");

        // 2. Logout
        HomePage home = new HomePage(driver);
        home.clickLogout();

        // 3. Assert we're back on Login page
        assertTrue(driver.getCurrentUrl().contains("index.htm"), "Did not return to login page");

        // screenshot
        saveScreenshotWithStep("After logout");
    }
}
