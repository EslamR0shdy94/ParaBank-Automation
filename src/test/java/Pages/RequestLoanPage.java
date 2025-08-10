package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RequestLoanPage extends BasePage{

    public RequestLoanPage(WebDriver driver) {
        super(driver);
    }

    private final By loanAmountField = By.id("amount");
    private final By downPaymentField = By.id("downPayment");
    private final By fromAccountDropdown = By.id("fromAccountId");
    private final By applyNowButton = By.cssSelector("input[value='Apply Now']");
    private final By loanStatusMessage = By.cssSelector("div#rightPanel > p");
    private final By loanStatus = By.id("loanStatus");

    public void enterLoanAmount(String amount) {
        driver.findElement(loanAmountField).clear();
        driver.findElement(loanAmountField).sendKeys(amount);
    }

    public void enterDownPayment(String downPayment) {
        driver.findElement(downPaymentField).clear();
        driver.findElement(downPaymentField).sendKeys(downPayment);
    }

    public void selectFromAccount(String accountId) {
        Select dropdown = new Select(driver.findElement(fromAccountDropdown));
        dropdown.selectByVisibleText(accountId);
    }

    public void clickApplyNow() {
        driver.findElement(applyNowButton).click();
    }

    public boolean isLoanApproved() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement statusElement = wait.until(ExpectedConditions.visibilityOfElementLocated(loanStatus));
        String status = statusElement.getText().trim();
        return status.equalsIgnoreCase("Approved");
    }

    public boolean isLoanDenied() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement statusElement = wait.until(ExpectedConditions.visibilityOfElementLocated(loanStatus));
        String status = statusElement.getText().trim();
        return status.equalsIgnoreCase("Denied");
    }

    public void fillLoanForm(String amount, String downPayment, String accountId) {
        enterLoanAmount(amount);
        enterDownPayment(downPayment);
        selectFromAccount(accountId);
    }


    public String getLoanStatusMessage() {
        try {
            return driver.findElement(loanStatusMessage).getText();
        } catch (NoSuchElementException e) {
            return "";
        }
    }
}
