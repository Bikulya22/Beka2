package homeworks;

import commons.CommonMethods;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import javax.swing.*;

public class Homework03 extends CommonMethods {

    @Test
    public void homework() throws InterruptedException {
        //1. in a new Homework class open this page: https://magento.softwaretestingboard.com/
        WebDriver driver = getDriver();
        Actions actions = new Actions(driver);

        //2.Once on the page scroll down to the button of the page where the "Hot Sellers" section is visible
        WebElement hotSellersSection = driver.findElement(By.xpath("//h2"));
        actions.scrollToElement(hotSellersSection).build().perform();
        Thread.sleep(5000);
        Assert.assertTrue("hot sellers section is not visible", hotSellersSection.isDisplayed());
        actions.scrollByAmount(0,700).build().perform();

        //3.Select an item and hover over it
        WebElement hoverToRadiantTee = driver.findElement(By.xpath("//img[contains(@alt,'Radiant Tee')]"));
        actions.moveToElement(hoverToRadiantTee).build().perform();
        Thread.sleep(4000);

        //4.Write hovering assert that the add to cart button is visible then select the size and color
        WebElement addToCartRadiantTee = driver.findElement(By.xpath("//ol[@class='product-items widget-product-grid']/li[1]/div/div/div[4]//button/span"));
        //Assert.assertTrue("Add to cart button is not visible", addToCartRadiantTee.isDisplayed());
        WebElement sizeMRadiantTree = driver.findElement(By.cssSelector("#option-label-size-143-item-167"));
        actions.click(sizeMRadiantTree).build().perform();
        WebElement colorBlueRadiantTree = driver.findElement(By.cssSelector("#option-label-color-93-item-50"));
        actions.click(colorBlueRadiantTree).build().perform();
        Thread.sleep(5000);
        actions.click(addToCartRadiantTee).build().perform();
        Thread.sleep(3000);

        //5. once item is added to cart page should reload
        driver.navigate().refresh();
        Thread.sleep(5000);

        //6.After page has been reloaded you can proceed to check out. (Either through the cart icon or the cart page)
        WebElement cartIcon = driver.findElement(By.cssSelector(".action.showcart"));
        actions.click(cartIcon).build().perform();
        WebElement proceedToCheckoutBtn = driver.findElement(By.cssSelector("#top-cart-btn-checkout"));
        actions.moveToElement(proceedToCheckoutBtn).click().build().perform();
        Thread.sleep(5000);

        //7.Once on checkout page fill out the form USE FAKE INFO (Try to challenge yourself and use complex locators)
        WebElement checkOutPage = driver.findElement(By.cssSelector(".opc-progress-bar"));
        Assert.assertTrue("not on checkout page", checkOutPage.isDisplayed());

        WebElement emailInput = driver.findElement(By.xpath("//div[@id='checkout-step-shipping']/form/fieldset[1]//input[@name='username']"));
        emailInput.sendKeys("janny@jack.com");
        WebElement firstNameInput = driver.findElement(By.xpath("//div[@id='shipping-new-address-form']/div/div[1]/input[@name='firstname']"));
        firstNameInput.sendKeys("Janny");
        WebElement lastNameInput = driver.findElement(By.xpath("//div[@id='shipping-new-address-form']/div[2]/div/input[@name='lastname']"));
        lastNameInput.sendKeys("Jack");
        WebElement companyName = driver.findElement(By.xpath("//div[@id='shipping-new-address-form']/div[3]/div/input[@name='company']"));
        companyName.sendKeys("JannyJack");

        WebElement streetAddressInput = driver.findElement(By.xpath("//div[@id='shipping-new-address-form']/fieldset//div/div[1]/div/input"));
        streetAddressInput.sendKeys("1234 Lincoln st.");
        WebElement cityInput = driver.findElement(By.xpath("//div[@id='shipping-new-address-form']/div[4]/div/input"));
        cityInput.sendKeys("Chicago");
        WebElement stateSelect = driver.findElement(By.xpath("//div[@id='shipping-new-address-form']/div[5]/div//select"));
        Select selectOptions= new Select(stateSelect);
        selectOptions.selectByVisibleText("Illinois");
        WebElement zipCodeInput = driver.findElement(By.xpath("//div[@id='shipping-new-address-form']/div[7]/div/input"));
        zipCodeInput.sendKeys("60060");
        WebElement countrySelect = driver.findElement(By.xpath("//div[@id='shipping-new-address-form']/div[8]/div/select"));
        selectOptions = new Select(countrySelect);
        selectOptions.selectByVisibleText("United States");

        WebElement phoneInput = driver.findElement(By.xpath("//div[@id='shipping-new-address-form']/div[9]/div/input"));
        phoneInput.sendKeys("312-222-3456");
        WebElement checkMarkFirst = driver.findElement(By.xpath("//form[@id='co-shipping-method-form']//tr[1]//td/input"));
        checkMarkFirst.click();
        WebElement nextButtonCheckoutPage = driver.findElement(By.xpath("//div[@id='shipping-method-buttons-container']/div/button"));
        nextButtonCheckoutPage.click();
        Thread.sleep(5000);

        //8.Once you reach Review & Payments assert that the info you entered is the info displayed
        WebElement paymentPageTitle = driver.findElement(By.cssSelector(".payment-group .step-title"));
        Assert.assertTrue("Not on Review and payment Page", paymentPageTitle.isDisplayed());
        WebElement billingAddressDisplayed = driver.findElement(By.xpath("//div[@class='billing-address-details']"));

        //9.Then hit place order and assert that your order has been placed by checking the success screen.
        WebElement placeOrderButton = driver.findElement(By.xpath("//div[@class='payment-method-content']/div[4]//button"));
        actions.click(placeOrderButton).build().perform();
        Thread.sleep(5000);
        WebElement orderPlacePage = driver.findElement(By.xpath("//span[contains(text(),'Thank you')]"));
        Assert.assertTrue("Order has not been placed", orderPlacePage.isDisplayed());

    }
    @Before
    public void setUp(){
        createDriver(" https://magento.softwaretestingboard.com/");
    }
    @After
    public void cleanUp(){
        quitDriver();
    }
}


