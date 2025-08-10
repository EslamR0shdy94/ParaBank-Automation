package Tests;

import Pages.*;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;

@Epic("Para Bank")
@Feature("Request Loan")
@Story("Negative Scenarios")

public class RequestLoanNegativeTest extends BaseTest {

        private void  LoginValidUser() {
            BasePage validlogin = new BasePage(driver);
            validlogin.login("john", "demo");
        }

    @Test(description = "Loan Request with Empty Loan Amount", priority = 1)
    public void testEmptyLoanAmount() {
        // Login
        LoginValidUser();

        // Go to Accounts Overview page to get account with enough balance
        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String accountId = accountsPage.getAccountIdWithPositiveBalance();

        // Go to Request Loan page
        driver.findElement(By.linkText("Request Loan")).click();
        RequestLoanPage loanPage = new RequestLoanPage(driver);

        // Fill the form
        loanPage.fillLoanForm("", "50", accountId);

        saveScreenshotWithStep("Before submitting loan request (Empty Loan Amount)");

        // Submit loan request
        loanPage.clickApplyNow();

        // Check result
        String status = loanPage.getLoanStatusMessage();
        boolean denied = loanPage.isLoanDenied();

        saveScreenshotWithStep("After submitting loan request (Empty Loan Amount)");

        // Assert either approved or denied
        assertTrue(status.toLowerCase().contains("valid") && status.toLowerCase().contains("amount") || denied,
                "Loan Amount shouldn't be Empty");
    }

    @Test(description = "Loan Request with Negative Loan Amount", priority = 2)
    public void testNegativeLoanAmount() {

        // Go to Accounts Overview page to get account with enough balance
        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String accountId = accountsPage.getAccountIdWithPositiveBalance();

        // Go to Request Loan page
        driver.findElement(By.linkText("Request Loan")).click();
        RequestLoanPage loanPage = new RequestLoanPage(driver);

        // Fill the form
        loanPage.fillLoanForm("-500", "50", accountId);

        saveScreenshotWithStep("Before submitting loan request (Negative Loan Amount)");

        // Submit loan request
        loanPage.clickApplyNow();

        // Check result
        boolean denied = loanPage.isLoanDenied();

        saveScreenshotWithStep("After submitting loan request (Negative Loan Amount)");

        // Assert if denied
        assertTrue(denied,
                "Loan Amount shouldn't be Negative");
    }

    @Test(description = "Loan Request with Zero Loan Amount", priority = 2)
    public void testZeroLoanAmount() {

        // Go to Accounts Overview page to get account with enough balance
        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String accountId = accountsPage.getAccountIdWithPositiveBalance();

        // Go to Request Loan page
        driver.findElement(By.linkText("Request Loan")).click();
        RequestLoanPage loanPage = new RequestLoanPage(driver);

        // Fill the form
        loanPage.fillLoanForm("0", "50", accountId);

        saveScreenshotWithStep("Before submitting loan request (Zero Loan Amount)");

        // Submit loan request
        loanPage.clickApplyNow();

        // Check result
        String status = loanPage.getLoanStatusMessage();
        boolean denied = loanPage.isLoanDenied();

        saveScreenshotWithStep("After submitting loan request (Zero Loan Amount)");

        // Assert if denied
        assertTrue(status.toLowerCase().contains("valid") && status.toLowerCase().contains("amount") || denied,
                "Loan Amount shouldn't be Zero");
    }

    @Test(description = "Loan Request with Empty Down Payment", priority = 2)
    public void testEmptyDownPayment() {

        // Go to Accounts Overview page to get account with enough balance
        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String accountId = accountsPage.getAccountIdWithPositiveBalance();

        // Go to Request Loan page
        driver.findElement(By.linkText("Request Loan")).click();
        RequestLoanPage loanPage = new RequestLoanPage(driver);

        // Fill the form
        loanPage.fillLoanForm("200", "", accountId);

        saveScreenshotWithStep("Before submitting loan request (Empty Down Payment)");

        // Submit loan request
        loanPage.clickApplyNow();

        // Check result
        String status = loanPage.getLoanStatusMessage();
        boolean denied = loanPage.isLoanDenied();

        saveScreenshotWithStep("After submitting loan request (Empty Down Payment)");

        // Assert if denied
        assertTrue(status.toLowerCase().contains("valid") && status.toLowerCase().contains("amount") || denied,
                " Down Payment shouldn't be Empty");
    }

