package Tests;

import Pages.AccountsOverviewPage;
import Pages.BasePage;
import Pages.FindTransactionsPage;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;

@Epic("Para Bank")
@Feature("Find Transactions")
@Story("Positive Scenarios")

public class FindTransactionsTest extends BaseTest {

    private void LoginValidUser() {
        BasePage validlogin = new BasePage(driver);
        validlogin.login("john", "demo");
    }

    @Test(description = "Search for transactions by amount", priority = 1)
    public void testFindTransactionsByAmount() throws InterruptedException {
        LoginValidUser();

        driver.findElement(By.linkText("Accounts Overview")).click();

        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String accountId = accountsPage.getAccountIdWithPositiveBalance();
        // 2. Navigate to Find Transactions
        driver.findElement(By.linkText("Find Transactions")).click();

        // 3. Fill and search
        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.selectFromAccount(accountId);
        findPage.enterAmount("200");

        saveScreenshotWithStep("Before submit Search for transactions by amount: ");

        findPage.clickFindByAmount();

        Thread.sleep(2000);
        // 4. Verify
        String results = findPage.getResultsText();
        saveScreenshotWithStep("Results from transaction ID search: \n" + results);

        assertTrue(findPage.isResultDisplayed(), "Transaction result not displayed.");

        assertTrue(results.toLowerCase().contains("date")
                        || results.matches(".*\\d{2}-\\d{2}-\\d{4}.*"),
                "No valid result content found.");
    }
    @Test(description = "Search for transactions by specific date", priority = 2)
    public void testFindTransactionsByDate()  {

        driver.findElement(By.linkText("Accounts Overview")).click();

        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String accountId = accountsPage.getAccountIdWithPositiveBalance();
        driver.findElement(By.linkText("Find Transactions")).click();

        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.selectFromAccount(accountId);
        findPage.enterDate("08-05-2025");

        saveScreenshotWithStep("Before submit Search for transactions by specific date: ");

        findPage.clickFindByDate();

        saveScreenshotWithStep("Find transaction by date results");

        assertTrue(findPage.isResultDisplayed(), "Transaction result not displayed.");
        assertTrue(findPage.getResultsText().toLowerCase().contains("date")
                        || findPage.getResultsText().matches(".*\\d{2}-\\d{2}-\\d{4}.*"),
                "No valid result content found.");
    }
    @Test(description = "Search for transactions by date range", priority = 2)
    public void testFindTransactionsByDateRange()  {

        driver.findElement(By.linkText("Accounts Overview")).click();

        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String accountId = accountsPage.getAccountIdWithPositiveBalance();
        driver.findElement(By.linkText("Find Transactions")).click();

        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.selectFromAccount(accountId);
        findPage.enterFromDate("07-01-2025");
        findPage.enterToDate("08-01-2025");

        saveScreenshotWithStep("Before submit Search for transactions by specific date range: ");

        findPage.clickFindByDateRange();

        saveScreenshotWithStep("Find transaction by date range results");

        assertTrue(findPage.isResultDisplayed(), "Transaction result not displayed.");
        assertTrue(findPage.getResultsText().contains("Date") || findPage.getResultsText().matches(".*\\d+.*"),
                "No result data found.");
    }
    @Test(description = "Search for transaction by ID", priority = 2)
    public void testFindTransactionById()  {

        driver.findElement(By.linkText("Accounts Overview")).click();

        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String accountId = accountsPage.getAccountIdWithPositiveBalance();

        driver.findElement(By.linkText("Find Transactions")).click();

        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.selectFromAccount(accountId);
        findPage.enterTransactionId("60985");

        saveScreenshotWithStep("Before submit Search for transactions by ID: ");

        findPage.clickFindByTransactionId();

        saveScreenshotWithStep("Find transaction by ID");

        assertTrue(findPage.isResultDisplayed(), "Transaction result not displayed.");
        assertTrue(findPage.getResultsText().contains("12345")
                        || findPage.getResultsText().toLowerCase().contains("transaction"),
                "Transaction ID not found in results.");
    }

}
