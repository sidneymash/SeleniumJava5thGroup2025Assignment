package Tests;

import Pages.WizardStep1Page;
import Tests.Base;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class WizardStep1Test extends Base {

    WizardStep1Page wizardStep1Page;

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
    public void noDeviceSelectedShowsError() {
        webAutomationAdvancePage.NextPage();;
        Assert.assertEquals(webAutomationAdvancePage.getDeviceError(), "Select a device type");
        Assert.assertEquals(webAutomationAdvancePage.getErrorSummary(), "Please correct highlighted fields.");
    }

    @Test
    public void deviceChosenNoBrandShowsError() {
        webAutomationAdvancePage.selectDeviceType("Phone");
        webAutomationAdvancePage.NextPage();
        Assert.assertEquals(webAutomationAdvancePage.getBrandError(), "Select a brand");
        Assert.assertEquals(webAutomationAdvancePage.getErrorSummary(), "Please correct highlighted fields.");
    }

    @Test
    public void noStorageShowsError() {
        webAutomationAdvancePage.selectDeviceType("Phone");
        webAutomationAdvancePage.selectTabletBrand("Samsung");
        webAutomationAdvancePage.NextPage();
        Assert.assertEquals( webAutomationAdvancePage.getStorageError(), "Choose storage size");
        Assert.assertEquals( webAutomationAdvancePage.getErrorSummary(), "Please correct highlighted fields.");
    }

    @Test
    public void quantityValidationTest() {
        webAutomationAdvancePage.selectDeviceType("Phone");
        webAutomationAdvancePage.selectTabletBrand("Samsung");

        webAutomationAdvancePage.selectStorage2();//64gig

        // Quantity blank
        webAutomationAdvancePage.selectQuantity(0);
        webAutomationAdvancePage.selectDeliveryAddress("91546 Camphor Street Soweto");
        webAutomationAdvancePage.NextPage();
        Assert.assertEquals(  webAutomationAdvancePage.getQuantityError(), "Quantity must be ≥ 1");
        // Quantity too high
        webAutomationAdvancePage.selectQuantity(11);
        webAutomationAdvancePage.selectDeliveryAddress("91546 Camphor Street Soweto");
        webAutomationAdvancePage.NextPage();
        Assert.assertEquals(webAutomationAdvancePage.getQuantityError(), "Quantity must be ≤ 10");
    }

    @Test
    public void addressRequiredValidation() {
        webAutomationAdvancePage.selectDeviceType("Phone");
        webAutomationAdvancePage.selectTabletBrand("Samsung");
        webAutomationAdvancePage.selectStorage();
        webAutomationAdvancePage.selectColor("Black");
        webAutomationAdvancePage.selectQuantity(1);

        // Blank address
        webAutomationAdvancePage.selectDeliveryAddress("");
        webAutomationAdvancePage.NextPage();
        Assert.assertEquals( webAutomationAdvancePage.getAddressError(), "Address required");
    }

    @Test
    public void allCorrectNextStepShown() {
        webAutomationAdvancePage.selectDeviceType("Phone");
        webAutomationAdvancePage.selectTabletBrand("Samsung");
        webAutomationAdvancePage.selectStorage();
        webAutomationAdvancePage.selectQuantity(1);
        webAutomationAdvancePage.selectDeliveryAddress("91546 Camphor Street Soweto");

        webAutomationAdvancePage.NextPage();

        // Here you would assert Step 2 is visible, example:
        // Assert.assertTrue(step2Page.isStep2Visible());
    }
}
