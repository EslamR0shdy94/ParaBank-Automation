package Tests;

import Pages.AccountsOverviewPage;
import Pages.BasePage;
import Pages.TransferFundsPage;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;

@Epic("Para Bank")
@Feature("Transfer Funds")
@Story("Positive Scenarios")

public class TransferFundsTest extends BaseTest {

    @Test(description = "Transfer funds from account with positive balance to zero balance account")
    public void testTransferFunds() throws InterruptedException {

        // 1. Login
        BasePage validlogin = new BasePage(driver);
        validlogin.login("john", "demo");

        // 2. Get account with positive balance
        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String fromAccountId = accountsPage.getAccountIdWithPositiveBalance();
        String toAccountId = accountsPage.getAccountIdWithZeroBalance();
        if (toAccountId == null) {
            toAccountId = accountsPage.getAccountIdWithNegativeBalance();
        }

        //  Validate retrieved account IDs
        if (fromAccountId == null || toAccountId == null) {
            throw new RuntimeException("Valid accounts not found: fromAccountId=" + fromAccountId + ", toAccountId=" + toAccountId);
        }
        saveScreenshotWithStep("Accounts balance before transfer funds.");

        // 3. Navigate to Transfer Funds
        driver.findElement(By.linkText("Transfer Funds")).click();

        // 4. Fill the form
        TransferFundsPage transferFundsPage = new TransferFundsPage(driver);
        transferFundsPage.selectFromAccount(fromAccountId);
        transferFundsPage.selectToAccount(toAccountId);
        transferFundsPage.enterAmount("100");

        saveScreenshotWithStep("Before Submit transfer funds :");

        transferFundsPage.clickTransfer();

        // 5. Wait
        Thread.sleep(2000);

        // 6. Assert confirmation
        String confirmation = driver.findElement(By.id("rightPanel")).getText();
        System.out.println("Confirmation text: " + confirmation);
        boolean isSuccessful = confirmation != null && (
                confirmation.contains("Transfer Complete") ||
                        confirmation.contains("has been transferred") ||
                        confirmation.contains("See Account Activity")
        );

        // 7. Screenshot
        saveScreenshotWithStep("Funds transferred successfully:");

        assertTrue(isSuccessful, "Transfer failed or confirmation not found.");
        driver.findElement(By.linkText("Accounts Overview")).click();

        saveScreenshotWithStep("Accounts balance after transfer funds.");



    }
}
