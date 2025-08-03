package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class TransferFundsPage extends BasePage {

    private By fromAccountDropdown = By.id("fromAccountId");
    private By toAccountDropdown = By.id("toAccountId");
    private By amountField = By.id("amount");
    private By transferButton = By.xpath("//input[@value='Transfer']");
    private By confirmationMessage = By.cssSelector(".title");

    public TransferFundsPage(WebDriver driver) {
        super(driver);
    }

    public void selectFromAccount(String accountId) {
        new Select(driver.findElement(fromAccountDropdown)).selectByVisibleText(accountId);
    }

    public void selectToAccount(String accountId) {
        new Select(driver.findElement(toAccountDropdown)).selectByVisibleText(accountId);
    }

    public void enterAmount(String amount) {
        driver.findElement(amountField).sendKeys(amount);
    }

    public void clickTransfer() {
        driver.findElement(transferButton).click();
    }

    public String getConfirmationMessage() {
        return driver.findElement(confirmationMessage).getText();
    }
}
