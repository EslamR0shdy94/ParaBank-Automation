package Tests;

import Pages.AccountsOverviewPage;
import Pages.BasePage;
import Pages.BillPayPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import java.time.Duration;

import static org.testng.Assert.assertTrue;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;

@Epic("Para Bank")
@Feature("Bill Pay")
@Story("Negative Scenarios")

public class BillPayNegativeTests extends BaseTest {

    private void LoginValidUser() {
        BasePage validlogin = new BasePage(driver);
        validlogin.login("john", "demo");
    }

    @Test(description = "Test All forms Empty submission", priority = 1)
    public void testEmptyFormSubmission() {
        LoginValidUser();

        driver.findElement(By.linkText("Bill Pay")).click();
        BillPayPage billPayPage = new BillPayPage(driver);
        billPayPage.submitPayment();

        String error = billPayPage.getErrorMessage();


        saveScreenshotWithStep("Empty form error: " + error);
        assertTrue(error.toLowerCase().contains("is required"), "Expected required field error message.");

        System.out.println("Test Finished");
    }

    @Test(description = "Test if Transfer fails due to zero balance in From Account", priority = 2)
    public void testTransferFromZeroBalanceAccount() {

        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage(driver);
        String ZeroAccount = accountsOverviewPage.getAccountIdWithZeroBalance();

        driver.findElement(By.linkText("Bill Pay")).click();
        BillPayPage billPayPage = new BillPayPage(driver);

        billPayPage.fillPaymentForm(
                "eslam", "Street 1", "Suez", "SZ", "12345",
                "0101010101", "2244", "2244" ,"200", ZeroAccount);  // from account 2244 = صفر الرصيد

        saveScreenshotWithStep("Before submit Bill pay with Zero balance Account: ");

        billPayPage.submitPayment();
        String error = billPayPage.getErrorMessage();

        saveScreenshotWithStep("Zero balance error: " + error);

        assertTrue(error.toLowerCase().contains("insufficient")
                        || error.toLowerCase().contains("not enough")
                        || error.toLowerCase().contains("failed"),
                "Expected insufficient funds error message.");
    }

    @Test(description = "Test if Transfer fails due to Negative balance in From Account", priority = 3)
    public void testTransferFromNegativeBalanceAccount() {

        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage(driver);
        String NegativeAccount = accountsOverviewPage.getAccountIdWithNegativeBalance();

        driver.findElement(By.linkText("Bill Pay")).click();
        BillPayPage billPayPage = new BillPayPage(driver);

        billPayPage.fillPaymentForm(
                "eslam", "Street 1", "Suez", "SZ", "12345",
                "0101010101", "2244", "2244" ,"200", NegativeAccount); // NEG_ACC = account with -ve balance

        saveScreenshotWithStep("Before submit Bill pay with Negative balance Account: ");

        billPayPage.submitPayment();
        String error = billPayPage.getErrorMessage();

        saveScreenshotWithStep("Negative balance error: " + error);

        assertTrue(error.toLowerCase().contains("insufficient")
                        || error.toLowerCase().contains("not enough")
                        || error.toLowerCase().contains("failed"),
                "Expected negative balance error message.");
    }

    @Test(description = "Test Bill Pay with Negative amount", priority = 4)
    public void testNegativeAmount() {

        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage(driver);
        String PositiveAccount = accountsOverviewPage.getAccountIdWithPositiveBalance();

        driver.findElement(By.linkText("Bill Pay")).click();
        BillPayPage billPayPage = new BillPayPage(driver);

        billPayPage.fillPaymentForm(
                "eslam", "Street 1", "Suez", "SZ", "12345",
                "0101010101", "2244", "2244" ,"-200", PositiveAccount);

        saveScreenshotWithStep("Before submit Bill pay with Negative amount: ");

        billPayPage.submitPayment();
        String error = billPayPage.getErrorMessage();

        saveScreenshotWithStep("Negative amount error: " + error);

        assertTrue(error.toLowerCase().contains("must be greater than zero"), "Expected amount validation error.");
    }

