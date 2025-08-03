package Tests;

import Pages.LoginPage;
import Pages.OpenAccountPage;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class OpenAccountTest extends BaseTest {

    @Test(description = "Open new savings account")
    public void testOpenNewAccount() {
        // 1. Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("john", "demo");

        // 2. Navigate to Open Account
        driver.findElement(By.linkText("Open New Account")).click();

        // 3. Fill and submit
        OpenAccountPage openAccountPage = new OpenAccountPage(driver);
        openAccountPage.selectAccountType("SAVINGS");
        openAccountPage.selectFromAccount();
        openAccountPage.clickOpenAccount();

        // 4. Verify new account created
        String newId = openAccountPage.getNewAccountId();
        assertTrue(newId.matches("\\d+"), "New account ID not found!");

        // 5. Screenshot
        saveScreenshotWithStep("New account created with ID: " + newId);
    }
}
