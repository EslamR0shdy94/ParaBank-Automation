package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FindTransactionsPage extends BasePage {

    private By accountDropdown = By.id("accountId");
    private By amountInput = By.id("amount");
    private By findByAmountBtn = By.id("findByAmount");
    private By resultTable = By.id("transactionTable");
    private By dateInput = By.id("transactionDate");
    private By findByDateBtn = By.id("findByDate");
    private By fromDateInput = By.id("fromDate");
    private By toDateInput = By.id("toDate");
    private By findByDateRangeBtn = By.id("findByDateRange");
    private By transactionIdInput = By.id("transactionId");
    private By findByIdBtn = By.id("findById");
    private By TransIdErrorMsg = By.id("transactionIdError");
    private By ByDateErrorMsg = By.id("transactionDateError");
    private By ByDateRangeErrorMsg = By.id("dateRangeError");
    private By AmountErrorMsg = By.id("amountError");


    public FindTransactionsPage(WebDriver driver) {
        super(driver);
    }

    public void enterAmount(String amount) {
        driver.findElement(amountInput).clear();
        driver.findElement(amountInput).sendKeys(amount);
    }

    public void clickFindByAmount() {
        driver.findElement(findByAmountBtn).click();
    }

    public boolean isResultDisplayed() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(resultTable));
        return driver.findElement(resultTable).isDisplayed();
    }

    public String getResultsText() {
        return driver.findElement(resultTable).getText();
    }
    public void enterDate(String date) {
        driver.findElement(dateInput).clear();
        driver.findElement(dateInput).sendKeys(date);
    }

    public void clickFindByDate() {
        driver.findElement(findByDateBtn).click();
    }
    public void enterFromDate(String date) {
        driver.findElement(fromDateInput).clear();
        driver.findElement(fromDateInput).sendKeys(date);
    }

    public void enterToDate(String date) {
        driver.findElement(toDateInput).clear();
        driver.findElement(toDateInput).sendKeys(date);
    }

    public void clickFindByDateRange() {
        driver.findElement(findByDateRangeBtn).click();
    }
    public void enterTransactionId(String id) {
        driver.findElement(transactionIdInput).clear();
        driver.findElement(transactionIdInput).sendKeys(id);
    }

    public void clickFindByTransactionId() {
        driver.findElement(findByIdBtn).click();
    }
    public void selectFromAccount(String accountId) {
        new Select(driver.findElement(accountDropdown)).selectByVisibleText(accountId);
    }
    public String getTransactionIdError() {
        return getTextIfVisible(TransIdErrorMsg);
    }

    public String getDateError() {
        return getTextIfVisible(ByDateErrorMsg);
    }

    public String getDateRangeError() {
        return getTextIfVisible(ByDateRangeErrorMsg);
    }

    public String getAmountError() {
        return getTextIfVisible(AmountErrorMsg);
    }
    private String getTextIfVisible(By locator) {
        try {
            WebElement element = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(locator));
            return element.getText();
        } catch (Exception e) {
            return "";
        }
    }

}