    @Test(description = "Test Bill Pay with Non-numeric amount", priority = 5)
    public void testNonNumericAmount() {

        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage(driver);
        String PositiveAccount = accountsOverviewPage.getAccountIdWithPositiveBalance();

        driver.findElement(By.linkText("Bill Pay")).click();
        BillPayPage billPayPage = new BillPayPage(driver);

        billPayPage.fillPaymentForm(
                "eslam", "Street 1", "Suez", "SZ", "12345",
                "0101010101", "2244", "2244" ,"abcvdf", PositiveAccount);

        saveScreenshotWithStep("Before submit Bill pay with Non-numeric amount: ");

        billPayPage.submitPayment();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("validationModel-amount-invalid")));

        String error = errorElement.getText();

        saveScreenshotWithStep("Non-numeric amount error: " + error);

        assertTrue(error.toLowerCase().contains("valid") && error.toLowerCase().contains("amount"),
                "Expected numeric validation error.");
    }

    @Test(description = "Test Bill Pay with Zero amount", priority = 6)
    public void testZeroAmount() {

        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage(driver);
        String PositiveAccount = accountsOverviewPage.getAccountIdWithPositiveBalance();

        driver.findElement(By.linkText("Bill Pay")).click();
        BillPayPage billPayPage = new BillPayPage(driver);

        billPayPage.fillPaymentForm(
                "eslam", "Street 1", "Suez", "SZ", "12345",
                "0101010101", "2244", "2244" ,"0", PositiveAccount);

        saveScreenshotWithStep("Before submit Bill pay with Zero amount: ");

        billPayPage.submitPayment();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("validationModel-amount-invalid")));

        String error = errorElement.getText();

        saveScreenshotWithStep("zero amount error: " + error);

        assertTrue(error.toLowerCase().contains("valid") && error.toLowerCase().contains("amount"),
                "Expected zero validation error.");
    }

    @Test(description = "Test Bill Pay with Empty amount", priority = 7)
    public void testEmptyAmount() {

        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage(driver);
        String PositiveAccount = accountsOverviewPage.getAccountIdWithPositiveBalance();

        driver.findElement(By.linkText("Bill Pay")).click();
        BillPayPage billPayPage = new BillPayPage(driver);

        billPayPage.fillPaymentForm(
                "eslam", "Street 1", "Suez", "SZ", "12345",
                "0101010101", "2244", "2244" ,"", PositiveAccount);

        saveScreenshotWithStep("Before submit Bill pay with Empty amount: ");

        billPayPage.submitPayment();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("validationModel-amount-empty")));

        String error = errorElement.getText();

        saveScreenshotWithStep("Empty amount error: " + error);

        assertTrue(error.toLowerCase().contains("empty") && error.toLowerCase().contains("amount"),
                "Expected Empty validation error.");
    }

    @Test(description = "Test Bill Pay with Non-numeric (Alphabet) ZIP Code", priority = 8)
    public void testNonNumericZipCode() {

        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage(driver);
        String PositiveAccount = accountsOverviewPage.getAccountIdWithPositiveBalance();

        driver.findElement(By.linkText("Bill Pay")).click();
        BillPayPage billPayPage = new BillPayPage(driver);

        billPayPage.fillPaymentForm(
                "eslam", "Street 1", "Suez", "SZ", "abcd",
                "0101010101", "2244", "2244" ,"200", PositiveAccount);

        saveScreenshotWithStep("Before submit Bill pay with Non-numeric (Alphabet) ZIP Code: ");

        billPayPage.submitPayment();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("validationModel-zipCode")));
        String error = errorElement.getText();

        saveScreenshotWithStep("Non-numeric zip code error: " + error);

        assertTrue(error.toLowerCase().contains("valid") && error.toLowerCase().contains("zip"),
                "Expected numeric validation error.");
    }

    @Test(description = "Test Bill Pay with Empty ZIP Code", priority = 9)
    public void testEmptyZipCode() {

        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage(driver);
        String PositiveAccount = accountsOverviewPage.getAccountIdWithPositiveBalance();

        driver.findElement(By.linkText("Bill Pay")).click();
        BillPayPage billPayPage = new BillPayPage(driver);

        billPayPage.fillPaymentForm(
                "eslam", "Street 1", "Suez", "SZ", "",
                "0101010101", "2244", "2244" ,"200", PositiveAccount);

        saveScreenshotWithStep("Before submit Bill pay with Empty ZIP Code: ");

        billPayPage.submitPayment();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("validationModel-zipCode")));
        String error = errorElement.getText();

        saveScreenshotWithStep("Empty zip code error: " + error);

        assertTrue(error.toLowerCase().contains("required") && error.toLowerCase().contains("zip"),
                "Expected Empty validation error.");
    }

    @Test(description = "Test Bill Pay with Non-numeric (Alphabet) Mobile Number", priority = 10)
    public void testNonNumericMobileNumber() {

        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage(driver);
        String PositiveAccount = accountsOverviewPage.getAccountIdWithPositiveBalance();

        driver.findElement(By.linkText("Bill Pay")).click();
        BillPayPage billPayPage = new BillPayPage(driver);

        billPayPage.fillPaymentForm(
                "eslam", "Street 1", "Suez", "SZ", "12345",
                "abcdefg", "2244", "2244" ,"200", PositiveAccount);

        saveScreenshotWithStep("Before submit Bill pay with Non-numeric (Alphabet) Mobile Number: ");

        billPayPage.submitPayment();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("validationModel-phoneNumber")));

        String error = errorElement.getText();
        saveScreenshotWithStep("Non-numeric (Alphabet) Mobile Number error: " + error);

        assertTrue(error.toLowerCase().contains("valid") && error.toLowerCase().contains("phone") ,
                "Expected numeric validation error.");
    }

    @Test(description = "Test Bill Pay with Empty Mobile Number", priority = 11)
    public void testEmptyMobileNumber() {

        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage(driver);
        String PositiveAccount = accountsOverviewPage.getAccountIdWithPositiveBalance();

        driver.findElement(By.linkText("Bill Pay")).click();
        BillPayPage billPayPage = new BillPayPage(driver);

        billPayPage.fillPaymentForm(
                "eslam", "Street 1", "Suez", "SZ", "12345",
                "", "2244", "2244" ,"200", PositiveAccount);

        saveScreenshotWithStep("Before submit Bill pay with Empty Mobile Number: ");

        billPayPage.submitPayment();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("validationModel-phoneNumber")));

        String error = errorElement.getText();
        saveScreenshotWithStep("Empty Mobile Number error: " + error);

        assertTrue(error.toLowerCase().contains("required") && error.toLowerCase().contains("phone") ,
                "Expected Empty validation error.");
    }

    @Test(description = "Test Bill Pay with Empty State", priority = 12)
    public void testEmptyState() {

        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage(driver);
        String PositiveAccount = accountsOverviewPage.getAccountIdWithPositiveBalance();

        driver.findElement(By.linkText("Bill Pay")).click();
        BillPayPage billPayPage = new BillPayPage(driver);

        billPayPage.fillPaymentForm(
                "eslam", "Street 1", "Suez", "", "12345",
                "0101010101", "2244", "2244" ,"200", PositiveAccount);

        saveScreenshotWithStep("Before submit Bill pay with Empty State: ");

        billPayPage.submitPayment();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("validationModel-state")));

        String error = errorElement.getText();
        saveScreenshotWithStep("Empty State error: " + error);

        assertTrue(error.toLowerCase().contains("required") && error.toLowerCase().contains("state") ,
                "Expected Empty validation error.");
    }

    @Test(description = "Test Bill Pay with Invalid (Numeric) State", priority = 14)
    public void testNumericState() {

        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage(driver);
        String PositiveAccount = accountsOverviewPage.getAccountIdWithPositiveBalance();

        driver.findElement(By.linkText("Bill Pay")).click();
        BillPayPage billPayPage = new BillPayPage(driver);

        billPayPage.fillPaymentForm(
                "eslam", "Street 1", "Suez", "123457", "12345",
                "0101010101", "2244", "2244" ,"200", PositiveAccount);

        saveScreenshotWithStep("Before submit Bill pay with Invalid (Numeric) State: ");

        billPayPage.submitPayment();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("validationModel-state")));

        String error = errorElement.getText();
        saveScreenshotWithStep("invalid (Numeric) State error: " + error);

        assertTrue(error.toLowerCase().contains("valid") && error.toLowerCase().contains("state") ,
                "Expected validation error.");
    }

    @Test(description = "Test Bill Pay with Empty City", priority = 15)
    public void testEmptyCity() {

        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage(driver);
        String PositiveAccount = accountsOverviewPage.getAccountIdWithPositiveBalance();

        driver.findElement(By.linkText("Bill Pay")).click();
        BillPayPage billPayPage = new BillPayPage(driver);

        billPayPage.fillPaymentForm(
                "eslam", "Street 1", "", "SZ", "12345",
                "0101010101", "2244", "2244" ,"200", PositiveAccount);

        saveScreenshotWithStep("Before submit Bill pay with Empty City: ");

        billPayPage.submitPayment();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("validationModel-city")));

        String error = errorElement.getText();
        saveScreenshotWithStep("Empty City error: " + error);

        assertTrue(error.toLowerCase().contains("required") && error.toLowerCase().contains("city") ,
                "Expected Empty validation error.");
    }

    @Test(description = "Test Bill Pay with Invalid (Numeric) City", priority = 16)
    public void testNumericCity() {

        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage(driver);
        String PositiveAccount = accountsOverviewPage.getAccountIdWithPositiveBalance();

        driver.findElement(By.linkText("Bill Pay")).click();
        BillPayPage billPayPage = new BillPayPage(driver);

        billPayPage.fillPaymentForm(
                "eslam", "Street 1", "123456", "SZ", "12345",
                "0101010101", "2244", "2244" ,"200", PositiveAccount);

        saveScreenshotWithStep("Before submit Bill pay with Invalid (Numeric) City: ");

        billPayPage.submitPayment();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("validationModel-city")));

        String error = errorElement.getText();
        saveScreenshotWithStep("invalid (Numeric) City error: " + error);

        assertTrue(error.toLowerCase().contains("valid") && error.toLowerCase().contains("city") ,
                "Expected validation error.");
    }

    @Test(description = "Test Bill Pay with Empty Payee Name", priority = 17)
    public void testEmptyPayeeName() {

        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage(driver);
        String PositiveAccount = accountsOverviewPage.getAccountIdWithPositiveBalance();

        driver.findElement(By.linkText("Bill Pay")).click();
        BillPayPage billPayPage = new BillPayPage(driver);

        billPayPage.fillPaymentForm(
                "", "Street 1", "suez", "SZ", "12345",
                "0101010101", "2244", "2244" ,"200", PositiveAccount);

        saveScreenshotWithStep("Before submit Bill pay with Empty Payee Name: ");

        billPayPage.submitPayment();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("validationModel-name")));

        String error = errorElement.getText();
        saveScreenshotWithStep("Empty Payee Name error: " + error);

        assertTrue(error.toLowerCase().contains("required") && error.toLowerCase().contains("payee name") ,
                "Expected Empty Payee Name error.");
    }

    @Test(description = "Test Bill Pay with Invalid (Numeric) Payee Name", priority = 18)
    public void testNumericPayeeName() {

        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage(driver);
        String PositiveAccount = accountsOverviewPage.getAccountIdWithPositiveBalance();

        driver.findElement(By.linkText("Bill Pay")).click();
        BillPayPage billPayPage = new BillPayPage(driver);

        billPayPage.fillPaymentForm(
                "11223344", "Street 1", "suez", "SZ", "12345",
                "0101010101", "2244", "2244" ,"200", PositiveAccount);

        saveScreenshotWithStep("Before submit Bill pay with Invalid (Numeric) Payee Name: ");

        billPayPage.submitPayment();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("validationModel-name")));

        String error = errorElement.getText();
        saveScreenshotWithStep("invalid (Numeric) Payee Name error: " + error);

        assertTrue(error.toLowerCase().contains("valid") && error.toLowerCase().contains("Payee Name") ,
                "Expected validation error.");
    }

    @Test(description = "Test Bill Pay with Empty Account", priority = 19)
    public void testEmptyAccount() {

        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage(driver);
        String PositiveAccount = accountsOverviewPage.getAccountIdWithPositiveBalance();

        driver.findElement(By.linkText("Bill Pay")).click();
        BillPayPage billPayPage = new BillPayPage(driver);

        billPayPage.fillPaymentForm(
                "eslam", "Street 1", "suez", "SZ", "12345",
                "0101010101", "", "2244" ,"200", PositiveAccount);

        saveScreenshotWithStep("Before submit Bill pay with Empty Account: ");

        billPayPage.submitPayment();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement accErrorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("validationModel-account-empty")));
        WebElement verifyAccErrorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("validationModel-verifyAccount-mismatch")));

        String accError = accErrorElement.getText();
        String verAccError = verifyAccErrorElement.getText();

        SoftAssert softassert = new SoftAssert();

        saveScreenshotWithStep("Empty Account error: " + accError + verAccError);

        softassert.assertTrue(accError.toLowerCase().contains("required") && accError.toLowerCase().contains("account"),
                "Expected Empty Account error Message.");
        softassert.assertTrue(verAccError.toLowerCase().contains("match") && verAccError.toLowerCase().contains("account"),
                "Expected Mismatch Verify Account" );

        softassert.assertAll();
    }

    @Test(description = "Test Bill Pay with Non-Numeric Account", priority = 20)
    public void testNonNumericAccount() {

        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage(driver);
        String PositiveAccount = accountsOverviewPage.getAccountIdWithPositiveBalance();

        driver.findElement(By.linkText("Bill Pay")).click();
        BillPayPage billPayPage = new BillPayPage(driver);

        billPayPage.fillPaymentForm(
                "eslam", "Street 1", "suez", "SZ", "12345",
                "0101010101", "abcd", "2244" ,"200", PositiveAccount);

        saveScreenshotWithStep("Before submit Bill pay with Non-Numeric Account: ");

        billPayPage.submitPayment();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement accErrorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("validationModel-account-invalid")));
        WebElement verifyAccErrorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("validationModel-verifyAccount-mismatch")));

        String accError = accErrorElement.getText();
        String verAccError = verifyAccErrorElement.getText();

        SoftAssert softassert = new SoftAssert();

        saveScreenshotWithStep("Invalid (Non-Numeric) Account error: " + accError + verAccError);

        softassert.assertTrue(accError.toLowerCase().contains("valid") && accError.toLowerCase().contains("number"),
                "Expected Account is Invalid error Message.");
        softassert.assertTrue(verAccError.toLowerCase().contains("match") && verAccError.toLowerCase().contains("account"),
                "Expected Mismatch Verify Account" );

        softassert.assertAll();
    }

    @Test(description = "Test Bill Pay with Empty Verify Account", priority = 21)
    public void testEmptyVerifyAccount() {

        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage(driver);
        String PositiveAccount = accountsOverviewPage.getAccountIdWithPositiveBalance();

        driver.findElement(By.linkText("Bill Pay")).click();
        BillPayPage billPayPage = new BillPayPage(driver);

        billPayPage.fillPaymentForm(
                "eslam", "Street 1", "suez", "SZ", "12345",
                "0101010101", "2244", "" ,"200", PositiveAccount);

        saveScreenshotWithStep("Before submit Bill pay with Empty Verify Account: ");

        billPayPage.submitPayment();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement verifyAccErrorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("validationModel-verifyAccount-empty")));

        String verAccError = verifyAccErrorElement.getText();

        saveScreenshotWithStep("Empty Verify Account error: " + verAccError);

        assertTrue(verAccError.toLowerCase().contains("required") && verAccError.toLowerCase().contains("account"),
                "Expected Empty Verify Account error Message." );
    }

    @Test(description = "Test Bill Pay with Non-Numeric Verify Account", priority = 22)
    public void testNonNumericVerifyAccount() {

        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage(driver);
        String PositiveAccount = accountsOverviewPage.getAccountIdWithPositiveBalance();

        driver.findElement(By.linkText("Bill Pay")).click();
        BillPayPage billPayPage = new BillPayPage(driver);

        billPayPage.fillPaymentForm(
                "eslam", "Street 1", "suez", "SZ", "12345",
                "0101010101", "2244", "abcd" ,"200", PositiveAccount);

        saveScreenshotWithStep("Before submit Bill pay with Non-Numeric Verify Account: ");

        billPayPage.submitPayment();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("validationModel-verifyAccount-invalid")));

        String error = errorElement.getText();
        saveScreenshotWithStep("Non-Numeric Verify Account error: " + error);

        assertTrue(error.toLowerCase().contains("valid") && error.toLowerCase().contains("number") ,
                "Expected invalid Verify Account error Message.");
    }

    @Test(description = "Test Bill Pay with Empty Address", priority = 23)
    public void testEmptyAddress() {

        driver.findElement(By.linkText("Accounts Overview")).click();
        AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage(driver);
        String PositiveAccount = accountsOverviewPage.getAccountIdWithPositiveBalance();

        driver.findElement(By.linkText("Bill Pay")).click();
        BillPayPage billPayPage = new BillPayPage(driver);

        billPayPage.fillPaymentForm(
                "eslam", "", "suez", "SZ", "12345",
                "0101010101", "2244", "2244" ,"200", PositiveAccount);

        saveScreenshotWithStep("Before submit Bill pay with Empty Address: ");

        billPayPage.submitPayment();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("validationModel-address")));

        String error = errorElement.getText();
        saveScreenshotWithStep("Empty Address error: " + error);

        assertTrue(error.toLowerCase().contains("required") && error.toLowerCase().contains("address") ,
                "Expected Empty Address error.");
    }

}
