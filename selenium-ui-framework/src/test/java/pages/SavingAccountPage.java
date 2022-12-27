package pages;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SavingAccountPage extends BasePage{

    @FindBy(xpath= "//*[text()='Create Savings']")
    WebElement createSavingTitle;

    @FindBy(xpath = "//*[@for='Savings']//input")
    WebElement savingsAccountTypeRadio;

    @FindBy(xpath = "//*[@for='Individual']//input")
    WebElement individualOwnershipRadio;

    @FindBy(xpath = "//*[@class='col col-sm-4']//input")
    WebElement accountNameBar;

    @FindBy(xpath = "//*[@class='row form-group'][2]//input")
    WebElement initialDepositBar;

    @FindBy(id ="NewSavingSubmit")
    WebElement submitBtn;

    public void verifyUSerIsOnCreateNewSavingPage(){
        Assert.assertTrue(createSavingTitle.isDisplayed());
    }
    public void fillTheFormWithValidCredentials(){
        savingsAccountTypeRadio.click();
        individualOwnershipRadio.click();
        accountNameBar.click();
        initialDepositBar.click();

    }
    public void userClickSubmitBtn(){submitBtn.click();
    }


}
