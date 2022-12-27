package pages;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import java.nio.file.WatchEvent;

public class DepositPage extends BasePage{
    @FindBy(css="#selectedAccount")
    WebElement accountForDepositDropDown;

    @FindBy(css="#amount")
    WebElement depositAmount;

    @FindBy(xpath = "//button[contains(@class,'btn-primary')]")
    WebElement depositSubmitBtn;

    public void selectAccountForDeposit(String account){
        Select select = new Select(accountForDepositDropDown);
        select.selectByVisibleText(account);
    }
    public void enterDepositAmount(String amount){
        depositAmount.sendKeys(amount);
    }
    public void clickSubmitBtn(){
        depositSubmitBtn.click();
    }
}
