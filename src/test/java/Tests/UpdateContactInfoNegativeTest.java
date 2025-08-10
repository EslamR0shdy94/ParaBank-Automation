package Tests;

import Pages.BasePage;
import Pages.UpdateContactInfoPage;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;

@Epic("Para Bank")
@Feature("Update Contact Info")
@Story("Negative Scenarios")

public class UpdateContactInfoNegativeTest extends BaseTest {

    private void LoginValidUser() {
        BasePage validlogin = new BasePage(driver);
        validlogin.login("john", "demo");
    }

    @Test(description = "try to Update contact information with empty forms", priority = 1)
    public void testUpdateContactInfoWithEmptyFields() throws InterruptedException {
        // Login
        LoginValidUser();

        // Navigate to Update Contact Info
        driver.findElement(By.linkText("Update Contact Info")).click();

        UpdateContactInfoPage updatePage = new UpdateContactInfoPage(driver);

        Thread.sleep(1000);

        updatePage.updateContactInfo("", "", "", "", "", "", "");

        Thread.sleep(1000);

        String error = updatePage.getErrorMessage();

        saveScreenshotWithStep("Empty form error: " + error);

        assertTrue(error.toLowerCase().contains("is required"),
                "Expected required field error message.");
    }

    @Test(description = "try to Update contact information with empty first name", priority = 2)
    public void testEmptyFirstName() throws InterruptedException {

        // Navigate to Update Contact Info
        driver.findElement(By.linkText("Update Contact Info")).click();

        UpdateContactInfoPage updatePage = new UpdateContactInfoPage(driver);

        Thread.sleep(1000);

        updatePage.updateContactInfo("", "roshdy", "33 suez street 12", "suez", "SZ", "22345", "10102443578");

        Thread.sleep(1000);

        String error = driver.findElement(By.id("firstName-error")).getText();

        saveScreenshotWithStep("Empty First Name error: " + error);

        assertTrue(error.toLowerCase().contains("first name is required"),
                "Expected first name is required error message.");
    }

    @Test(description = "try to Update contact information with numeric first name", priority = 2)
    public void testNumericFirstName() throws InterruptedException {

        // Navigate to Update Contact Info
        driver.findElement(By.linkText("Update Contact Info")).click();

        UpdateContactInfoPage updatePage = new UpdateContactInfoPage(driver);

        Thread.sleep(1000);

        updatePage.updateContactInfo("245577", "roshdy", "33 suez street 12", "suez", "SZ", "22345", "10102443578");

        Thread.sleep(1000);

        String error = driver.findElement(By.id("firstName-error")).getText();

        saveScreenshotWithStep("Numeric First Name  Error: " + error);

        assertTrue(error.toLowerCase().contains("first name is required") ||error.toLowerCase().contains("invalid first name"),
                "Expected first name is required error message.");
    }

    @Test(description = "try to Update contact information with empty Last Name", priority = 2)
    public void testEmptyLastName() throws InterruptedException {

        // Navigate to Update Contact Info
        driver.findElement(By.linkText("Update Contact Info")).click();

        UpdateContactInfoPage updatePage = new UpdateContactInfoPage(driver);

        Thread.sleep(1000);

        updatePage.updateContactInfo("eslam", "", "33 suez street 12", "suez", "SZ", "22345", "10102443578");

        Thread.sleep(1000);

        String error = driver.findElement(By.id("lastName-error")).getText();

        saveScreenshotWithStep("Empty Last Name Error: " + error);

        assertTrue(error.toLowerCase().contains("last name is required"),
                "Expected last name is required error message.");
    }

    @Test(description = "try to Update contact information with numeric Last Name", priority = 2)
    public void testNumericLastName() throws InterruptedException {

        // Navigate to Update Contact Info
        driver.findElement(By.linkText("Update Contact Info")).click();

        UpdateContactInfoPage updatePage = new UpdateContactInfoPage(driver);

        Thread.sleep(1000);

        updatePage.updateContactInfo("245577", "roshdy", "33 suez street 12", "suez", "SZ", "22345", "10102443578");

        Thread.sleep(1000);

        String error = driver.findElement(By.id("lastName-error")).getText();

        saveScreenshotWithStep("Numeric Last Name  Error: " + error);

        assertTrue(error.toLowerCase().contains("first name is required") ||error.toLowerCase().contains("invalid first name"),
                "Expected required field error message.");
    }

    @Test(description = "try to Update contact information with empty Address", priority = 2)
    public void testEmptyAddress() throws InterruptedException {

        // Navigate to Update Contact Info
        driver.findElement(By.linkText("Update Contact Info")).click();

        UpdateContactInfoPage updatePage = new UpdateContactInfoPage(driver);

        Thread.sleep(1000);

        updatePage.updateContactInfo("eslam", "roshdy", "", "suez", "SZ", "22345", "10102443578");

        Thread.sleep(1000);

        String error = driver.findElement(By.id("street-error")).getText();

        saveScreenshotWithStep("Empty Address error: " + error);

        assertTrue(error.toLowerCase().contains("address is required"),
                "Expected address is required error message.");
    }

    @Test(description = "try to Update contact information with empty city", priority = 2)
    public void testEmptyCity() throws InterruptedException {

        // Navigate to Update Contact Info
        driver.findElement(By.linkText("Update Contact Info")).click();

        UpdateContactInfoPage updatePage = new UpdateContactInfoPage(driver);

        Thread.sleep(1000);

        updatePage.updateContactInfo("eslam", "roshdy", "33 suez street 12", "", "SZ", "22345", "10102443578");

        Thread.sleep(1000);

        String error = driver.findElement(By.id("city-error")).getText();

        saveScreenshotWithStep("Empty city error: " + error);

        assertTrue(error.toLowerCase().contains("city is required"),
                "Expected city is required error message.");
    }

