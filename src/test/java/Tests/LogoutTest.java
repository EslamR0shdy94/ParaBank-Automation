package Tests;

import Pages.*;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;

@Epic("Para Bank")
@Feature("Logout")
@Story("Positive Scenarios")

public class LogoutTest extends BaseTest {

    @Test(description = "User can log out successfully From Home Page", priority = 1)
    public void testLogoutFromHomePage() {

        BasePage home = new BasePage(driver);
        // 1. Login
        home.login("john","demo");
        // 2. Logout
        saveScreenshotWithStep("Before logout from Home page");
        home.clickLogout();

        // 3. Assert we're back on Login page
        assertTrue(driver.getCurrentUrl().contains("index.htm"), "Did not return to login page");

        // screenshot
        saveScreenshotWithStep("After logout from Home page");
    }

    @Test(description = "User can log out successfully from Open New Account page", priority = 2)
    public void testLogoutFromOpenNewAccPage() {

        OpenAccountPage openAcc = new OpenAccountPage(driver);

        // 1. Login
        openAcc.login("john","demo");
        driver.findElement(By.linkText("Open New Account")).click();
        // 2. Logout
        saveScreenshotWithStep("Before logout from Open New Account page");
        openAcc.clickLogout();

        // 3. Assert we're back on Login page
        assertTrue(driver.getCurrentUrl().contains("index.htm"), "Did not return to login page");

        // screenshot
        saveScreenshotWithStep("After logout from Open New Account page");
    }

    @Test(description = "User can log out successfully from Account Overview page", priority = 2)
    public void testLogoutFromAccOverviewPage() {

        AccountsOverviewPage AccOverview = new AccountsOverviewPage(driver);
        // 1. Login
        AccOverview.login("john","demo");

        driver.findElement(By.linkText("Accounts Overview")).click();
        // 2. Logout

        saveScreenshotWithStep("Before logout from Account Overview page");
        AccOverview.clickLogout();

        // 3. Assert we're back on Login page
        assertTrue(driver.getCurrentUrl().contains("index.htm"), "Did not return to login page");

        // screenshot
        saveScreenshotWithStep("After logout from Account Overview page");
    }

    @Test(description = "User can log out successfully from Transfer Funds page", priority = 2)
    public void testLogoutFromTransferFundsPage() {

        TransferFundsPage transferfunds = new TransferFundsPage(driver);
        // 1. Login
        transferfunds.login("john","demo");

        driver.findElement(By.linkText("Transfer Funds")).click();
        // 2. Logout

        saveScreenshotWithStep("Before logout from Transfer Funds page");
        transferfunds.clickLogout();

        // 3. Assert we're back on Login page
        assertTrue(driver.getCurrentUrl().contains("index.htm"), "Did not return to login page");

        // screenshot
        saveScreenshotWithStep("After logout from Transfer Funds page");
    }

    @Test(description = "User can log out successfully from Bill Pay page", priority = 2)
    public void testLogoutFromBillPayPage() {

        BillPayPage billPay = new BillPayPage(driver);
        // 1. Login
        billPay.login("john","demo");

        driver.findElement(By.linkText("Bill Pay")).click();
        // 2. Logout

        saveScreenshotWithStep("Before logout from Bill Pay page");
        billPay.clickLogout();

        // 3. Assert we're back on Login page
        assertTrue(driver.getCurrentUrl().contains("index.htm"), "Did not return to login page");

        // screenshot
        saveScreenshotWithStep("After logout from Bill Pay page");
    }

    @Test(description = "User can log out successfully from Find Transactions page", priority = 2)
    public void testLogoutFromFindTransPage() {

        FindTransactionsPage findTrans = new FindTransactionsPage(driver);
        // 1. Login
        findTrans.login("john","demo");

        driver.findElement(By.linkText("Find Transactions")).click();
        // 2. Logout

        saveScreenshotWithStep("Before logout from Find Transactions page");

        findTrans.clickLogout();

        // 3. Assert we're back on Login page
        assertTrue(driver.getCurrentUrl().contains("index.htm"), "Did not return to login page");

        // screenshot
        saveScreenshotWithStep("After logout from Find Transactions page");
    }

    @Test(description = "User can log out successfully from Update Contact Info page", priority = 2)
    public void testLogoutFromUpdateInfoPage() {

        UpdateContactInfoPage updateInfo = new UpdateContactInfoPage(driver);
        // 1. Login
        updateInfo.login("john","demo");

        driver.findElement(By.linkText("Update Contact Info")).click();
        // 2. Logout

        saveScreenshotWithStep("Before logout from Update Contact Info page");

        updateInfo.clickLogout();

        // 3. Assert we're back on Login page
        assertTrue(driver.getCurrentUrl().contains("index.htm"), "Did not return to login page");

        // screenshot
        saveScreenshotWithStep("After logout from Update Contact Info page");
    }

    @Test(description = "User can log out successfully from Request Loan page", priority = 2)
    public void testLogoutFromRequestLoanPage() {

        RequestLoanPage requestLoan = new RequestLoanPage(driver);
        // 1. Login
        requestLoan.login("john","demo");

        driver.findElement(By.linkText("Request Loan")).click();
        // 2. Logout

        saveScreenshotWithStep("Before logout from Request Loan page");

        requestLoan.clickLogout();

        // 3. Assert we're back on Login page
        assertTrue(driver.getCurrentUrl().contains("index.htm"), "Did not return to login page");

        // screenshot
        saveScreenshotWithStep("After logout from Request Loan page");
    }

}
