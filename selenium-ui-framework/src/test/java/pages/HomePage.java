package pages;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    @FindBy(xpath = "//li[@class='active']")
    WebElement welcomeTestMessage;

    @FindBy(id = "deposit-menu-item")
    WebElement depositMenuItem;

    @FindBy(id="withdraw-menu-item")
    WebElement withdrawMenuItem;

    public void verifyPage() {
        Assert.assertTrue("Welcome test message not visible could be on wrong page",
                welcomeTestMessage.isDisplayed());
    }

    public void clickOnMenuItem(String menuItem) {
        switch (menuItem) {
            case "deposit":
                depositMenuItem.click();
                break;
            case "withdraw":
                withdrawMenuItem.click();
                break;
        }
    }

    public void verifySavingsDropDownIsVisible() {
    }

    public void clickingOnSavingsDropdown() {
    }

    public void clickOnNewSavingOption() {
    }
}