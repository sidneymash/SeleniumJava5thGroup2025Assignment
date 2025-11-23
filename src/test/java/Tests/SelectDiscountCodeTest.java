package Tests;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SelectDiscountCodeTest extends Base {

    @BeforeMethod
    public void setUp() {
        homePage.verifyHomePageIsDisplayed();
        homePage.clickLearningMaterial();
        loginPage.enterLoginEmail("sidneym3@gmail.com");
        loginPage.enterPasswordId("12345678");
        loginPage.clickLogin();
        learningMaterialPage.verifyHeading();
        learningMaterialPage.clickWebAutomationAdvanceTab();
        webAutomationAdvancePage.verifyInventoryHeaderIsDisplayed();
        webAutomationAdvancePage.selectDeviceType("Tablet");
        webAutomationAdvancePage.selectTabletBrand("Samsung");
        webAutomationAdvancePage.selectStorage();
        webAutomationAdvancePage.selectColor("Gold");
        webAutomationAdvancePage.selectQuantity(1);
        webAutomationAdvancePage.selectDeliveryAddress("91546 Camphor Street Soweto");
        webAutomationAdvancePage.NextPage();
        webAutomationAdvancePage.selectShippingMethod();
        webAutomationAdvancePage.selectWarranty();
    }
    @Test
    public void applySave10Discount() {
        webAutomationAdvancePage.enterDiscountCode("SAVE10");
        webAutomationAdvancePage.applyDiscountCode();

       // webAutomationAdvancePage.verifyMessage("Code SAVE10 applied: -10%");
       // webAutomationAdvancePage.verifyDiscountPercent(10);
    }
    @Test
    public void applySave20AfterSave10() {

        webAutomationAdvancePage.enterDiscountCode("SAVE20");
        webAutomationAdvancePage.applyDiscountCode();

      //  discountPage.verifyMessage("Code SAVE20 applied: -20%");
      //  discountPage.verifyDiscountPercent(20);
    }
    @Test
    public void invalidDiscountCode() {
        webAutomationAdvancePage.enterDiscountCode("ABC");
        webAutomationAdvancePage.applyDiscountCode();

       //  webAutomationAdvancePage.verifyMessage("Invalid code");
       // discountPage.verifyDiscountPercent(0);
    }
    @Test
    public void clearCodeRemovesDiscount() {
        webAutomationAdvancePage.enterDiscountCode("SAVE10");
        webAutomationAdvancePage.applyDiscountCode();

        webAutomationAdvancePage.clearCode();
       // webAutomationAdvancePage.applyDiscountCode();

       // discountPage.verifyNoMessage();  // message box hidden or empty
     //   discountPage.verifyDiscountPercent(0);
    }


@AfterTest
public void closeBrowser() {
    driver.quit();
}

}
