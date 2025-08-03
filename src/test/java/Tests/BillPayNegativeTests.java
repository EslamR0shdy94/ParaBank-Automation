package Tests;

import Pages.BillPayPage;
import Pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

import static org.testng.Assert.assertTrue;

public class BillPayNegativeTests extends BaseTest {

    private void navigateToBillPay() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("john", "demo");
        driver.findElement(By.linkText("Bill Pay")).click();
    }

    @Test(description = "Empty form submission")
    public void testEmptyFormSubmission() {
        navigateToBillPay();

        BillPayPage billPayPage = new BillPayPage(driver);
        billPayPage.submitPayment();

        String error = billPayPage.getErrorMessage();
        saveScreenshotWithStep("Empty form error: " + error);
        assertTrue(error.toLowerCase().contains("is required"), "Expected required field error message.");
    }

    @Test(description = "Transfer fails due to zero balance in From Account")
    public void testTransferFromZeroBalanceAccount() {
        navigateToBillPay();

        BillPayPage billPayPage = new BillPayPage(driver);
        billPayPage.fillPaymentForm(
                "Test User", "Street 1", "City", "State", "12345",
                "0101010101", "2244", "500", "12900"); // ZERO_ACC = account with 0 balance
        billPayPage.submitPayment();

        String error = billPayPage.getErrorMessage();
        saveScreenshotWithStep("Zero balance error: " + error);
        assertTrue(error.toLowerCase().contains("insufficient")
                        || error.toLowerCase().contains("not enough")
                        || error.toLowerCase().contains("failed"),
                "Expected insufficient funds error message.");
    }
    @Test(description = "Transfer fails due to negative balance in From Account")
    public void testTransferFromNegativeBalanceAccount() {
        navigateToBillPay();

        BillPayPage billPayPage = new BillPayPage(driver);
        billPayPage.fillPaymentForm(
                "Test User", "Street 1", "City", "State", "12345",
                "0101010101", "2244", "300", "12345"); // NEG_ACC = account with -ve balance
        billPayPage.submitPayment();

        String error = billPayPage.getErrorMessage();
        saveScreenshotWithStep("Negative balance error: " + error);
        assertTrue(error.toLowerCase().contains("insufficient")
                        || error.toLowerCase().contains("not enough")
                        || error.toLowerCase().contains("failed"),
                "Expected negative balance error message.");
    }


    @Test(description = "Negative amount")
    public void testNegativeAmount() {
        navigateToBillPay();

        BillPayPage billPayPage = new BillPayPage(driver);
        billPayPage.fillPaymentForm(
                "Test User", "Street 1", "City", "State", "12345",
                "0101010101", "2244", "-500", "54321");
        billPayPage.submitPayment();

        String error = billPayPage.getErrorMessage();
        saveScreenshotWithStep("Negative amount error: " + error);
        assertTrue(error.toLowerCase().contains("must be greater than zero"), "Expected amount validation error.");
    }

    @Test(description = "Non-numeric amount")
    public void testNonNumericAmount() {
        navigateToBillPay();

        BillPayPage billPayPage = new BillPayPage(driver);
        billPayPage.fillPaymentForm(
                "Test User", "Street 1", "City", "State", "12345",
                "0101010101", "123456", "abcvdf", "54321");
        billPayPage.submitPayment();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("validationModel-amount-invalid")));
        String error = errorElement.getText();

        saveScreenshotWithStep("Non-numeric amount error: " + error);
        assertTrue(error.toLowerCase().contains("valid") && error.toLowerCase().contains("amount"),
                "Expected numeric validation error.");
    }
    @Test(description = "Non-numeric ZIP Code")
    public void testNonNumericZipCode() {
        navigateToBillPay();

        BillPayPage billPayPage = new BillPayPage(driver);
        billPayPage.fillPaymentForm(
                "Test User", "Street 1", "City", "State", "aabb",
                "0101010101", "123456", "200", "54321");
        billPayPage.submitPayment();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("validationModel-zipCode")));
        String error = errorElement.getText();

        saveScreenshotWithStep("Non-numeric zip code error: " + error);
        assertTrue(error.toLowerCase().contains("valid") && error.toLowerCase().contains("zip"),
                "Expected numeric validation error.");
    }

    @Test(description = "Non-numeric Mobile Number")
    public void testNonNumericMobileNumber() {
        navigateToBillPay();

        BillPayPage billPayPage = new BillPayPage(driver);
        billPayPage.fillPaymentForm(
                "Test User", "Street 1", "City", "State", "12345",
                "abcdes", "123456", "200", "54321");
        billPayPage.submitPayment();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("validationModel-phoneNumber")));
        String error = errorElement.getText();

        saveScreenshotWithStep("Non-numeric Mobile Number error: " + error);
        assertTrue(error.toLowerCase().contains("valid") && error.toLowerCase().contains("phone") ,
                "Expected numeric validation error.");
    }
}
