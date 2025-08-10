package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BillPayPage extends BasePage {

    private By payeeNameField = By.name("payee.name");
    private By addressField = By.name("payee.address.street");
    private By cityField = By.name("payee.address.city");
    private By stateField = By.name("payee.address.state");
    private By zipCodeField = By.name("payee.address.zipCode");
    private By phoneField = By.name("payee.phoneNumber");
    private By accountField = By.name("payee.accountNumber");
    private By verifyAccountField = By.name("verifyAccount");
    private By amountField = By.name("amount");
    private By fromAccountDropdown = By.name("fromAccountId");
    private By sendPaymentButton = By.xpath("//input[@value='Send Payment']");
    private By confirmationMessage = By.id("billpayResult");
    private By errorMessage = By.className("error");

    public BillPayPage(WebDriver driver) {
        super(driver);
    }

    public void fillPaymentForm(String name, String address, String city, String state, String zip,
                                String phone, String account, String verfiyAcc, String amount, String accountId) {
        driver.findElement(payeeNameField).sendKeys(name);
        driver.findElement(addressField).sendKeys(address);
        driver.findElement(cityField).sendKeys(city);
        driver.findElement(stateField).sendKeys(state);
        driver.findElement(zipCodeField).sendKeys(zip);
        driver.findElement(phoneField).sendKeys(phone);
        driver.findElement(accountField).sendKeys(account);
        driver.findElement(verifyAccountField).sendKeys(verfiyAcc);
        driver.findElement(amountField).sendKeys(amount);
        new Select(driver.findElement(fromAccountDropdown)).selectByVisibleText(accountId);

    }

    public void submitPayment() {
        driver.findElement(sendPaymentButton).click();
    }

    public String getConfirmationMessage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By confirmationLocator = confirmationMessage; // أو أي ID/Locator للرسالة
        return wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationLocator)).getText();

    }
    public String getErrorMessage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage));
            return driver.findElement(errorMessage).getText();
        } catch (Exception e) {
            return "";
        }
    }
}
