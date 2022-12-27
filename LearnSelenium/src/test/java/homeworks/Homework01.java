package homeworks;

import commons.CommonMethods;
import commons.DayOne;
import commons.DayTwo;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Homework01 extends CommonMethods {
    @Before
    public void setUp(){
        createDriver("http://saucedemo.com/");
    }
    @Test
    public void addToCart() throws InterruptedException{
        //loginPage
        WebElement userNameInput = getDriver().findElement(By.id("user-name"));
        userNameInput.sendKeys("standard_user");

        WebElement passwordInput = getDriver().findElement(By.id("password"));
        passwordInput.sendKeys("secret_sauce");

        WebElement loginButton = getDriver().findElement(By.id("login-button"));
        loginButton.click();
        Thread.sleep(3000);
        //InventoryPage
        WebElement productPageTitle = getDriver().findElement(By.className("title"));
        Assert.assertTrue("product page is not displayed", productPageTitle.isDisplayed());
        Thread.sleep(3000);
        WebElement firstItemOnPage = getDriver().findElement(By.className("inventory_item_name"));
        WebElement addToCartButton = getDriver().findElement(By.id("add-to-cart-sauce-labs-backpack"));
        addToCartButton.click();
        WebElement cartButton = getDriver().findElement(By.className("shopping_cart_link"));
        cartButton.click();
        Thread.sleep(3000);
        //CartPage
        WebElement cartPageTitle = getDriver().findElement(By.className("title"));
        Assert.assertTrue("Cart Page is not displayed", cartPageTitle.isDisplayed());
        Thread.sleep(3000);
        WebElement sauceLabsBackpack = getDriver().findElement(By.className("inventory_item_name"));
        Assert.assertTrue("The Sauce Labs Backpack is not displayed", sauceLabsBackpack.isDisplayed());
        Thread.sleep(3000);
    }
    @After
    public void cleanUp(){
        getDriver().quit();
    }
    }