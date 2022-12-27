package commons;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LearnJavaScriptExecution extends CommonMethods{
   @Test
   public void learnJsExecutor() throws InterruptedException {
       WebDriver driver= getDriver();

       //Since Chromedriver implements JavaScriptExecution interface
       JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;

       WebElement hotSellersTitle = driver.findElement(By.xpath("//h2[@class='title']"));
       Thread.sleep(3000);


       jsExecutor.executeScript("window.scrollBy(0,500)");
        Thread.sleep(3000);

        //here we are retrieving the y coordinate of the hotSellersTitle WebElement on the page
        int yPositionOfHotSellers = hotSellersTitle.getLocation().getY();

       //here we are passing the Y value of the hotSellersTitle position and concatenation into the string script.
       jsExecutor.executeScript("window.scrollBy(0," + yPositionOfHotSellers +")");
        Thread.sleep(3000);

        //Here we are using a different script and passing a variable WebElement as an Argument to the JS script
        jsExecutor.executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'nearest'})", hotSellersTitle);
        Thread.sleep(3000);


   }
    @Before
    public void setUp(){
        createDriver("https://demoqa.com");
    }
    @After
    public void cleanUp(){quitDriver();}
}

