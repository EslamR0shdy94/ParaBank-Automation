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
@Story("Positive Scenarios")

public class UpdateContactInfoTest extends BaseTest {

    @Test(description = "Update contact information successfully")
    public void testUpdateContactInformation() throws InterruptedException {
        // Login
        BasePage validlogin = new BasePage(driver);
        validlogin.login("john", "demo");

        // Navigate to Update Contact Info
        driver.findElement(By.linkText("Update Contact Info")).click();

        UpdateContactInfoPage updatePage = new UpdateContactInfoPage(driver);
        updatePage.updateContactInfo("eslam", "roshdy", "456 Elm St", "Suez", "SZ", "10001", "102242454564");
        Thread.sleep(2000);
        saveScreenshotWithStep("Contact info updated");

        assertTrue(updatePage.getSuccessMessage().toLowerCase().contains("updated"),
                "Expected success message after updating contact info.");
    }
}
