package practice;

import commons.CommonMethods;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Practice2 extends CommonMethods {
    @Test
    public void practice(){
        WebDriver driver = getDriver();
        Actions actions = new Actions(driver);
        WebElement usernameInput = driver.findElement(By.id("firstname"));
        WebElement usernameInput1 = driver.findElement(By.id("lastname"));

        WebElement dropdown = driver.findElement(By.xpath("//select"));
        Select seleniumCommands = new Select(dropdown);

    }
    @Before
    public void setUp() {
        createDriver("https://www.techlistic.com/p/selenium-practice-form.html");
    }
    @After
    public void cleanUp() {
        quitDriver();
    }
}

