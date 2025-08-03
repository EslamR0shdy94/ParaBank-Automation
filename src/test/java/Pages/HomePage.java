package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private By logoutLink = By.linkText("Log Out");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void clickLogout() {
        driver.findElement(logoutLink).click();
    }
}
