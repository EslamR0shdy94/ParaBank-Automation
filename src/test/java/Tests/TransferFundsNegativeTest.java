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
@Story("Negative Scenarios")

public class TransferFundsNegativeTest extends BaseTest {

    private void  LoginValidUser() {
        BasePage validlogin = new BasePage(driver);
        validlogin.login("john", "demo");
    }

    @Test(description = "Transfer funds from account with positive balance to zero balance account with zero amount", priority = 1)
    public void testTransferFundsWithZeroAmount() throws InterruptedException {
        // 1. Login
        LoginValidUser();

        // 2. Get account with positive balance
        driver.findElement(By.linkText("Accounts Overview")).click();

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
        transferFundsPage.enterAmount("0");

        saveScreenshotWithStep("Before Submit transfer funds with zero amount:");

        transferFundsPage.clickTransfer();

        // 5. Wait
        Thread.sleep(2000);

        // 6. Assert confirmation
        String error = driver.findElement(By.id("rightPanel")).getText();
        System.out.println("Error Message text: " + error);
        boolean isFail = error != null && (
                error.contains("Transfer denied") ||
                        error.contains("enter accepted amount") ||
                        error.contains("not allowed")
        );

        // 7. Screenshot
        saveScreenshotWithStep("Funds not allowed to transfer with zero amount : ");

        assertTrue(isFail, "Transfer confirmation.");

        driver.findElement(By.linkText("Accounts Overview")).click();

        saveScreenshotWithStep("Accounts balance after transfer funds.");
    }

    @Test(description = "Transfer funds from account with positive balance to zero balance account with Negative amount", priority = 2)
    public void testTransferFundsWithNegativeAmount() throws InterruptedException {

        // 2. Get account with positive balance
        driver.findElement(By.linkText("Accounts Overview")).click();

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
        transferFundsPage.enterAmount("-200");

        saveScreenshotWithStep("Before Submit transfer funds with Negative amount:");

        transferFundsPage.clickTransfer();

        // 5. Wait
        Thread.sleep(1000);

        // 6. Assert confirmation
        String error = driver.findElement(By.id("rightPanel")).getText();
        System.out.println("Error Message text: " + error);
        boolean isFail = error != null && (
                error.contains("Transfer denied") ||
                        error.contains("enter accepted amount") ||
                        error.contains("not allowed")
        );

        // 7. Screenshot
        saveScreenshotWithStep("Funds not allowed to transfer with Negative amount: ");

        assertTrue(isFail, "Transfer confirmation.");

        driver.findElement(By.linkText("Accounts Overview")).click();

        saveScreenshotWithStep("Accounts balance after transfer funds.");
    }

    @Test(description = "Transfer funds from account with positive balance to zero balance account with Empty amount", priority = 2)
    public void testTransFundsWithEmptyAmount() throws InterruptedException {

        // 2. Get account with positive balance
        driver.findElement(By.linkText("Accounts Overview")).click();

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

        // 3. Navigate to Transfer Funds
        driver.findElement(By.linkText("Transfer Funds")).click();

        // 4. Fill the form
        TransferFundsPage transferFundsPage = new TransferFundsPage(driver);
        transferFundsPage.selectFromAccount(fromAccountId);
        transferFundsPage.selectToAccount(toAccountId);
        transferFundsPage.enterAmount("");

        saveScreenshotWithStep("Before Submit transfer funds with Empty amount:");

        transferFundsPage.clickTransfer();

        // 5. Wait
        Thread.sleep(1000);

        // 6. Assert confirmation
        String error = driver.findElement(By.id("rightPanel")).getText();
        System.out.println("Error Message text: " + error);
        boolean isFail = error != null && (
                error.contains("Please enter valid amount") ||
                        error.contains("enter accepted amount") ||
                        error.contains("not allowed")
        );

        // 7. Screenshot
        saveScreenshotWithStep("Funds not allowed to transfer funds with Empty amount:");

        assertTrue(isFail, "Transfer confirmation.");
        driver.findElement(By.linkText("Accounts Overview")).click();

        saveScreenshotWithStep("Accounts balance after transfer funds.");
    }

