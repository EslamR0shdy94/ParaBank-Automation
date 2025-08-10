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
@Story("Positive Scenarios")

public class RequestLoanTest extends BaseTest {

    private void  LoginValidUser() {
        BasePage validlogin = new BasePage(driver);
        validlogin.login("john", "demo");
    }

    @Test(description = "Request loan with valid amount and verify approval or denial", priority = 1)
    public void testLoanRequestFlow() {
        String loanAmount = "200";

        // Login
        LoginValidUser();

        // Go to Accounts Overview page to get account with enough balance
        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String accountId = accountsPage.getAccountWitheBalanceBiggerThanLoan(Double.parseDouble(loanAmount));

        double accountBalance = accountsPage.getAccountBalance(accountId);

        if (accountBalance <= Double.parseDouble(loanAmount)) {
            throw new RuntimeException("No account found with balance greater than loan amount");
        }

        // Go to Request Loan page
        driver.findElement(By.linkText("Request Loan")).click();
        RequestLoanPage loanPage = new RequestLoanPage(driver);

        // Fill the form
        loanPage.fillLoanForm(loanAmount, "50", accountId);

        saveScreenshotWithStep("Before submitting loan request");

        // Submit loan request
        loanPage.clickApplyNow();

        // Check result
        boolean approved = loanPage.isLoanApproved();
        boolean denied = loanPage.isLoanDenied();

        saveScreenshotWithStep("After submitting loan request");

        // Assert either approved or denied
        assertTrue(approved, "Loan status is Denied " +"*"+ denied + "*");

        if (approved) {
            System.out.println("Loan was approved.");
        } else {
            System.out.println("Loan was denied.");
        }
    }

    @Test(description = "Loan Request with Zero Down Payment", priority = 2)
    public void testZeroDownPayment() {
        String loanAmount = "200";

        // Go to Accounts Overview page to get account with enough balance
        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsPage = new AccountsOverviewPage(driver);
        String accountId = accountsPage.getAccountWitheBalanceBiggerThanLoan(Double.parseDouble(loanAmount));

        double accountBalance = accountsPage.getAccountBalance(accountId);

        if (accountBalance <= Double.parseDouble(loanAmount)) {
            throw new RuntimeException("No account found with balance greater than loan amount");
        }

        // Go to Request Loan page
        driver.findElement(By.linkText("Request Loan")).click();
        RequestLoanPage loanPage = new RequestLoanPage(driver);
        // Fill the form
        loanPage.fillLoanForm(loanAmount, "0", accountId);

        saveScreenshotWithStep("Before submitting loan request (Zero Down Payment)");

        // Submit loan request
        loanPage.clickApplyNow();

        // Check result
        boolean approved = loanPage.isLoanApproved();
        boolean denied = loanPage.isLoanDenied();

        saveScreenshotWithStep("After submitting loan request (Zero Down Payment)");

        // Assert if denied
        assertTrue(approved, "Loan status is Denied " +"*"+ denied + "*");

        if (approved) {
            System.out.println("Loan was approved.");
        } else {
            System.out.println("Loan was denied.");
        }
    }
}
