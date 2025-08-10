package Tests;

import Pages.BasePage;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;

@Epic("Para Bank")
@Feature("Login")
@Story("Negative Scenarios")

public class LoginNegativeTests extends BaseTest {

    @Test(description = "Login with invalid username", priority = 1)
    public void testLoginWithInvalidUsername() {

        BasePage loginPage = new BasePage(driver);

        loginPage.login("invalidUser", "demo");

        saveScreenshotWithStep("Tried logging in with invalid User.");
        String actualError = loginPage.getErrorMessage();
        assertTrue(actualError.contains("could not be verified"), "Expected error message not found: " + actualError);
    }


    @Test(description = "Login with invalid password", priority = 2)
    public void testLoginWithInvalidPassword() {

        driver.findElement(By.linkText("home")).click();

        BasePage loginPage = new BasePage(driver);

        loginPage.login("john", "wrongpassword");

        saveScreenshotWithStep("Tried logging in with invalid Password.");
        String actualError = loginPage.getErrorMessage();
        assertTrue(actualError.contains("could not be verified"), "Expected error not found."+ actualError);
    }

    @Test(description = "Login with empty username", priority = 2)
    public void testLoginWithEmptyUsername() {

        driver.findElement(By.linkText("home")).click();
        BasePage loginPage = new BasePage(driver);

        loginPage.login("", "demo");

        saveScreenshotWithStep("Tried logging in with empty User.");
        String actualError = loginPage.getErrorMessage();

        assertTrue(actualError.contains("Please enter a username and password"), "Expected error not found."+ actualError);
    }

    @Test(description = "Login with empty password", priority = 2)
    public void testLoginWithEmptyPassword() {

        driver.findElement(By.linkText("home")).click();
        BasePage loginPage = new BasePage(driver);

        loginPage.login("john", "");

        saveScreenshotWithStep("Tried logging in with empty Password.");
        String actualError = loginPage.getErrorMessage();

        assertTrue(actualError.contains("Please enter a username and password"), "Expected error not found."+ actualError);
    }

    @Test(description = "Login with empty username and password", priority = 2)
    public void testLoginWithEmptyUsernameAndPassword() {

        driver.findElement(By.linkText("home")).click();
        BasePage loginPage = new BasePage(driver);

        loginPage.login("", "");

        saveScreenshotWithStep("Tried logging in with empty username and password.");
        String actualError = loginPage.getErrorMessage();

        assertTrue(actualError.contains("Please enter a username and password"), "Expected error not found."+ actualError);
    }
}
