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
@Story("Negative Scenarios")

public class FindTransactionsNegativeTest extends BaseTest {

    private void  LoginValidUser() {
        BasePage validlogin = new BasePage(driver);
        validlogin.login("john", "demo");

    }

    @Test(description = "Search with Wrong Transaction ID", priority = 1)
    public void testWrongTransactionId() {
        LoginValidUser();

        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String accountId = accountsPage.getAccountIdWithPositiveBalance();
        // 2. Navigate to Find Transactions
        driver.findElement(By.linkText("Find Transactions")).click();

        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.selectFromAccount(accountId);
        findPage.enterTransactionId("999999999");
        findPage.clickFindByTransactionId();

        String error = findPage.getTransactionIdError();
        saveScreenshotWithStep("Invalid Transaction ID error: " + error);
        assertTrue(error.toLowerCase().contains("invalid transaction") || !findPage.isResultDisplayed(),
                "Expected error or no results for Wrong Transaction ID.");
    }
    @Test(description = "Search with invalid Transaction ID", priority = 2)
    public void testInvalidTransactionId() {

        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String accountId = accountsPage.getAccountIdWithPositiveBalance();
        // 2. Navigate to Find Transactions
        driver.findElement(By.linkText("Find Transactions")).click();

        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.selectFromAccount(accountId);
        findPage.enterTransactionId("dd99d9");
        findPage.clickFindByTransactionId();

        String error = findPage.getTransactionIdError();
        saveScreenshotWithStep("Invalid Transaction ID error: " + error);
        assertTrue(error.toLowerCase().contains("invalid transaction") || !findPage.isResultDisplayed(),
                "Expected validation message for invalid Transaction ID.");
    }
    @Test(description = "Search with Empty Transaction ID Field", priority = 3)
    public void testEmptyTransactionId() {

        driver.findElement(By.linkText("Accounts Overview")).click();

        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String accountId = accountsPage.getAccountIdWithPositiveBalance();
        // 2. Navigate to Find Transactions
        driver.findElement(By.linkText("Find Transactions")).click();

        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.selectFromAccount(accountId);
        findPage.enterTransactionId("");
        findPage.clickFindByTransactionId();

        String error = findPage.getTransactionIdError();
        saveScreenshotWithStep("Invalid Transaction ID error: " + error);
        assertTrue(error.toLowerCase().contains("invalid transaction ") || error.toLowerCase().contains("no transaction") || !findPage.isResultDisplayed(),
                "Expected validation message for Empty Transaction ID.");
    }

    @Test(description = "Search with non-numeric amount", priority = 4)
    public void testNonNumericAmount() {

        driver.findElement(By.linkText("Accounts Overview")).click();

        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String accountId = accountsPage.getAccountIdWithPositiveBalance();
        // 2. Navigate to Find Transactions
        driver.findElement(By.linkText("Find Transactions")).click();

        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.selectFromAccount(accountId);
        findPage.enterAmount("abxsxc"); // Invalid input
        findPage.clickFindByAmount();

        String error = findPage.getAmountError();
        saveScreenshotWithStep("Non-numeric amount error: " + error);
        assertTrue(error.toLowerCase().contains("invalid amount") || error.toLowerCase().contains("please enter") || !findPage.isResultDisplayed(),
                "Expected validation message for non-numeric amount.");
    }

    @Test(description = "Search with Negative Amount", priority = 5)
    public void testNegativeAmountField() {

        driver.findElement(By.linkText("Accounts Overview")).click();

        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String accountId = accountsPage.getAccountIdWithPositiveBalance();
        // 2. Navigate to Find Transactions
        driver.findElement(By.linkText("Find Transactions")).click();

        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.selectFromAccount(accountId);
        findPage.enterAmount("-500");
        findPage.clickFindByAmount();
        String error = findPage.getAmountError();

        saveScreenshotWithStep("Invalid amount");
        assertTrue(error.toLowerCase().contains("invalid amount") || error.toLowerCase().contains("please enter") || !findPage.isResultDisplayed(),
                "Expected validation message for Negative Value amount.");
    }
    @Test(description = "Search with empty Amount field", priority = 6)
    public void testEmptyAmountField() {

        driver.findElement(By.linkText("Accounts Overview")).click();

        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String accountId = accountsPage.getAccountIdWithPositiveBalance();
        // 2. Navigate to Find Transactions
        driver.findElement(By.linkText("Find Transactions")).click();

        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.selectFromAccount(accountId);
        findPage.clickFindByAmount();
        String error = findPage.getAmountError();

        saveScreenshotWithStep("Invalid amount");
        assertTrue(error.toLowerCase().contains("invalid amount") || !findPage.isResultDisplayed(),
                "Expected validation message for empty Amount.");
    }