    @Test(description = "Loan Request with Negative Down Payment", priority = 2)
    public void testNegativeDownPayment() {

        // Go to Accounts Overview page to get account with enough balance
        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String accountId = accountsPage.getAccountIdWithPositiveBalance();

        // Go to Request Loan page
        driver.findElement(By.linkText("Request Loan")).click();
        RequestLoanPage loanPage = new RequestLoanPage(driver);

        // Fill the form
        loanPage.fillLoanForm("200", "-20", accountId);

        saveScreenshotWithStep("Before submitting loan request (Negative Down Payment)");

        // Submit loan request
        loanPage.clickApplyNow();

        // Check result
        String status = loanPage.getLoanStatusMessage();
        boolean denied = loanPage.isLoanDenied();

        saveScreenshotWithStep("After submitting loan request (Negative Down Payment)");

        // Assert if denied
        assertTrue(status.toLowerCase().contains("valid") && status.toLowerCase().contains("amount") || denied,
                " Down Payment shouldn't be Negative");
    }

    @Test(description = "Loan Request with Negative Account", priority = 2)
    public void testNegativeAccount() {

        // Go to Accounts Overview page to get account with enough balance
        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String accountId = accountsPage.getAccountIdWithNegativeBalance();

        if (accountId == null) {
            accountId = accountsPage.getAccountIdWithZeroBalance();
        }

        // Go to Request Loan page
        driver.findElement(By.linkText("Request Loan")).click();
        RequestLoanPage loanPage = new RequestLoanPage(driver);

        // Fill the form
        loanPage.fillLoanForm("200", "20", accountId);

        saveScreenshotWithStep("Before submitting loan request (Negative Account)");

        // Submit loan request
        loanPage.clickApplyNow();

        // Check result
        String status = loanPage.getLoanStatusMessage();
        boolean denied = loanPage.isLoanDenied();

        saveScreenshotWithStep("After submitting loan request (Negative Account)");

        // Assert if denied
        assertTrue(status.toLowerCase().contains("valid") && status.toLowerCase().contains("account") || denied,
                " Account shouldn't be Negative Balance");
    }

    @Test(description = "Loan Request with Zero Account", priority = 2)
    public void testZeroAccount() {

        // Go to Accounts Overview page to get account with enough balance
        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String accountId = accountsPage.getAccountIdWithZeroBalance();

        if (accountId == null) {
            accountId = accountsPage.getAccountIdWithNegativeBalance();
        }

        // Go to Request Loan page
        driver.findElement(By.linkText("Request Loan")).click();
        RequestLoanPage loanPage = new RequestLoanPage(driver);

        // Fill the form
        loanPage.fillLoanForm("200", "20", accountId);

        saveScreenshotWithStep("Before submitting loan request (Zero Account)");

        // Submit loan request
        loanPage.clickApplyNow();

        // Check result
        String status = loanPage.getLoanStatusMessage();
        boolean denied = loanPage.isLoanDenied();

        saveScreenshotWithStep("After submitting loan request (Zero Account)");

        // Assert if denied
        assertTrue(status.toLowerCase().contains("valid") && status.toLowerCase().contains("account") || denied,
                " Account shouldn't be Zero Balance");
    }

    @Test(description = "Request loan with Account Lower Than Loan and verify approval or denial", priority = 2)
    public void testAccountLowerThanLoan() {

        String loanAmount = "500";

        // Go to Accounts Overview page to get account with enough balance
        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String accountId = accountsPage.getAccountWitheBalanceLowerThanLoan(Double.parseDouble(loanAmount));

        double accountBalance = accountsPage.getAccountBalance(accountId);

        if (accountBalance >= Double.parseDouble(loanAmount)) {
            throw new RuntimeException("No account found with balance lower than loan amount");
        }

        // Go to Request Loan page
        driver.findElement(By.linkText("Request Loan")).click();
        RequestLoanPage loanPage = new RequestLoanPage(driver);

        // Fill the form
        loanPage.fillLoanForm(loanAmount, "50", accountId);

        saveScreenshotWithStep("Before submitting loan request with balance lower than loan amount");

        // Submit loan request
        loanPage.clickApplyNow();

        // Check result
        String status = loanPage.getLoanStatusMessage();
        boolean denied = loanPage.isLoanDenied();

        saveScreenshotWithStep("After submitting loan request with balance lower than loan amount");

        // Assert either approved or denied
        assertTrue(status.toLowerCase().contains("valid") && status.toLowerCase().contains("account") || denied,
                " Account Balance should be Bigger Than Loan Amount");
    }
}
