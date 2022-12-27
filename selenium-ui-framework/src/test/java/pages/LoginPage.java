package pages;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utilities.ConfigReader;

public class LoginPage extends BasePage {
    //@FindBy() annotation takes in a type of locator and the actual locator String itself in order
    @FindBy(id = "username")
    WebElement usernameInput;

    @FindBy(id = "password")
    WebElement passwordInput;

    @FindBy(id = "submit")
    WebElement submitBtn;

    @FindBy(xpath = "//img[@src='/bank/images/logo.png']")
    WebElement digitalBankBtn;

    @FindBy(xpath = "//span[text()='Registration Successful. Please Login']")
    WebElement registrationSuccessfulText;


    public void enterValidLoginInfo() {
        usernameInput.sendKeys("begaiymbaktybekova11@gmail.com");
        passwordInput.sendKeys("Miageb1003");
    }

    public void enterValidLoginInfo(String username, String password) {
        usernameInput.sendKeys(ConfigReader.getProperties(username));
        passwordInput.sendKeys(ConfigReader.getProperties(password));
    }

    public void verifyLoginPageDisplayed() {
        Assert.assertTrue("User is not on login page", digitalBankBtn.isDisplayed());
    }

    public void enterInvalidLoginInfo(String username, String password) {
        usernameInput.sendKeys(ConfigReader.getProperties(username));
        passwordInput.sendKeys(ConfigReader.getProperties(password));

    }

    public void clickSignInBtn() {
        submitBtn.click();
    }
}

