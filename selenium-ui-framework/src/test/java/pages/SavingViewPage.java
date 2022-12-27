package pages;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utilities.ConfigReader;

import java.util.List;

public class SavingViewPage extends BasePage {
    //@FindBy(xpath = "//div[@class='page-header float-left']")
    WebElement confirmation;

    @FindBy(xpath =  "//div[@class='page-header float-left']")
    WebElement viewSavingAccountPage;

    @FindBy(id = "firstRow")
    List<WebElement> accountNames;

    public void verifyViewSavingAccountPage() {
        Assert.assertTrue(viewSavingAccountPage.isDisplayed());
    }

    public void verifyUserIsAbleToSeeConfirmationIcon() {
        Assert.assertTrue(confirmation.isDisplayed());
    }

    public void confirmInformationForNewlyCreatedSavingsAccount() {

        for (WebElement accountInfo : accountNames) {
            String accountName = ConfigReader.getProperties("savings.name");
            String accountBalance = ConfigReader.getProperties("savings.deposit");
            String accountType = ConfigReader.getProperties("Savings.accountType");
            String accountOwnership = ConfigReader.getProperties("savings.ownership");
            if (accountInfo.getText().contains(accountName) &&
                    accountInfo.getText().contains(accountBalance) &&
                    accountInfo.getText().contains(accountType) &&
                    accountInfo.getText().contains(accountOwnership)) {
                System.out.println("Success!!!");
            }
        }
    }
}