package commons;

import com.beust.ah.A;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;

import java.security.Key;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Set;

public class HandlingWindows extends CommonMethods {
    @Test
    public void learnWindowHandling() throws InterruptedException {
        WebDriver driver = getDriver();

        //driver.navigate().to("https://demoqa.com/browser-windows");

        WebElement tabButton = driver.findElement(By.xpath("//*[text()='New Tab']"));
        WebElement windowButton = driver.findElement(By.xpath("//*[text()='New Window']"));
        //.getWindowHandle()  returns the String window handle of the current window
        //here we are saving the window handle of the current as a String variable
        //so that we can return to it later
        String primaryWindow = driver.getWindowHandle();

        tabButton.click();
        windowButton.click();

        Thread.sleep(1000);
        // here we are taking the return type Set<String> and casting it to an ArrayList<String>
        // for easy access
        Set<String> windowSet = driver.getWindowHandles();
        ArrayList<String> windowList = new ArrayList<>(windowSet);
        // here are we are creating for each loop to cycle through the elements of the windows list
        // and then we aremaking sure that the current window isn't the primary window we were originally in
        for (String window : windowList) {
            if (!window.equals(primaryWindow)) {
                // here we are switch to the current window that passed all above conditions
                driver.switchTo().window(window);

                WebElement header = driver.findElement(By.tagName("h1"));
                System.out.println(header.getText());
                // this method is different from driver.quit() it classes the specific window that is currently active
                driver.close();
            }
        }
        driver.switchTo().window(primaryWindow);
    }
        @Test
        public void windowHandlingExample() throws InterruptedException {

            WebDriver driver1 = getDriver();
            driver1.navigate().to("https://magento.softwaretestingboard.com/");
            Actions actions = new Actions(driver1);

            String primaryWindow = driver1.getWindowHandle();

            WebElement shopNewYogaBtn = driver1.findElement(By.xpath("//*[(text()='Shop New Yoga')]"));

            actions.keyDown(Keys.COMMAND).click(shopNewYogaBtn).keyUp(Keys.COMMAND).build().perform();

            ArrayList<String> windowList = new ArrayList<>(driver1.getWindowHandles());
              for (String windowHandle:windowList){

                  if(!windowHandle.equals(primaryWindow)){

                      driver1.switchTo().window(windowHandle);

                      //here we are checking the url of the current window that is active has the text we are looking for
                      if(!driver1.getCurrentUrl().contains("/collections/yoga-new.html")) {

                          driver1.close();
                      }
                  }
              }
              //here on out we are in a new window

            WebElement category = driver1.findElement(By.xpath("//li[@class='item category8']/strong"));

            Assert.assertTrue("Category does not match expected",
                    category.getText().equalsIgnoreCase("new luma yoga collection"));

            Thread.sleep(3000);
            //closing the current tab

            //switching to the original window
            driver1.switchTo().window(primaryWindow);

            Assert.assertTrue("Shop new yoga button not visible", shopNewYogaBtn.isDisplayed());
        }
    @Before
    public void setUp() {
        createDriver("https://demoqa.com/browser-windows");
    }
    @After
    public void cleanUp() {
        quitDriver();
    }
}

