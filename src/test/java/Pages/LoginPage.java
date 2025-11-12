package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;

public class LoginPage {
    WebDriver driver;

    @FindBy(id = "login-email")
    WebElement loginEmail_id;
    @FindBy(id = "login-password")
    WebElement loginPassword_id;
    @FindBy(id = "login-submit")
    WebElement loginSubmit_id;

    @FindBy(id = "signup-toggle")
    WebElement signUp_id;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterLoginEmail(String email) {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(visibilityOf(loginEmail_id));
        loginEmail_id.clear();
        loginEmail_id.sendKeys(email);
    }

    public void enterPasswordId(String password) {
        loginPassword_id.clear();
        loginPassword_id.sendKeys(password);
    }

    public void clickLogin() {
        loginSubmit_id.click();
    }

    public void clickSignup() {
        signUp_id.click();
    }

    public void handleLoginFailure() {
        try {
            // Wait briefly for alert
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
            wait.until(driver -> isAlertPresent(driver));

            Alert alert = driver.switchTo().alert();
            String alertMessage = alert.getText();
            alert.accept();
            // If the alert message indicates user doesn’t exist, click Sign Up
            if (alertMessage.toLowerCase().contains("invalid")) {
                clickSignup();
            }
        } catch (TimeoutException e) {
            System.out.println("No alert found — assuming login was successful.");
        }
    }
    private boolean isAlertPresent(WebDriver driver) {
        try {
            driver.switchTo().alert();
            return true;
        } catch (NoAlertPresentException ex) {
            return false;
        }
    }
}


