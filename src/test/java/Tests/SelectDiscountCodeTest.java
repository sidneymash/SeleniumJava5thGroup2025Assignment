package Tests;

import org.testng.annotations.BeforeMethod;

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
    }
}
