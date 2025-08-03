package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OpenAccountPage extends BasePage {

    private By accountTypeDropdown = By.id("type");
    private By fromAccountDropdown = By.id("fromAccountId");
    private By openAccountButton = By.xpath("//input[@value='Open New Account']");
    private By newAccountId = By.id("newAccountId");

    public OpenAccountPage(WebDriver driver) {
        super(driver);
    }

    public void selectAccountType(String type) {
        new Select(driver.findElement(accountTypeDropdown)).selectByVisibleText(type);
    }

    public void selectFromAccount() {
        // بيختار أول حساب متاح في القائمة
        Select fromAccount = new Select(driver.findElement(fromAccountDropdown));
        fromAccount.selectByIndex(0);
    }

    public void clickOpenAccount() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(openAccountButton));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(openAccountButton));
        driver.findElement(openAccountButton).click();
    }

    public String getNewAccountId() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(newAccountId));
        return driver.findElement(newAccountId).getText();
    }
}
