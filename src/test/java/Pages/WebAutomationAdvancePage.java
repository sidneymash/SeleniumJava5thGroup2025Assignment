package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.titleContains;
import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;

public class WebAutomationAdvancePage {

    WebDriver driver;

    @FindBy(id = "inventory-title")
    WebElement inventoryHeader_id;

    @FindBy(id = "deviceType")
    WebElement deviceTypeDropDown_id;

    @FindBy(id = "brand")
    WebElement tabletBrand_id;

    @FindBy(id = "storage-128GB")
    WebElement selectStorage_id;


    @FindBy(id = "color")
    WebElement colorDropDown_id;

    @FindBy(id = "quantity")
    WebElement quantityDropDown_id;

    @FindBy(id = "address")
    WebElement deliverAddress_id;

    @FindBy(id = "inventory-next-btn")
    WebElement nextPage_id;

    @FindBy(id = "shipping-option-standard")
    WebElement shippingMethod_id;

    @FindBy(id = "warranty-option-1yr")
    WebElement selectWarranty_id;

    @FindBy(id = "discount-code")
    WebElement enterDiscountCode_id;

    @FindBy(id = "apply-discount-btn")
    WebElement applyDiscount_id;

   // @FindBy(id = "add-to-cart-btn")
   // WebElement addCart_id;

    @FindBy(id = "purchase-device-btn")
    WebElement confirmPurchase_id;

    @FindBy(id = "view-history-btn")
    WebElement viewInvoice_id;

    @FindBy(css = "button[id^='view-invoice-INV-']")
    WebElement viewCurrentInvoice_id;




    public WebAutomationAdvancePage(WebDriver driver) {
        this.driver = driver;
    }

    public void verifyInventoryHeaderIsDisplayed() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(visibilityOf(inventoryHeader_id));
        inventoryHeader_id.isDisplayed();
    }

    public void selectDeviceType(String deviceType) {
        deviceTypeDropDown_id.sendKeys(deviceType);
    }

    public void selectTabletBrand(String deviceBrand) {
        tabletBrand_id.sendKeys(deviceBrand);
    }

    public void selectStorage() {
        selectStorage_id.click();
    }

    public void selectColor(String color) {
        colorDropDown_id.sendKeys(color);
    }

    public void selectQuantity(int quantity) {
        quantityDropDown_id.clear();
        quantityDropDown_id.sendKeys(String.valueOf(quantity));
    }

    public void selectDeliveryAddress(String address) {
        deliverAddress_id.sendKeys(address);
    }

    public void NextPage() {
        nextPage_id.click();
    }
    public void selectShippingMethod() {
        shippingMethod_id.click();
    }
    public void selectWarranty(){
        selectWarranty_id.click();}

    public void enterDiscountCode(String discountCode) {
        enterDiscountCode_id.sendKeys(discountCode);
    }

    public void applyDiscountCode() {
        applyDiscount_id.click();}

    public void confirmPurchase() {
        confirmPurchase_id.click();}

    public void selectViewInvoice() {
        viewInvoice_id.click();}

    public void selectCurrentInvoice() {
        viewCurrentInvoice_id.click();}

   // public void clickAddCart() {
    //    addCart_id.click();}


}
