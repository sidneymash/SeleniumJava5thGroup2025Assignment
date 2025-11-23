package Tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.*;
public class AddToCart extends Base {
    @BeforeMethod
    public void setUp() throws InterruptedException {
        homePage.verifyHomePageIsDisplayed();
        homePage.clickLearningMaterial();
        loginPage.enterLoginEmail("sidneym3@gmail.com");
        loginPage.enterPasswordId("12345678");
        loginPage.clickLogin();
        learningMaterialPage.verifyHeading();
        learningMaterialPage.clickWebAutomationAdvanceTab();
        webAutomationAdvancePage.verifyInventoryHeaderIsDisplayed();

    }
    @Test
    public void addItems() throws InterruptedException {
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

        Thread.sleep(2000);
    }
    @AfterTest
    public void closeBrowser() {
        driver.quit();
    }



}
