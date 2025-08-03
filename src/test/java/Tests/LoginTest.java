package Tests;

import Pages.LoginPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class LoginTest extends BaseTest {

    @Test(description = "Test successful login")
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("john", "demo");

        assertTrue(driver.getPageSource().contains("Log Out"), "Login failed or 'Log Out' not found.");

        // Screenshot
        saveScreenshotWithStep(" LogIn success for Valid user: ");
    }
}
