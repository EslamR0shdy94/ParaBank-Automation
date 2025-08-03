package Tests;

import Pages.BillPayPage;
import Pages.LoginPage;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class BillPayTest extends BaseTest {

    @Test(description = "Pay a bill and verify success message")
    public void testBillPayment() throws InterruptedException {
        // 1. Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("john", "demo");

        // 2. Navigate to Bill Pay
        driver.findElement(By.linkText("Bill Pay")).click();

        // 3. Fill and submit payment
        BillPayPage billPayPage = new BillPayPage(driver);
        billPayPage.fillPaymentForm(
                "Eslam", "123 Main St", "Cairo", "Giza", "12345",
                "01012345678", "123456", "250"
        ,"54321");
        billPayPage.submitPayment();

        // 4. Confirm success
        String confirmation = billPayPage.getConfirmationMessage();
        assertTrue(confirmation.contains("Bill Payment Complete"), "Payment confirmation not found.");

        // 5. Screenshot
        saveScreenshotWithStep("Bill payment success: " + confirmation);
    }
}
