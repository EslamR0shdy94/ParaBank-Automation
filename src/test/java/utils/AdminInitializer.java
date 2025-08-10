package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AdminInitializer {

    private static By adminlink = By.linkText("Admin Page");
    private static By submitBtn = By.cssSelector("input[value='Submit']");
    private static By initializBtn = By.cssSelector("button[value='INIT']");
    private static By homeBtn = By.linkText("home");

    public static void initializeDatabase(WebDriver driver) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        WebElement adminButtonElement  = wait.until(ExpectedConditions.visibilityOfElementLocated(adminlink));
        adminButtonElement.click();

        WebElement submitButtonElement  = wait.until(ExpectedConditions.visibilityOfElementLocated(submitBtn));
        submitButtonElement.click();

        WebElement initializeButtonElement  = wait.until(ExpectedConditions.visibilityOfElementLocated(initializBtn));
        initializeButtonElement.click();

        WebElement homeButtonElement  = wait.until(ExpectedConditions.visibilityOfElementLocated(homeBtn));
        homeButtonElement.click();
    }
}