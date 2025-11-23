package Pages;

import com.microsoft.schemas.office.office.CTLock;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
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

    @FindBy(id = "storage-64GB")
    WebElement selectStorage2_id;

    @FindBy(id = "storage-256GB")
    WebElement selectStorage3_id;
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

    @FindBy(id = "warranty-option-2yr")
    WebElement selectWarranty2_id;

    @FindBy(id = "discount-code")
    WebElement enterDiscountCode_id;

    @FindBy(id = "apply-discount-btn")
    WebElement applyDiscount_id;

    @FindBy(id = "add-to-cart-btn")
    WebElement addCart_id;

    @FindBy(id = "review-cart-btn")
    WebElement ViewCart_id;


    @FindBy(id = "confirm-cart-btn")
    WebElement clickPlaceOrder_id;

    @FindBy(id = "view-history-btn")
    WebElement viewInvoice_id;

    @FindBy(css = "button[id^='view-invoice-INV-']")
    WebElement viewCurrentInvoice_id;

    @FindBy(id = "error-summary")
    WebElement errorSummary;

    @FindBy(id = "device-error")
    WebElement deviceError;

    @FindBy(id = "brand-error")
    WebElement brandError;

    @FindBy(id = "storage-error")
    WebElement storageError;

    @FindBy(id = "quantity-error")
    WebElement quantityError;

    @FindBy(id = "address-error")
    WebElement addressError;

    @FindBy(id = "unit-price-value")
    WebElement unitPriceLabel;

    @FindBy(id = "subtotal-value")
    WebElement subtotalLabel;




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
    public void selectStorage2() {
        selectStorage2_id.click();
    }

    public void selectStorage3() {
        selectStorage3_id.click();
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

    public void selectWarranty() {
        selectWarranty_id.click();
    }
    public void selectWarranty2() {
        selectWarranty2_id.click();
    }

    public void
    enterDiscountCode(String discountCode) {
        enterDiscountCode_id.sendKeys(discountCode);
    }
    public void clearCode(){
        enterDiscountCode_id.clear();
    }

    public void applyDiscountCode() {
        applyDiscount_id.click();
    }



    public void selectViewInvoice() {
        viewInvoice_id.click();
    }

    public void selectCurrentInvoice() {
        viewCurrentInvoice_id.click();
    }

    public void clickAddCart() {
        addCart_id.click();

    }

    public void clickViewCart() {
        ViewCart_id.click();
    }

    public void clickPlaceOrder(){

        clickPlaceOrder_id.click();
    }

    // --- Get error messages ---
    public String getDeviceError() {
        return deviceError.getText().trim();
    }

    public String getBrandError() {
        return brandError.getText().trim();
    }

    public String getStorageError() {
        return storageError.getText().trim();
    }

    public String getQuantityError() {
        return quantityError.getText().trim();
    }

    public String getAddressError() {
        return addressError.getText().trim();
    }

    public String getErrorSummary() {
        return errorSummary.getText().trim();
    }
    // Get the unit price displayed
    public String getUnitPrice() {
        return unitPriceLabel.getText().trim();
    }

    // Get the subtotal displayed
    public String getSubtotalPrice() {
        return subtotalLabel.getText().trim();
    }

    // Clear device selection (resets the panel)
    public void clearDeviceSelection() {
       //clearDeviceButton.click();

    }

}
