package commons;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;

import java.net.URL;

public class LearnBrowserNavigation extends CommonMethods {

    @Test
    public void learnBrowserNavigation() throws InterruptedException {
        WebDriver driver = getDriver();

        Thread.sleep(3000);
        // driver.navigate().essentially opens up a different url in the same driver session
        //it is the equivalent of using
        driver.navigate().to("http://18.116.88.132:8080/bank/login");
        Thread.sleep(3000);

        //driver.navigate().back(); will bring you to the original url you were on before going into a new page/link
        driver.navigate().back();

        Thread.sleep(3000);

        //does the opposite of the .back() method and will
        driver.navigate().forward();
        Thread.sleep(3000);

        //will refresh the current page
        driver.navigate().refresh();

        Thread.sleep(3000);
    }

    @Test
    public void practice1() {
        WebDriver driver1 = getDriver();
    }


    @Before
    public void setUp(){
        createDriver("http://www.saucedemo.com/");
    }
    @After
    public void cleanUp(){quitDriver();}
    }
