package Tests;

import Pages.AccountsOverviewPage;
import Pages.BasePage;
import Pages.OpenAccountPage;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;

@Epic("Para Bank")
@Feature("Accounts Overview")
@Story("Positive Scenarios")

public class AccountsOverviewTest extends BaseTest {

    @Test(description = "Verify newly created account appears in Accounts Overview", priority = 1)
    public void testNewAccountAppearsInOverview() throws InterruptedException {
        // 1. Login
        BasePage loginPage = new BasePage(driver);
        loginPage.login("john", "demo");

        // 2. Open New Account
        driver.findElement(By.linkText("Open New Account")).click();
        OpenAccountPage openAccountPage = new OpenAccountPage(driver);
        openAccountPage.selectAccountType("SAVINGS");
        openAccountPage.selectFromAccount();
        openAccountPage.clickOpenAccount();

        String newAccountId = openAccountPage.getNewAccountId();

        // 3. Navigate to Accounts Overview
        driver.findElement(By.linkText("Accounts Overview")).click();
        Thread.sleep(1000);
        AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage(driver);

        // 4. Assert that new account is listed
        assertTrue(accountsOverviewPage.isAccountDisplayed(newAccountId),
                "New account ID not found in Accounts Overview!");

        // 5. Screenshot
        saveScreenshotWithStep("Verified new account in Accounts Overview: " + newAccountId);
    }
}
