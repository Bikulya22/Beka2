package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class DriverUtils {
    private static WebDriver driver;

    public void createDriver(String url){
        System.setProperty("webdriver.chrome.driver","src/test/java/driver/chromedriver");

        driver = new ChromeDriver(); //create object of webdriver interface
        driver.get(url);// pulls up url

        //sets up an implicit wait that waits the Duration.ofSeconds() for every
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        //driver.manage().window().maximize(); will maximaze the window of the current driver session
        driver.manage().window().maximize();
    }
    public void quitDriver(){
        driver.close();
        driver.quit();

    }
    public WebDriver getDriver(){
        return driver;
    }
}

