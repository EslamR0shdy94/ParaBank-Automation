package Tests;

import Pages.LoginPage;
import Pages.TransferFundsPage;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class TransferFundsTest extends BaseTest {

    @Test(description = "Verify transfer funds between two accounts")
    public void testTransferFunds() throws InterruptedException {
        // 1. Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("john", "demo");

        // 2. Navigate to Transfer Funds
        driver.findElement(By.linkText("Transfer Funds")).click();

        // 3. Fill the form
        TransferFundsPage transferFundsPage = new TransferFundsPage(driver);
        transferFundsPage.selectFromAccount("12345"); // Replace with actual ID if dynamic
        transferFundsPage.selectToAccount("54321");   // Replace with actual ID if dynamic
        transferFundsPage.enterAmount("100");
        transferFundsPage.clickTransfer();

        // 4. Optional wait
        Thread.sleep(2000);

        // 5. Assert confirmation
//        String confirmation = transferFundsPage.getConfirmationMessage();
//        String confirmationLower = confirmation.toLowerCase();

        String confirmation = driver.findElement(By.id("rightPanel")).getText();
        System.out.println("Confirmation text: " + confirmation);
        boolean isSuccessful = confirmation.contains("Transfer Complete")
                || confirmation.contains("has been transferred")
                || confirmation.contains("See Account Activity");

        assertTrue(isSuccessful, "Transfer failed or confirmation not found.");

        // 6. Screenshot
        saveScreenshotWithStep("Funds transferred successfully.");
    }
}
