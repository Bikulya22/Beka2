package pages;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utilities.ConfigReader;

import java.security.SecureRandom;

public class RememberMeTest extends BasePage {
    @FindBy(id = "username")
    WebElement usernameInput;

    @FindBy(id = "password")
    WebElement passwordInput;

    @FindBy(xpath = "//input[@id='remember-me']")
    WebElement rememberMeBox;

    @FindBy(id = "submit")
    WebElement submitBtn;


    public void enterValidLoginInfo() {
        usernameInput.sendKeys("begaiymbaktybekova11@gmail.com");
        passwordInput.sendKeys("Miageb1003");
    }

    public void enterValidLoginInfo(String username, String password) {
        usernameInput.sendKeys(ConfigReader.getProperties(username));
        passwordInput.sendKeys(ConfigReader.getProperties(password));
    }
    public void clickRememberMeBox(){

        rememberMeBox.click();
    }
    public void returnToLoginPage(){
       driver.navigate().back();

    }
    public void userIsOnLoginPage(){

        Assert.assertTrue("User is not on login page", submitBtn.isDisplayed());
    }
    public void userEnterValidPassword(String password){
        passwordInput.sendKeys(ConfigReader.getProperties(password));
    }
    public void clickSignInButton(){
        clickSignInButton();

    }
}
