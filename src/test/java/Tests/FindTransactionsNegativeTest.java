package Tests;

import Pages.FindTransactionsPage;
import Pages.LoginPage;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class FindTransactionsNegativeTest extends BaseTest {

    void navigateToFindTransactions() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("john", "demo");
        driver.findElement(By.linkText("Find Transactions")).click();
    }

    @Test(description = "Search with Wrong Transaction ID")
    public void testWrongTransactionId() {
        navigateToFindTransactions();
        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.enterTransactionId("999999999");
        findPage.clickFindByTransactionId();

        String error = findPage.getTransactionIdError();
        saveScreenshotWithStep("Invalid Transaction ID error: " + error);
        assertTrue(error.toLowerCase().contains("invalid transaction") || !findPage.isResultDisplayed(),
                "Expected error or no results for Wrong Transaction ID.");
    }
    @Test(description = "Search with invalid Transaction ID")
    public void testInvalidTransactionId() {
        navigateToFindTransactions();
        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.enterTransactionId("dd99d9");
        findPage.clickFindByTransactionId();

        String error = findPage.getTransactionIdError();
        saveScreenshotWithStep("Invalid Transaction ID error: " + error);
        assertTrue(error.toLowerCase().contains("invalid transaction") || !findPage.isResultDisplayed(),
                "Expected validation message for invalid Transaction ID.");
    }
    @Test(description = "Search with Empty Transaction ID Field")
    public void testEmptyTransactionId() {
        navigateToFindTransactions();
        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.enterTransactionId("");
        findPage.clickFindByTransactionId();

        String error = findPage.getTransactionIdError();
        saveScreenshotWithStep("Invalid Transaction ID error: " + error);
        assertTrue(error.toLowerCase().contains("invalid transaction ") || error.toLowerCase().contains("no transaction") || !findPage.isResultDisplayed(),
                "Expected validation message for Empty Transaction ID.");
    }

    @Test(description = "Search with non-numeric amount")
    public void testNonNumericAmount() {
        navigateToFindTransactions();
        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.enterAmount("abxsxc"); // Invalid input
        findPage.clickFindByAmount();

        String error = findPage.getAmountError();
        saveScreenshotWithStep("Non-numeric amount error: " + error);
        assertTrue(error.toLowerCase().contains("invalid amount") || error.toLowerCase().contains("please enter") || !findPage.isResultDisplayed(),
                "Expected validation message for non-numeric amount.");
    }

    @Test(description = "Search with Negative Amount")
    public void testNegativeAmountField() {
        navigateToFindTransactions();
        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.enterAmount("-500");
        findPage.clickFindByAmount();
        String error = findPage.getAmountError();

        saveScreenshotWithStep("Invalid amount");
        assertTrue(error.toLowerCase().contains("invalid amount") || error.toLowerCase().contains("please enter") || !findPage.isResultDisplayed(),
                "Expected validation message for Negative Value amount.");
    }
    @Test(description = "Search with empty Amount field")
    public void testEmptyAmountField() {
        navigateToFindTransactions();
        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.clickFindByAmount();
        String error = findPage.getAmountError();

        saveScreenshotWithStep("Invalid amount");
        assertTrue(error.toLowerCase().contains("invalid amount") || !findPage.isResultDisplayed(),
                "Expected validation message for empty Amount.");
    }

    @Test(description = "Search with invalid date format")
    public void testInvalidDateFormat() {
        navigateToFindTransactions();
        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.enterDate("03082025"); // Wrong format
        findPage.clickFindByDate();

        String error = findPage.getDateError();
        saveScreenshotWithStep("Invalid date error: " + error);
        assertTrue(error.toLowerCase().contains("invalid date format") || error.toLowerCase().contains("please enter") || !findPage.isResultDisplayed(),
                "Expected validation Message for bad date format.");
    }
    @Test(description = "Search with Empty date Field")
    public void testEmptyDateField() {
        navigateToFindTransactions();
        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.enterDate(""); // Wrong format
        findPage.clickFindByDate();

        String error = findPage.getDateError();
        saveScreenshotWithStep("Invalid date error: " + error);
        assertTrue(error.toLowerCase().contains("invalid date format") || error.toLowerCase().contains("please enter") || !findPage.isResultDisplayed(),
                "Expected validation Message for Empty date field.");
    }
    @Test(description = "Search with reversed date Format")
    public void testReversedDateFormat() {
        navigateToFindTransactions();
        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.enterDate("2025-08-03"); // Wrong format
        findPage.clickFindByDate();

        String error = findPage.getDateError();
        saveScreenshotWithStep("Invalid date error: " + error);
        assertTrue(error.toLowerCase().contains("invalid date format") || error.toLowerCase().contains("please enter") || !findPage.isResultDisplayed(),
                "Expected validation Message for bad date format.");
    }
    @Test(description = "Search with Not date Format (alphabets)")
    public void testNotDateFormat() {
        navigateToFindTransactions();
        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.enterDate("mm-dd-yyyy"); // Wrong format
        findPage.clickFindByDate();

        String error = findPage.getDateError();
        saveScreenshotWithStep("Not date Format error: " + error);
        assertTrue(error.toLowerCase().contains("invalid date format") || error.toLowerCase().contains("please enter") || !findPage.isResultDisplayed(),
                "Expected validation Message for bad date format.");
    }

    @Test(description = "Search with empty date range")
    public void testEmptyDateRange() {
        navigateToFindTransactions();
        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.enterFromDate("");
        findPage.enterToDate("");
        findPage.clickFindByDateRange();
        String error = findPage.getDateRangeError();
        saveScreenshotWithStep("Empty date range Field");
        assertTrue(error.toLowerCase().contains("invalid date format") || error.toLowerCase().contains("please enter") || !findPage.isResultDisplayed(),
                "Expected validation Message for Empty date field.");
    }
    @Test(description = "Search with Invalid date range")
    public void testInvalidDateRange() {
        navigateToFindTransactions();
        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.enterFromDate("01082025");
        findPage.enterToDate("03082025");
        findPage.clickFindByDateRange();
        String error = findPage.getDateRangeError();
        saveScreenshotWithStep("Invalid date range input");
        assertTrue(error.toLowerCase().contains("invalid date format") || error.toLowerCase().contains("please enter") || !findPage.isResultDisplayed(),
                "Expected validation Message for Invalid date format.");
    }
    @Test(description = "Search with (alphabets) on date range")
    public void testNotDateFormatRange() {
        navigateToFindTransactions();
        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.enterFromDate("mm-dd-yyyy");
        findPage.enterToDate("mm-dd-yyyy");
        findPage.clickFindByDateRange();
        String error = findPage.getDateRangeError();
        saveScreenshotWithStep("wrong date range input");
        assertTrue(error.toLowerCase().contains("invalid date format") || error.toLowerCase().contains("please enter") || !findPage.isResultDisplayed(),
                "Expected validation Message for bad date format.");
    }
    @Test(description = "Search with reversed date range")
    public void testReverseDateRange() {
        navigateToFindTransactions();
        FindTransactionsPage findPage = new FindTransactionsPage(driver);
        findPage.enterFromDate("2025-08-01");
        findPage.enterToDate("2025-08-03");
        findPage.clickFindByDateRange();
        String error = findPage.getDateRangeError();
        saveScreenshotWithStep("Reversed date range input");
        assertTrue(error.toLowerCase().contains("invalid date format") || error.toLowerCase().contains("please enter") || !findPage.isResultDisplayed(),
                "Expected validation Message for bad date format.");
    }
}
