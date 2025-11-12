package Tests;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import java.time.Duration;

@Test
public class SidneyTests extends Base {


    public void verifyHomePageIsDisplayedTests() {
        homePage.verifyHomePageIsDisplayed();
    }

    @Test(dependsOnMethods = "verifyHomePageIsDisplayedTests")
    public void clickLearningMaterialTests() {
        homePage.clickLearningMaterial();
    }

    @Test(dependsOnMethods = "clickLearningMaterialTests")
    public void enterLoginEmail() {
        loginPage.enterLoginEmail("sidneym3@gmail.com");
    }

    @Test(dependsOnMethods = "enterLoginEmail")
    public void enterPasswordTests() {
        loginPage.enterPasswordId("12345678");
    }

    @Test(dependsOnMethods = "enterPasswordTests")
    public void clickLoginTests() throws InterruptedException {
        loginPage.clickLogin();
        loginPage.handleLoginFailure();
        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = "clickLoginTests")
    public void verifyWelcomeHeading() {
        learningMaterialPage.verifyHeading();
    }

    @Test(dependsOnMethods = "verifyWelcomeHeading")
    public void clickWebAutomationAdvanceTab() throws InterruptedException {
        learningMaterialPage.clickWebAutomationAdvanceTab();
        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = "clickWebAutomationAdvanceTab")
    public void verifyWebAutomationAdvancePageIsDisplayedTest() {
        webAutomationAdvancePage.verifyInventoryHeaderIsDisplayed();
    }

    @Test(dependsOnMethods = "verifyWebAutomationAdvancePageIsDisplayedTest")
    public void selectDeviceTypeTest() throws InterruptedException {
        webAutomationAdvancePage.selectDeviceType("Tablet");
        Thread.sleep(4000);
    }

    @Test(dependsOnMethods = "selectDeviceTypeTest")
    public void selectDeviceBrandTest() throws InterruptedException {
        webAutomationAdvancePage.selectTabletBrand("Samsung");
        Thread.sleep(4000);
    }

    @Test(dependsOnMethods = "selectDeviceBrandTest")
    public void selectDeviceStorageTest() throws InterruptedException {
        webAutomationAdvancePage.selectStorage();
        Thread.sleep(4000);
    }

    @Test(dependsOnMethods = "selectDeviceStorageTest")
    public void selectColorTest() throws InterruptedException {
        webAutomationAdvancePage.selectColor("Gold");
        Thread.sleep(4000);
    }

    @Test(dependsOnMethods = "selectColorTest")
    public void selectQuantityTest() throws InterruptedException {

        webAutomationAdvancePage.selectQuantity(3);
        Thread.sleep(4000);
    }

    @Test(dependsOnMethods = "selectQuantityTest")
    public void selectDeliveryAddressTest() throws InterruptedException {
        webAutomationAdvancePage.selectDeliveryAddress("91546 Camphor Street Soweto");
        Thread.sleep(4000);
    }

    @Test(dependsOnMethods = "selectDeliveryAddressTest")
    public void clickNextPage() throws InterruptedException {
        webAutomationAdvancePage.NextPage();
        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = "clickNextPage")
    public void selectShippingMethodTest() throws InterruptedException {
        webAutomationAdvancePage.selectShippingMethod();
        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = "selectShippingMethodTest")
    public void selectWarrantyTest() throws InterruptedException {
        webAutomationAdvancePage.selectWarranty();
        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = "selectWarrantyTest")
    public void enterDiscountCodeTest() throws InterruptedException {
        webAutomationAdvancePage.enterDiscountCode("SAVE10");
        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = "enterDiscountCodeTest")
    public void clickApplyBtn() throws InterruptedException {
        webAutomationAdvancePage.applyDiscountCode();
        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = "clickApplyBtn")
    public void clickConfirmPurchase() throws InterruptedException {
        webAutomationAdvancePage.confirmPurchase();
        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = "clickConfirmPurchase")
    public void clickViewInvoice() throws InterruptedException {
        webAutomationAdvancePage.selectViewInvoice();
        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = "clickViewInvoice")
    public void clickCurrentInvoice() throws InterruptedException {
        webAutomationAdvancePage.selectCurrentInvoice();
        Thread.sleep(2000);
    }
    /*
    @Test(dependsOnMethods = "clickApplyBtn")
    public void clickAddCartBtn() throws InterruptedException {
        webAutomationAdvancePage.clickAddCart();
        Thread.sleep(2000);
    }*/


    @AfterTest
    public void closeBrowser() {
        driver.quit();
    }
}
