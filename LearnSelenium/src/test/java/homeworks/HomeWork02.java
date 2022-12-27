package homeworks;

import commons.CommonMethods;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Homework02 extends CommonMethods {

    @Test
    public void dropDownPriceFilter() throws InterruptedException {
//       Create a test method in a new Homework2 class to:
//Open and login to saucedemo.com
//Then click on the filter and select Price (low to high) (Seem image attached below)
//Assert that the span with active-option class value has changed to the option you selected
//Now refresh the page and ensure that the filter changed back to its original state
//
//        OPTIONAL advanced task
//        Before refreshing the page ensure that the first item is indeed the cheapest one.
        WebDriver driver=getDriver();
        driver.navigate().to("https://www.saucedemo.com/");
        loginToSauceDemo();
        WebElement filterProduct= driver.findElement(By.cssSelector(".product_sort_container"));
        Thread.sleep(3000);
        Select filterDropDown=new Select(filterProduct);
        filterDropDown.selectByVisibleText("Price (low to high)"); //selecting this option
        //Asserting that the option has changed to the value that has been selected
        WebElement optionPriceLoHi= driver.findElement(By.xpath("//option[@value='lohi']"));
        Assert.assertTrue( optionPriceLoHi.getText().contains("Price (low to high)"));
        Thread.sleep(3000);
        //Another way of asserting that the option has changed to the value that has been selected
        WebElement activeOption=driver.findElement(By.className("active_option"));
        Assert.assertTrue("Correct option is not displayed", activeOption.getText().equalsIgnoreCase("Price (low to high)") );
        Assert.assertTrue( optionPriceLoHi.isDisplayed());
        Thread.sleep(3000);
        List<WebElement> priceList=driver.findElements(By.className("inventory_item_price"));
        int lowest=Integer.MAX_VALUE;
        for (int i = 0; i < priceList.size()-1; i++) {
            for (int j = 0; j <  priceList.size(); j++) {
                int price= Integer.valueOf(priceList.get(i).getText().replaceAll("[^0-9]",""));
                if(price<lowest){
                    lowest=price;
                }
            }
        }
        System.out.println(lowest);
        System.out.println(priceList.get(0).getText().replaceAll("[^0-9]", ""));
        Assert.assertTrue(lowest==Integer.valueOf(priceList.get(0).getText().replaceAll("[^0-9]", "")));
        driver.navigate().refresh();
        Thread.sleep(3000);
        WebElement filterProductOriginal= driver.findElement(By.cssSelector(".product_sort_container"));
        Assert.assertTrue("filter is not in its original state", filterProductOriginal.isDisplayed());
    }
    @Before
    public void setUp(){
       createDriver("https://www.saucedemo.com/");
    }
    @After
    public void cleanUp(){
        quitDriver();
    }
}

