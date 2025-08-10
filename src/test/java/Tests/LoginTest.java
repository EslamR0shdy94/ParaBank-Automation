package Tests;

import Pages.BasePage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;

@Epic("Para Bank")
@Feature("Login")
@Story("Positive Scenarios")

public class LoginTest extends BaseTest {

    @Test(description = "Test successful login")
    public void testValidLogin() {

        BasePage loginPage = new BasePage(driver);
        loginPage.login("john", "demo");

        assertTrue(driver.getPageSource().contains("Log Out"), "Login failed or 'Log Out' not found.");

        // Screenshot
        saveScreenshotWithStep(" LogIn success for Valid user: ");
    }
}
