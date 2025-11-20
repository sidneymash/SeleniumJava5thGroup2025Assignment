package Pages;

import Tests.Base;
import Pages.RegistrationPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class RegistrationPage  {

    WebDriver driver;
    WebDriverWait wait;

    @FindBy(id = "register-firstName")
    WebElement firstName_id;

    @FindBy(id = "register-lastName")
    WebElement lastName_id;

    @FindBy(id = "register-email")
    WebElement userEmail_id;

    @FindBy(id = "register-password")
    WebElement userPassword_id;

    @FindBy(id = "register-confirmPassword")
    WebElement userConfirmPassword_id;

    @FindBy(id = "register-submit")
    WebElement createAccount_id;

    @FindBy(id = "registration-alert")
    WebElement registrationAlert;

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public void waitForRegistrationForm() {
        wait.until(ExpectedConditions.visibilityOf(firstName_id));
    }

    public void enterFirstName(String FirstName) {
        firstName_id.clear();
        firstName_id.sendKeys(FirstName);
    }

    public void enterLastName(String LastName) {
        lastName_id.clear();
        lastName_id.sendKeys(LastName);
    }

    public void userEmail(String UserEmail) {
        userEmail_id.clear();
        userEmail_id.sendKeys(UserEmail);
    }

    public void userPassword(String UserPassword) {
        userPassword_id.clear();
        userPassword_id.sendKeys(UserPassword);
    }

    public void userConfirmPassword(String userConfirmPass) {
        userConfirmPassword_id.clear();
        userConfirmPassword_id.sendKeys(userConfirmPass);
    }

    public void clickCreateAccount() {
        createAccount_id.click();
    }

    public String getAlertMessage() {
        return registrationAlert.getText().trim();
    }



    public void createUser(String firstName, String lastName, String email, String password, String confirmPassword) {
        enterFirstName(firstName);
        enterLastName(lastName);
        userEmail(email);
        userPassword(password);
        userConfirmPassword(confirmPassword);
        clickCreateAccount();
    }

    //


}