    @Test(description = "Transfer funds from account with positive balance to zero balance account with (Alphabets) amount", priority = 2)
    public void testTransFundsWithNonNumericAmount() throws InterruptedException {

        // 2. Get account with positive balance
        driver.findElement(By.linkText("Accounts Overview")).click();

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

        // 3. Navigate to Transfer Funds
        driver.findElement(By.linkText("Transfer Funds")).click();

        // 4. Fill the form
        TransferFundsPage transferFundsPage = new TransferFundsPage(driver);
        transferFundsPage.selectFromAccount(fromAccountId);
        transferFundsPage.selectToAccount(toAccountId);
        transferFundsPage.enterAmount("fssfes");

        saveScreenshotWithStep("Before Submit transfer funds with (Alphabets) Non-Numeric amount:");

        transferFundsPage.clickTransfer();

        // 5. Wait
        Thread.sleep(2000);

        // 6. Assert confirmation
        String error = driver.findElement(By.id("rightPanel")).getText();
        System.out.println("Error Message text: " + error);
        boolean isfail = error != null && (
                error.contains("Please enter valid amount") ||
                        error.contains("enter accepted amount") ||
                        error.contains("not allowed")
        );

        // 7. Screenshot
        saveScreenshotWithStep("Funds not allowed to transfer Funds (Alphabets) Non-Numeric amount:");

        assertTrue(isfail, "Transfer confirmation.");
        driver.findElement(By.linkText("Accounts Overview")).click();

        saveScreenshotWithStep("Accounts balance after transfer funds.");
    }

    @Test(description = "Transfer funds from account with Negative or Zero balance to Positive balance account with Positive amount", priority = 2)
    public void testTransferFundsFromZeroOrNegativeAccToPositiveAcc() throws InterruptedException {

        // 2. Get account with positive balance
        driver.findElement(By.linkText("Accounts Overview")).click();

        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String toAccountId = accountsPage.getAccountIdWithPositiveBalance();
        String fromAccountId = accountsPage.getAccountIdWithZeroBalance();
        if (fromAccountId == null) {
            fromAccountId = accountsPage.getAccountIdWithNegativeBalance();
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

        saveScreenshotWithStep("Before Submit transfer funds from Negative or Zero balance Account:");

        transferFundsPage.clickTransfer();

        // 5. Wait
        Thread.sleep(2000);

        // 6. Assert confirmation
        String error = driver.findElement(By.id("rightPanel")).getText();
        System.out.println("Error Message text: " + error);
        boolean isFail = error != null && (
                error.contains("Transfer denied") ||
                        error.contains("enter accepted amount") ||
                        error.contains("not allowed")
        );

        // 7. Screenshot
        saveScreenshotWithStep("Funds not allowed to transfer funds from Negative or Zero balance Account:");

        assertTrue(isFail, "Transfer confirmation.");
        driver.findElement(By.linkText("Accounts Overview")).click();

        saveScreenshotWithStep("Accounts balance after transfer funds.");
    }

    @Test(description = "Transfer funds from account with Negative or Zero balance to Positive balance account with Negative amount", priority = 2)
    public void testTransFundsFromZeroOrNegAccToPosAccWithNegativeAmount() throws InterruptedException {

        // 2. Get account with positive balance
        driver.findElement(By.linkText("Accounts Overview")).click();

        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String toAccountId = accountsPage.getAccountIdWithPositiveBalance();
        String fromAccountId = accountsPage.getAccountIdWithZeroBalance();
        if (fromAccountId == null) {
            fromAccountId = accountsPage.getAccountIdWithNegativeBalance();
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
        transferFundsPage.enterAmount("-100");

        saveScreenshotWithStep("Before Submit transfer funds from Negative or Zero balance Account with Negative amount:");

        transferFundsPage.clickTransfer();

        // 5. Wait
        Thread.sleep(2000);

        // 6. Assert confirmation
        String error = driver.findElement(By.id("rightPanel")).getText();
        System.out.println("Error Message text: " + error);
        boolean isFail = error != null && (
                error.contains("Transfer denied") ||
                        error.contains("enter accepted amount") ||
                        error.contains("not allowed")
        );

        // 7. Screenshot
        saveScreenshotWithStep("Funds not allowed to transfer funds from Negative or Zero balance Account with Negative amount:");

        assertTrue(isFail, "Transfer confirmation.");
        driver.findElement(By.linkText("Accounts Overview")).click();

        saveScreenshotWithStep("Accounts balance after transfer funds.");
    }

}
