package commons;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BrowserSynchronization extends DayOne {
    @Test
    public void learnWaits(){
        WebDriver driver = getDriver();
        // creating an object of webDriver class and passing the driver (to access
        WebDriverWait driverWait = new WebDriverWait(driver, Duration.ofSeconds(30));
        //we can find this element by:
        //xpath // button [@id='startStopButton'
        //id startStopButton
        //Css #startStopButton
        WebElement startButton = driver.findElement(By.xpath("//button[@id ='startStopButton']"));
        //xpath //div[@role='progressbar']
        //Css #progressBr div.progress-bar
        WebElement progressBar = driver.findElement(By.cssSelector("#progressBar div.progress-bar"));
        startButton.click();
        String expectedValue = "100%";

        //using our driverWait variable to call until method to wait for textToBePresentInElement() condition to return true
        //note: if the condition is true before the time is up it will not wait for the full time
        driverWait.until(ExpectedConditions.textToBePresentInElement(progressBar, "100 %"));
        Assert.assertTrue("Value does not match expected",progressBar.getText().contains("100%"));
        System.out.println(progressBar.getText());

    }
    @Before
    public void setUp(){
        createDriver();
    }
    @After
    public void cleanUp(){quitDriver();}

}