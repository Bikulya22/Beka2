package commons;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static java.lang.Thread.*;

public class FileUpload extends DayOne{
    @Test
    public void learnFileUpload() throws InterruptedException {
        WebDriver driver = getDriver();


        WebElement fileUploadInput = driver.findElement(By.cssSelector("#uploadFile"));

        fileUploadInput.sendKeys("/Users/begajymbaktybekova/Desktop/TestFile.txt");

        Thread.sleep(5000);
    }
    @Before
    public void setUp(){
        createDriver();
    }
    @After
    public void cleanUp(){quitDriver();}
}
