package Tests;

import Pages.FindTransactionsPage;
import Pages.LoginPage;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class FindTransactionsTest extends BaseTest {

    @Test(description = "Search for transactions by amount")
    public void testFindTransactionsByAmount() throws InterruptedException {
        // 1. Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("john", "demo");

        // 2. Navigate to Find Transactions
        driver.findElement(By.linkText("Find Transactions")).click();

        // 3. Fill and search
        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.selectFromAccount("12900");
        findPage.enterAmount("200");
        findPage.clickFindByAmount();

        Thread.sleep(2000);
        // 4. Verify
        String results = findPage.getResultsText();
        saveScreenshotWithStep("Results from transaction ID search: \n" + results);
        assertTrue(findPage.isResultDisplayed(), "Transaction result not displayed.");
        assertTrue(findPage.getResultsText().toLowerCase().contains("date")
                        || findPage.getResultsText().matches(".*\\d{2}-\\d{2}-\\d{4}.*"),
                "No valid result content found.");
    }
    @Test(description = "Search for transactions by specific date")
    public void testFindTransactionsByDate() throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("john", "demo");

        driver.findElement(By.linkText("Find Transactions")).click();

        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.selectFromAccount("12900");
        findPage.enterDate("08-03-2025");
        findPage.clickFindByDate();

        saveScreenshotWithStep("Find transaction by date results");

        assertTrue(findPage.isResultDisplayed(), "Transaction result not displayed.");
        assertTrue(findPage.getResultsText().toLowerCase().contains("date")
                        || findPage.getResultsText().matches(".*\\d{2}-\\d{2}-\\d{4}.*"),
                "No valid result content found.");
    }
    @Test(description = "Search for transactions by date range")
    public void testFindTransactionsByDateRange() throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("john", "demo");

        driver.findElement(By.linkText("Find Transactions")).click();

        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.selectFromAccount("12900");
        findPage.enterFromDate("07-01-2025");
        findPage.enterToDate("08-01-2025");
        findPage.clickFindByDateRange();

        saveScreenshotWithStep("Find transaction by date range results");

        assertTrue(findPage.isResultDisplayed(), "Transaction result not displayed.");
        assertTrue(findPage.getResultsText().contains("Date") || findPage.getResultsText().matches(".*\\d+.*"),
                "No result data found.");
    }
    @Test(description = "Search for transaction by ID")
    public void testFindTransactionById() throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("john", "demo");

        driver.findElement(By.linkText("Find Transactions")).click();

        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.selectFromAccount("12900");
        findPage.enterTransactionId("21025");
        findPage.clickFindByTransactionId();

        saveScreenshotWithStep("Find transaction by ID");

        assertTrue(findPage.isResultDisplayed(), "Transaction result not displayed.");
        assertTrue(findPage.getResultsText().contains("12345")
                        || findPage.getResultsText().toLowerCase().contains("transaction"),
                "Transaction ID not found in results.");
    }

}
