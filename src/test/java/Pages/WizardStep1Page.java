package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class WizardStep1Page {

    WebDriver driver;
    WebDriverWait wait;

    @FindBy(id = "device-type")
    WebElement deviceDropdown;

    @FindBy(id = "brand")
    WebElement brandDropdown;

    @FindBy(id = "storage")
    WebElement storageDropdown;

    @FindBy(id = "quantity")
    WebElement quantityField;

    @FindBy(id = "address")
    WebElement addressField;

    @FindBy(id = "next-button")
    WebElement nextButton;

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

    public WizardStep1Page(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // --- Actions ---
    public void selectDevice(String device) {
        wait.until(ExpectedConditions.visibilityOf(deviceDropdown));
        Select select = new Select(deviceDropdown);
        select.selectByVisibleText(device);
    }

    public void selectBrand(String brand) {
        wait.until(ExpectedConditions.visibilityOf(brandDropdown));
        Select select = new Select(brandDropdown);
        select.selectByVisibleText(brand);
    }

    public void selectStorage(String storage) {
        wait.until(ExpectedConditions.visibilityOf(storageDropdown));
        Select select = new Select(storageDropdown);
        select.selectByVisibleText(storage);
    }

    public void enterQuantity(String qty) {
        wait.until(ExpectedConditions.visibilityOf(quantityField));
        quantityField.clear();
        quantityField.sendKeys(qty);
    }

    public void enterAddress(String address) {
        wait.until(ExpectedConditions.visibilityOf(addressField));
        addressField.clear();
        addressField.sendKeys(address);
    }

    public void clickNext() {
        wait.until(ExpectedConditions.elementToBeClickable(nextButton));
        nextButton.click();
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
}
