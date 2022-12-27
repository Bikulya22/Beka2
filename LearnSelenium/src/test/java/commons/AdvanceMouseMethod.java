package commons;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.experimental.theories.Theories;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.nio.file.WatchEvent;

public class AdvanceMouseMethod extends CommonMethods {
    @Test
    public void learnAdvanceMouseMethod() throws InterruptedException {
        WebDriver driver = getDriver();
        //Creating an object of the action class and passing webDriver as a parameter to it's constructor
        Actions actions = new Actions(driver);

        WebElement doubleClickBtn = driver.findElement(By.xpath("//button[contains(text(),'Double')]"));
        WebElement rightClickBtn = driver.findElement(By.xpath("//button[contains(text(),'Right')]"));
        //actions class has a lot of different methods to perform various different advanced mouse interactions and actions
        //In this case we are calling the .doubleClick() method and passing the element we wait to double click on
        //we are the calling the .build() method in order to build the actual sequence
        //And then the .perform() method which actually performs the actions
        //actions.doubleClick(doubleClickBtn).build().perform();

        //in this case we are performing the same double click but we are using the .moveToElement() method to first
        //move the "mouse" to the element and then perform the double click
        actions.moveToElement(doubleClickBtn).doubleClick().build().perform();
        Thread.sleep(3000);
        //the actions .contextClick() method will perform a right click/context click (synonyms) on the webElement that is pass
        //as a parameter
        actions.contextClick(rightClickBtn).build().perform();
        Thread.sleep(3000);
        driver.navigate().to("http://the-internet.herokuapp.com/hovers");
        Thread.sleep(1000);
        WebElement hoverIcon = driver.findElement(By.xpath("//div[@class='figure'][1]"));
        // here we are using the .moveToElement() method to essentially hover over a specific element
        actions.moveToElement(hoverIcon).build().perform();
        Thread.sleep(3000);

        WebElement viewProfileLink = driver.findElement(By.xpath("//div[@class='figure'][1]//a"));

        actions.keyDown(Keys.COMMAND).click(viewProfileLink).sendKeys(Keys.COMMAND).build().perform();
        Thread.sleep(3000);
    }

    @Test
    public void learnDragAndDrop() throws InterruptedException {
        WebDriver driver = getDriver();
        Actions actions = new Actions(driver);
        driver.navigate().to("https://demoqa.com/droppable");

        WebElement draggable = driver.findElement(By.id("draggable"));
        WebElement droppable = driver.findElement(By.id("droppable"));
        //dragAndDrop(WebElement, WebElement) method will drag the first parameter passed to the location of
        //second parameter passed
        actions.dragAndDrop(draggable,droppable).build().perform();
        Thread.sleep(3000);
        //input [@type='range']
        driver.navigate().to("https://demoqa.com/slider");

        WebElement slider = driver.findElement(By.xpath("//input[@type='range']"));

        //dragoAndDropBy(WebElement, xOffset, yOffset) method will drag the element by the given x and y offset
        actions.dragAndDropBy(slider, 50,0).build().perform();
        Thread.sleep(1000);

        actions.dragAndDropBy(slider, 70,0).build().perform();
        Thread.sleep(5000);

        }
        @Test
        public void learnScroll() throws InterruptedException {
        WebDriver driver = getDriver();
        Actions actions = new Actions(driver);
        driver.navigate().to("https://www.saucedemo.com/inventory.html");
        loginToSauceDemo();

        WebElement sauceLabsOnesie = driver.findElement(By.xpath("//div[text()='Sauce Labs Onesie']"));
        Thread.sleep(3000);
        //scrollToElements() method will to the WebElement passed as the parameter
        actions.scrollToElement(sauceLabsOnesie).build().perform();
        Thread.sleep(3000);
        //scrollByAmount() method will scroll by the specified amount on the x and y
        actions.scrollByAmount(0,500).build().perform();

        Thread.sleep(3000);

    }
    @Before
    public void setUp() {
        createDriver("https://demoqa.com/buttons");
    }
    @After
    public void cleanUp() {
        quitDriver();
    }
}

