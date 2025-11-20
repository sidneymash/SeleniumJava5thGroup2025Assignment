package Tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Step1PricingPanelTest extends Base {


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
    }

    @Test
    public void noDeviceStorage() {
        // Step  No device or storage selected → prices should be blank
        Assert.assertEquals(webAutomationAdvancePage.getUnitPrice(), "—");
        Assert.assertEquals(webAutomationAdvancePage.getSubtotalPrice(), "—");
    }
@Test
    public void selectPhoneStorage() {
        // Step  Add Phone 64GB Qty 1 → check pricing
        webAutomationAdvancePage.selectDeviceType("Phone");
        webAutomationAdvancePage.selectTabletBrand("Samsung");
        webAutomationAdvancePage.selectStorage2();
        webAutomationAdvancePage.selectQuantity(1);

        Assert.assertEquals(webAutomationAdvancePage.getUnitPrice(), "R400.00");
        Assert.assertEquals(webAutomationAdvancePage.getSubtotalPrice(), "R400.00");
    }
    @Test
    public void selectPhoneStorage2() {
        // Step  Add Phone 128GB Qty 2 → check pricing
        webAutomationAdvancePage.selectDeviceType("Phone");
        webAutomationAdvancePage.selectTabletBrand("Samsung");
        webAutomationAdvancePage.selectStorage();
        webAutomationAdvancePage.selectQuantity(2);

        Assert.assertEquals(webAutomationAdvancePage.getUnitPrice(), "R480.00");
        Assert.assertEquals(webAutomationAdvancePage.getSubtotalPrice(), "R960.00");
    }
    @Test
    public void selectLaptop() {
        // Step  Add Laptop 256GB Qty1 → check pricing
        webAutomationAdvancePage.selectDeviceType("Laptop");
        webAutomationAdvancePage.selectStorage3();
        webAutomationAdvancePage.selectQuantity(1);

        Assert.assertEquals(webAutomationAdvancePage.getUnitPrice(), "R1360.00");
        Assert.assertEquals(webAutomationAdvancePage.getSubtotalPrice(), "R1360.00");
    }
    @Test
    public void clearPanel(){
        // Step  Clear device → prices reset
        webAutomationAdvancePage.clearDeviceSelection();

        Assert.assertEquals(webAutomationAdvancePage.getUnitPrice(), "—");
        Assert.assertEquals(webAutomationAdvancePage.getSubtotalPrice(), "—");
    }
}
