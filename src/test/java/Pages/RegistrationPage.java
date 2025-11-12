package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage {

    WebDriver driver;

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

    public RegistrationPage(WebDriver driver){
        this.driver=driver;
    }

    public void enterFirstName (String FirstName){
        firstName_id.sendKeys(FirstName);
    }

public void enterLastNAme(String LastName){
        lastName_id.sendKeys(LastName);
}
    public void userEmail(String UserEmail){
        userEmail_id.sendKeys(UserEmail);
    }
    public void userPassword(String UserPassword){
    userPassword_id.sendKeys(UserPassword);
}
    public void userConfirmPassword(String userConfirmPass){
        userConfirmPassword_id.sendKeys(userConfirmPass);
    }
    public void createUser(){
        createAccount_id.click();
    }

}
