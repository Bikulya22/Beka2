package pages;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utilities.ConfigReader;

import javax.crypto.Cipher;
import java.util.List;

public class ViewSavingAccountPage extends BasePage{

    @FindBy (xpath ="//*[text()='Confirmation']")
    WebElement confirmation;

    @FindBy(xpath = "//*[text()='View Saving Accounts']")
    WebElement viewSavingAccountPage;

    @FindBy(xpath = "//*[@action='/bank/account/saving-view']")
    List<WebElement> accountNames;


    public void verifyViewSavingAccountPage(){
        Assert.assertTrue(viewSavingAccountPage.isDisplayed());
    }

    public void verifyUserIsAbleToSeeConfirmationIcon(){
        Assert.assertTrue(confirmation.isDisplayed());
    }
    public void confirmInformationForNewlyCreatedSavingAccount(){
        for(WebElement accountInfo:accountNames){
            String accountName = ConfigReader.getProperties("savings.name");
            String accountBalance = ConfigReader.getProperties("savings.deposit");
            String accountType = ConfigReader.getProperties("Savings.accountType");
            String accountOwnership = ConfigReader.getProperties("savings.ownership");

            if(accountInfo.getText().contains(accountName)&&
                    accountInfo.getText().contains(accountBalance)&&
                    accountInfo.getText().contains(accountType)&&
            accountInfo.getText().contains(accountOwnership)){
                System.out.println("Success!!!");
            }
        }
    }
}
