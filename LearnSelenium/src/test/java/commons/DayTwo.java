package commons;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class DayTwo extends DayOne {
    @Before
    public void setUp() {
        createDriver();
    }

    @Test
    public void login() throws InterruptedException {

        WebDriver driver = getDriver();
        driver.navigate().to("http://saucedemo.com/");

        WebElement usernameInput = driver.findElement(By.cssSelector("#user-name"));
        WebElement passwordInput = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.id("login-button"));

        //Login
        usernameInput.sendKeys("standard_user");
        passwordInput.sendKeys("secret_sauce");
        loginButton.click();



        WebElement titleElement = driver.findElement(By.className("title"));
        Assert.assertTrue(titleElement.isDisplayed());

        List<WebElement> inventoryItemDescriptions = driver.findElements(By.className("inventory_item_desc"));

        for (WebElement webElement: inventoryItemDescriptions){
            System.out.println(webElement.getText());
            System.out.println("===========================");
        }
        Thread.sleep(5000);

    }
    @After
    public void cleanUp() {
        quitDriver();
    }
}