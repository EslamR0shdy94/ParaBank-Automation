package Tests;

import Pages.AccountsOverviewPage;
import Pages.BasePage;
import Pages.BillPayPage;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertTrue;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;

@Epic("Para Bank")
@Feature("Bill Pay")
@Story("Positive Scenarios")


public class BillPayTest extends BaseTest {

    @Test(description = "Pay a bill and verify success message")
    public void testBillPayment() {
        // 1. Login
        BasePage validlogin = new BasePage(driver);
        validlogin.login("john", "demo");

        // 2. Get account with positive balance
        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String accountId = accountsPage.getAccountIdWithPositiveBalance();
        assertNotNull(accountId, "No account with positive balance found.");

        // 3. Navigate to Bill Pay
        driver.findElement(By.linkText("Bill Pay")).click();

        // 4. Fill and submit payment using dynamic account ID
        BillPayPage billPayPage = new BillPayPage(driver);
        billPayPage.fillPaymentForm(
                "Eslam", "123 Main St", "Cairo", "Giza", "12345",
                "01012345678", accountId,accountId, "250", accountId
        );

        saveScreenshotWithStep("Before submit Bill pay : ");

        billPayPage.submitPayment();

        // 5. Confirm success
        String confirmation = billPayPage.getConfirmationMessage();
        assertTrue(confirmation.contains("Bill Payment Complete"), "Payment confirmation not found.");

        // 6. Screenshot
        saveScreenshotWithStep("Bill payment success: " + confirmation);
    }

}
