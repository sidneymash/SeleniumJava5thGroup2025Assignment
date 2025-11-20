package Tests;

import Pages.RegistrationPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RegistrationTest extends Base {

    RegistrationPage registrationPage;

    @BeforeMethod
    public void setUpTest() {
        registrationPage = new RegistrationPage(driver);
    }

    @Test(priority = 0)
    public void mismatchPasswordTest() throws InterruptedException {

        homePage.verifyHomePageIsDisplayed();
        homePage.clickLearningMaterial();
        loginPage.clickSignup();
        Thread.sleep(4000);
        registrationPage.createUser("Sipho",
                "maba",
                "sipho@gmail.com",
                "123456789",
                "12345678");
        registrationPage.clickCreateAccount();

       Assert.assertEquals(registrationPage.getAlertMessage(),
                "Passwords do not match!");


        Thread.sleep(6000);
    }

    @Test(priority = 1)
    public void badEmailTest() throws InterruptedException {

        homePage.verifyHomePageIsDisplayed();
        homePage.clickLearningMaterial();
        loginPage.clickSignup();
        Thread.sleep(4000);
        registrationPage.enterFirstName("sidney");
        registrationPage.enterLastName("Mash");
        registrationPage.userEmail("test");
        registrationPage.userPassword("24681001");
        registrationPage.userConfirmPassword("24681001");

        registrationPage.clickCreateAccount();

      /*  Assert.assertEquals(registrationPage.getAlertMessage(),
                "Please enter a valid address");

       */
        Thread.sleep(6000);
    }

    @Test(priority = 2)
    public void passwordShortTest() throws InterruptedException {

        homePage.verifyHomePageIsDisplayed();
        homePage.clickLearningMaterial();
        loginPage.clickSignup();

        registrationPage.createUser("Siphpo",
                "mabasoa",
                "siphoman@gmail.com",
                "1234",
                "1234");
        registrationPage.clickCreateAccount();
     /*   Assert.assertEquals(registrationPage.getAlertMessage(),
                "Password must be at least 8 characters long");

      */
        Thread.sleep(8000);
    }

    @Test(priority = 3)
    public void SuccessfulRegistrationTest() throws InterruptedException {

        homePage.verifyHomePageIsDisplayed();
        homePage.clickLearningMaterial();
        loginPage.clickSignup();
        Thread.sleep(4000);
        registrationPage.createUser("Siphoo",
                "mabasa",
                "siphoman@gmail.com",
                "123456789",
                "123456789");
        registrationPage.clickCreateAccount();
  /*      Assert.assertEquals(registrationPage.getAlertMessage(),
                "Registration successful");

   */
        Thread.sleep(4000);
    }

}