    @Test(description = "Search with invalid date format", priority = 7)
    public void testInvalidDateFormat() {

        driver.findElement(By.linkText("Accounts Overview")).click();

        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String accountId = accountsPage.getAccountIdWithPositiveBalance();
        // 2. Navigate to Find Transactions
        driver.findElement(By.linkText("Find Transactions")).click();

        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.selectFromAccount(accountId);
        findPage.enterDate("03082025"); // Wrong format
        findPage.clickFindByDate();

        String error = findPage.getDateError();
        saveScreenshotWithStep("Invalid date error: " + error);
        assertTrue(error.toLowerCase().contains("invalid date format") || error.toLowerCase().contains("please enter") || !findPage.isResultDisplayed(),
                "Expected validation Message for bad date format.");
    }
    @Test(description = "Search with Empty date Field", priority = 8)
    public void testEmptyDateField() {

        driver.findElement(By.linkText("Accounts Overview")).click();

        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String accountId = accountsPage.getAccountIdWithPositiveBalance();
        // 2. Navigate to Find Transactions
        driver.findElement(By.linkText("Find Transactions")).click();

        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.selectFromAccount(accountId);
        findPage.enterDate(""); // Wrong format
        findPage.clickFindByDate();

        String error = findPage.getDateError();
        saveScreenshotWithStep("Invalid date error: " + error);
        assertTrue(error.toLowerCase().contains("invalid date format") || error.toLowerCase().contains("please enter") || !findPage.isResultDisplayed(),
                "Expected validation Message for Empty date field.");
    }
    @Test(description = "Search with reversed date Format", priority = 9)
    public void testReversedDateFormat() {

        driver.findElement(By.linkText("Accounts Overview")).click();

        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String accountId = accountsPage.getAccountIdWithPositiveBalance();
        // 2. Navigate to Find Transactions
        driver.findElement(By.linkText("Find Transactions")).click();

        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.selectFromAccount(accountId);
        findPage.enterDate("2025-08-03"); // Wrong format
        findPage.clickFindByDate();

        String error = findPage.getDateError();
        saveScreenshotWithStep("Invalid date error: " + error);
        assertTrue(error.toLowerCase().contains("invalid date format") || error.toLowerCase().contains("please enter") || !findPage.isResultDisplayed(),
                "Expected validation Message for bad date format.");
    }
    @Test(description = "Search with Not date Format (alphabets)", priority = 10)
    public void testNotDateFormat() {

        driver.findElement(By.linkText("Accounts Overview")).click();

        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String accountId = accountsPage.getAccountIdWithPositiveBalance();
        // 2. Navigate to Find Transactions
        driver.findElement(By.linkText("Find Transactions")).click();

        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.selectFromAccount(accountId);
        findPage.enterDate("mm-dd-yyyy"); // Wrong format
        findPage.clickFindByDate();

        String error = findPage.getDateError();
        saveScreenshotWithStep("Not date Format error: " + error);
        assertTrue(error.toLowerCase().contains("invalid date format") || error.toLowerCase().contains("please enter") || !findPage.isResultDisplayed(),
                "Expected validation Message for bad date format.");
    }

    @Test(description = "Search with empty date range", priority = 11)
    public void testEmptyDateRange() {

        driver.findElement(By.linkText("Accounts Overview")).click();

        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String accountId = accountsPage.getAccountIdWithPositiveBalance();
        // 2. Navigate to Find Transactions
        driver.findElement(By.linkText("Find Transactions")).click();

        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.selectFromAccount(accountId);
        findPage.enterFromDate("");
        findPage.enterToDate("");
        findPage.clickFindByDateRange();
        String error = findPage.getDateRangeError();
        saveScreenshotWithStep("Empty date range Field");
        assertTrue(error.toLowerCase().contains("invalid date format") || error.toLowerCase().contains("please enter") || !findPage.isResultDisplayed(),
                "Expected validation Message for Empty date field.");
    }
    @Test(description = "Search with Invalid date range", priority = 12)
    public void testInvalidDateRange() {

        driver.findElement(By.linkText("Accounts Overview")).click();

        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String accountId = accountsPage.getAccountIdWithPositiveBalance();
        // 2. Navigate to Find Transactions
        driver.findElement(By.linkText("Find Transactions")).click();

        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.selectFromAccount(accountId);
        findPage.enterFromDate("01082025");
        findPage.enterToDate("03082025");
        findPage.clickFindByDateRange();
        String error = findPage.getDateRangeError();
        saveScreenshotWithStep("Invalid date range input");
        assertTrue(error.toLowerCase().contains("invalid date format") || error.toLowerCase().contains("please enter") || !findPage.isResultDisplayed(),
                "Expected validation Message for Invalid date format.");
    }
    @Test(description = "Search with (alphabets) on date range", priority = 13)
    public void testNotDateFormatRange() {

        driver.findElement(By.linkText("Accounts Overview")).click();

        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String accountId = accountsPage.getAccountIdWithPositiveBalance();
        // 2. Navigate to Find Transactions
        driver.findElement(By.linkText("Find Transactions")).click();

        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.selectFromAccount(accountId);
        findPage.enterFromDate("mm-dd-yyyy");
        findPage.enterToDate("mm-dd-yyyy");
        findPage.clickFindByDateRange();
        String error = findPage.getDateRangeError();
        saveScreenshotWithStep("wrong date range input");
        assertTrue(error.toLowerCase().contains("invalid date format") || error.toLowerCase().contains("please enter") || !findPage.isResultDisplayed(),
                "Expected validation Message for bad date format.");
    }
    @Test(description = "Search with reversed date range", priority = 14)
    public void testReverseDateRange() {

        driver.findElement(By.linkText("Accounts Overview")).click();

        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String accountId = accountsPage.getAccountIdWithPositiveBalance();
        // 2. Navigate to Find Transactions
        driver.findElement(By.linkText("Find Transactions")).click();

        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.selectFromAccount(accountId);
        findPage.enterFromDate("2025-08-01");
        findPage.enterToDate("2025-08-03");
        findPage.clickFindByDateRange();
        String error = findPage.getDateRangeError();
        saveScreenshotWithStep("Reversed date range input");
        assertTrue(error.toLowerCase().contains("invalid date format") || error.toLowerCase().contains("please enter") || !findPage.isResultDisplayed(),
                "Expected validation Message for bad date format.");
    }
}
