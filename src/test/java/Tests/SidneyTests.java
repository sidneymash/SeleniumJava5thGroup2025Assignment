package Tests;

import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class SidneyTests extends Base {

    private void waitForPageToLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(8))
                .until(webDriver -> ((org.openqa.selenium.JavascriptExecutor) webDriver)
                        .executeScript("return document.readyState").equals("complete"));
    }

    // Invalid Login details

    @Test(priority = 0)
    public void invalidLoginTest() throws InterruptedException {
        homePage.verifyHomePageIsDisplayed();
        homePage.clickLearningMaterial();
        loginPage.enterLoginEmail("sid@gmail.com");
        loginPage.enterPasswordId("12348");
        loginPage.clickLogin();
        String message = loginPage.getLoginErrorPopupMessage();
        Assert.assertEquals(message, "Invalid username or password");
        Thread.sleep(4000);
    }

    // Valid Login details
    @Test(priority = 1)
    public void validLoginAndPurchaseFlow() throws InterruptedException {

        loginPage.getEmailField().clear();
        loginPage.getPasswordField().clear();
        // Try to login with existing user
        loginPage.enterLoginEmail("sidneym3@gmail.com");
        loginPage.enterPasswordId("12345678");
        loginPage.clickLogin();
        waitForPageToLoad();

        // If user does not exist, register and login again
        if (loginPage.isLoginFailed()) {

            loginPage.clickSignup();
            waitForPageToLoad();
            registrationPage.createUser("Ben454", "Mash", "sidney@test365.com", "Test@123", "Test@123");

            loginPage.enterLoginEmail("sidney@test365.com");
            loginPage.enterPasswordId("Test@123");
            loginPage.clickLogin();
            homePage.verifyHomePageIsDisplayed();
            waitForPageToLoad();
        }
        // 3️⃣ Navigate to Learning Material
        learningMaterialPage.verifyHeading();
        learningMaterialPage.clickWebAutomationAdvanceTab();
        waitForPageToLoad();
        webAutomationAdvancePage.verifyInventoryHeaderIsDisplayed();

        // 4️⃣ Add first item
        webAutomationAdvancePage.selectDeviceType("Tablet");
        webAutomationAdvancePage.selectTabletBrand("Samsung");
        webAutomationAdvancePage.selectStorage();
        webAutomationAdvancePage.selectColor("Gold");
        webAutomationAdvancePage.selectQuantity(1);
        webAutomationAdvancePage.selectDeliveryAddress("91546 Camphor Street Soweto");
        webAutomationAdvancePage.NextPage();
        webAutomationAdvancePage.selectShippingMethod();
        webAutomationAdvancePage.selectWarranty();
        webAutomationAdvancePage.enterDiscountCode("SAVE10");
        webAutomationAdvancePage.applyDiscountCode();
        webAutomationAdvancePage.clickAddCart();
        waitForPageToLoad();
        Thread.sleep(6000);
        //  Add second item
        webAutomationAdvancePage.selectDeviceType("Phone");
        webAutomationAdvancePage.selectTabletBrand("Apple");
        webAutomationAdvancePage.selectStorage();
        webAutomationAdvancePage.selectColor("Black");
        webAutomationAdvancePage.selectQuantity(1);
        webAutomationAdvancePage.selectDeliveryAddress("91546 Camphor Street Soweto");
        webAutomationAdvancePage.NextPage();
        webAutomationAdvancePage.selectShippingMethod();
        webAutomationAdvancePage.selectWarranty2();
        webAutomationAdvancePage.clickAddCart();
        waitForPageToLoad();
        Thread.sleep(2000);
        // View cart and place order
        webAutomationAdvancePage.clickViewCart();
        webAutomationAdvancePage.clickPlaceOrder();
        Thread.sleep(2000);
        //  View invoice
        webAutomationAdvancePage.selectViewInvoice();
        waitForPageToLoad();
        webAutomationAdvancePage.selectCurrentInvoice();
        Thread.sleep(6000);
    }

    @AfterTest
    public void closeBrowser() {
        driver.quit();
    }
}
