package Tests;

import Pages.LoginPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class LoginNegativeTests extends BaseTest {

    @Test(description = "Login with invalid username")
    public void testLoginWithInvalidUsername() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("invalidUser", "demo");
        saveScreenshotWithStep("Tried logging in with invalid User.");
        String actualError = loginPage.getErrorMessage();
        assertTrue(actualError.contains("could not be verified"), "Expected error message not found: " + actualError);
    }


    @Test(description = "Login with invalid password")
    public void testLoginWithInvalidPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("john", "wrongPass");
        saveScreenshotWithStep("Tried logging in with invalid Password.");
        String actualError = loginPage.getErrorMessage();
        assertTrue(actualError.contains("could not be verified"), "Expected error not found.");
    }

    @Test(description = "Login with empty username")
    public void testLoginWithEmptyUsername() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("", "demo");
        saveScreenshotWithStep("Tried logging in with empty User.");
        String actualError = loginPage.getErrorMessage();

        assertTrue(actualError.contains("Please enter a username and password"), "Expected error not found.");
    }

    @Test(description = "Login with empty password")
    public void testLoginWithEmptyPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("john", "");
        saveScreenshotWithStep("Tried logging in with empty Password.");
        String actualError = loginPage.getErrorMessage();

        assertTrue(actualError.contains("Please enter a username and password"), "Expected error not found.");
    }

    @Test(description = "Login with empty username and password")
    public void testLoginWithEmptyUsernameAndPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("", "");
        saveScreenshotWithStep("Tried logging in with empty username and password.");
        String actualError = loginPage.getErrorMessage();

        assertTrue(actualError.contains("Please enter a username and password"), "Expected error not found.");
    }
}
