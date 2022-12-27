package pages;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utilities.ConfigReader;

public class NavigateLoginTestPage extends BasePage{

    @FindBy(id = "username")
    WebElement usernameInput;

    @FindBy(id = "password")
    WebElement passwordInput;

    @FindBy(id = "submit")
    WebElement submitBtn;

    @FindBy(xpath = "//span[@class=\"badge badge-pill badge-danger\"]")
    WebElement errorMsg;

    public void enterInvalidLogInCredentials(String invalidUsername, String invalidPassword){
        usernameInput.sendKeys(ConfigReader.getProperties(invalidUsername));
        passwordInput.sendKeys(ConfigReader.getProperties(invalidPassword));
    }
    public void clickOnSubmitBtn(){
        submitBtn.click();
    }
    public void verifyErrorMsgIsPresent(){
        Assert.assertTrue("Error message is not displayed", errorMsg.isDisplayed());
    }
}