    @Test(description = "try to Update contact information with numeric city", priority = 2)
    public void testNumericCity() throws InterruptedException {

        // Navigate to Update Contact Info
        driver.findElement(By.linkText("Update Contact Info")).click();

        UpdateContactInfoPage updatePage = new UpdateContactInfoPage(driver);

        Thread.sleep(1000);

        updatePage.updateContactInfo("245577", "roshdy", "33 suez street 12", "24534", "SZ", "22345", "10102443578");

        Thread.sleep(1000);

        String error = driver.findElement(By.id("city-error")).getText();

        saveScreenshotWithStep("numeric city error: " + error);

        assertTrue(error.toLowerCase().contains("city is required") ||error.toLowerCase().contains("invalid city"),
                "Expected city is required error message.");
    }

    @Test(description = "try to Update contact information with empty State", priority = 2)
    public void testEmptyState() throws InterruptedException {

        // Navigate to Update Contact Info
        driver.findElement(By.linkText("Update Contact Info")).click();

        UpdateContactInfoPage updatePage = new UpdateContactInfoPage(driver);

        Thread.sleep(1000);

        updatePage.updateContactInfo("eslam", "roshdy", "33 suez street 12", "suez", "", "22345", "10102443578");

        Thread.sleep(1000);

        String error = driver.findElement(By.id("state-error")).getText();

        saveScreenshotWithStep("Empty State error: " + error);

        assertTrue(error.toLowerCase().contains("state is required"),
                "Expected state is required error message.");
    }

    @Test(description = "try to Update contact information with numeric State", priority = 2)
    public void testNumericState() throws InterruptedException {

        // Navigate to Update Contact Info
        driver.findElement(By.linkText("Update Contact Info")).click();

        UpdateContactInfoPage updatePage = new UpdateContactInfoPage(driver);

        Thread.sleep(2000);

        updatePage.updateContactInfo("245577", "roshdy", "33 suez street 12", "suez", "2244", "22345", "10102443578");

        Thread.sleep(2000);

        String error = driver.findElement(By.id("state-error")).getText();

        saveScreenshotWithStep("numeric State error: " + error);

        assertTrue(error.toLowerCase().contains("state is required") ||error.toLowerCase().contains("invalid state"),
                "Expected state is required error message.");
    }

    @Test(description = "try to Update contact information with empty Zip Code", priority = 2)
    public void testEmptyZipCode() throws InterruptedException {

        // Navigate to Update Contact Info
        driver.findElement(By.linkText("Update Contact Info")).click();

        UpdateContactInfoPage updatePage = new UpdateContactInfoPage(driver);

        Thread.sleep(1000);

        updatePage.updateContactInfo("eslam", "roshdy", "33 suez street 12", "suez", "SZ", "", "10102443578");

        Thread.sleep(1000);

        String error = driver.findElement(By.id("zipCode-error")).getText();

        saveScreenshotWithStep("Empty Zip Code error: " + error);

        assertTrue(error.toLowerCase().contains("zip code is required"),
                "Expected Zip Code is required error message.");
    }

    @Test(description = "try to Update contact information with (Alphabets) Zip Code", priority = 2)
    public void testInvalidZipCode() throws InterruptedException {

        // Navigate to Update Contact Info
        driver.findElement(By.linkText("Update Contact Info")).click();

        UpdateContactInfoPage updatePage = new UpdateContactInfoPage(driver);

        Thread.sleep(1000);

        updatePage.updateContactInfo("245577", "roshdy", "33 suez street 12", "suez", "2244", "dffss", "10102443578");

        Thread.sleep(1000);

        String error = driver.findElement(By.id("zipCode-error")).getText();

        saveScreenshotWithStep("Alphabet Zip Code error: " + error);

        assertTrue(error.toLowerCase().contains("zip code  is required") ||error.toLowerCase().contains("invalid state"),
                "Expected Zip Code is required error message.");
    }

    @Test(description = "try to Update contact information with empty Phone", priority = 2)
    public void testEmptyPhone() throws InterruptedException {

        // Navigate to Update Contact Info
        driver.findElement(By.linkText("Update Contact Info")).click();

        UpdateContactInfoPage updatePage = new UpdateContactInfoPage(driver);

        Thread.sleep(1000);

        updatePage.updateContactInfo("eslam", "roshdy", "456 Elm St", "Suez", "SZ", "10001", "");

        Thread.sleep(1000);

        String error = updatePage.getErrorMessage();

        saveScreenshotWithStep("Empty Phone error: " + error);

        assertTrue(error.toLowerCase().contains("phone is required"),
                "Expected phone is required error message.");
    }

    @Test(description = "try to Update contact information with (Alphabets) Phone", priority = 2)
    public void testInvalidPhone() throws InterruptedException {

        // Navigate to Update Contact Info
        driver.findElement(By.linkText("Update Contact Info")).click();

        UpdateContactInfoPage updatePage = new UpdateContactInfoPage(driver);

        Thread.sleep(1000);

        updatePage.updateContactInfo("eslam", "roshdy", "456 Elm St", "Suez", "SZ", "10001", "abcdefg");

        Thread.sleep(1000);

        String error = updatePage.getErrorMessage();

        saveScreenshotWithStep("Alphabet Phone error: " + error);

        assertTrue(error.toLowerCase().contains("phone is required") || error.toLowerCase().contains("invalid phone"),
                "Expected phone is required error message.");
    }
}
