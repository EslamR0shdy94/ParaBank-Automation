package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class AccountsOverviewPage extends BasePage {
    public AccountsOverviewPage(WebDriver driver) {
        super(driver);
    }
    String accountId;

    private By accountsTable = By.id("accountTable");
    private By accountRows = By.cssSelector("table#accountTable tbody tr");
    private By transferFundsLink = By.linkText("Transfer Funds");
    private By balanceCell = By.xpath("//a[text()='" + accountId + "']/parent::td/following-sibling::td[1]");
    private By logoutLink = By.linkText("Log Out");

    public boolean isAccountDisplayed(String accountId) {
        String tableText = driver.findElement(accountsTable).getText();
        return tableText.contains(accountId);
    }

    public String getAccountIdWithZeroBalance() {
        List<WebElement> rows = driver.findElements(accountRows);

        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            if (cells.size() >= 2) {
                String balanceText = cells.get(1).getText().replace("$", "").replace(",", "").trim();
                double balance = Double.parseDouble(balanceText);
                if (balance == 0.0) {
                    return cells.get(0).findElement(By.tagName("a")).getText();
                }
            }
        }
        return null;
    }

    public String getAccountIdWithNegativeBalance() {
        List<WebElement> rows = driver.findElements(accountRows);

        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            if (cells.size() >= 2) {
                String balanceText = cells.get(1).getText().replace("$", "").replace(",", "").trim();
                double balance = Double.parseDouble(balanceText);
                if (balance < 0.0) {
                    return cells.get(0).findElement(By.tagName("a")).getText();
                }
            }
        }
        return null;
    }

    public TransferFundsPage goToTransferFundsPage() {
        driver.findElement(transferFundsLink).click();
        return new TransferFundsPage(driver);
    }
    public String getAccountIdWithPositiveBalance() {
        List<WebElement> rows = driver.findElements(accountRows);

        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            if (cells.size() >= 2) {
                String balanceText = cells.get(1).getText().replace("$", "").replace(",", "").trim();
                double balance = Double.parseDouble(balanceText);
                if (balance > 0.0) {
                    return cells.get(0).findElement(By.tagName("a")).getText();
                }
            }
        }
        return null;
    }

    public void clickLogout() {
        driver.findElement(logoutLink).click();
    }

    public String getAccountWitheBalanceBiggerThanLoan(double loanAmount) {
        List<WebElement> rows = driver.findElements(accountRows);

        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            if (cells.size() >= 2) {
                String accountId = cells.get(0).findElement(By.tagName("a")).getText().trim();
                double balance = parseBalance(cells.get(1).getText());

                if (balance > loanAmount) {
                    return accountId;
                }
            }
        }
        return null;
    }

    public String getAccountWitheBalanceLowerThanLoan(double loanAmount) {
        List<WebElement> rows = driver.findElements(accountRows);

        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            if (cells.size() >= 2) {
                String accountId = cells.get(0).findElement(By.tagName("a")).getText().trim();
                double balance = parseBalance(cells.get(1).getText());

                if (balance < loanAmount && balance > 0) {
                    return accountId;
                }
            }
        }
        return null;
    }

    public double getAccountBalance(String accountId) {
        List<WebElement> rows = driver.findElements(accountRows);

        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            if (cells.size() >= 2) {
                String currentId = cells.get(0).findElement(By.tagName("a")).getText().trim();
                if (currentId.equals(accountId)) {
                    return parseBalance(cells.get(1).getText());
                }
            }
        }
        return 0.0;
    }

    // ميثود مساعدة لتحويل النص إلى رقم double
    private double parseBalance(String balanceText) {
        return Double.parseDouble(balanceText.replace("$", "").replace(",", "").trim());
    }
}

