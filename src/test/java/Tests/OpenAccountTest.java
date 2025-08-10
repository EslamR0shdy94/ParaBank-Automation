package Tests;

import Pages.BasePage;
import Pages.OpenAccountPage;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;

@Epic("Para Bank")
@Feature("Open New Account")
@Story("Positive Scenarios")

public class OpenAccountTest extends BaseTest {

    @Test(description = "Open new savings account")
    public void testOpenNewSavingsAccount() {
        // 1. Login
        BasePage validlogin = new BasePage(driver);
        validlogin.login("john", "demo");

        // 2. Navigate to Open Account
        driver.findElement(By.linkText("Open New Account")).click();

        // 3. Fill and submit
        OpenAccountPage openAccountPage = new OpenAccountPage(driver);
        openAccountPage.selectAccountType("SAVINGS");
        openAccountPage.selectFromAccount();

        saveScreenshotWithStep("Before submit Open new savings account: ");

        openAccountPage.clickOpenAccount();

        // 4. Verify new account created
        String newId = openAccountPage.getNewAccountId();
        assertTrue(newId.matches("\\d+"), "New account ID not found!");

        // 5. Screenshot
        saveScreenshotWithStep("New Saving account created with ID: " + newId);
    }


    @Test(description = "Open new Checking account")
    public void testOpenNewCheckingAccount() {

        // 2. Navigate to Open Account
        driver.findElement(By.linkText("Open New Account")).click();

        // 3. Fill and submit
        OpenAccountPage openAccountPage = new OpenAccountPage(driver);
        openAccountPage.selectAccountType("CHECKING");
        openAccountPage.selectFromAccount();

        saveScreenshotWithStep("Before submit Open new Checking account: ");

        openAccountPage.clickOpenAccount();

        // 4. Verify new account created
        String newId = openAccountPage.getNewAccountId();
        assertTrue(newId.matches("\\d+"), "New account ID not found!");

        // 5. Screenshot
        saveScreenshotWithStep("New Checking account created with ID: " + newId);
    }
}
