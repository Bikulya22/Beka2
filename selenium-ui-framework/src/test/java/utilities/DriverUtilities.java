package utilities;

import io.cucumber.java.Scenario;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;

import java.net.URL;
import java.time.Duration;

public class DriverUtilities {
    static WebDriver driver;

    public static void createDriver(Scenario scenario) {
        //set up an if statement to determine what the app.host value is. if it is localhost we will run test
       if (ConfigReader.getProperties("app.host").equalsIgnoreCase("localhost")) {

            switch (ConfigReader.getProperties("app.browser")) {
                case "firefox":
                    WebDriverManager.firefoxdriver().setup();
                    driver = new FirefoxDriver();
                    break;
                case "safari":
                    WebDriverManager.safaridriver().setup();
                    driver = new SafariDriver();
                    break;
                default:
                    //WebDriverManager essentially removes the need to manually manage any driver.
                    //we can download and use the driver we want by having this dependency.
                    WebDriverManager.chromedriver().setup();
                    driver = new ChromeDriver();
            }
            //else if the value app.host is saucelabs we are setting up a remoteDriver to run tests on sauceLabs
        } else if (ConfigReader.getProperties("app.host").equalsIgnoreCase("saucelabs")) {
            //Here we are setting up mutable capabilities which are essentially settings
            //The sauceOptions variable is used to store the username and accessKey for your sauceLabs account

            MutableCapabilities sauceOptions = new MutableCapabilities();
            sauceOptions.setCapability("username", ConfigReader.getProperties("sauce.username"));
            sauceOptions.setCapability("accessKey", ConfigReader.getProperties("sauce.accessKey"));
            //The capabilities variable is used to store all the general driver/platform information as well as passthe
            //sauce options to the hub
            MutableCapabilities capabilities = new MutableCapabilities();
            capabilities.setCapability("browserName", ConfigReader.getProperties("sauce.browserName"));
            capabilities.setCapability("browserVersion", ConfigReader.getProperties("sauce.browserVersion"));
            capabilities.setCapability("platformName", ConfigReader.getProperties("sauce.platformName"));
            capabilities.setCapability("sauce:options", sauceOptions);
            capabilities.setCapability("name", scenario.getName());
            try {
                // here we are initializing the WebDriver to a Remote driver a passing the URL to the  Selenium grid hub
                //and passing the necessary capabilities
                driver = new RemoteWebDriver(new URL(ConfigReader.getProperties("sauce.urlWest")), capabilities);
                //here we are casting the driver into JavascriptExecutor and
                ((JavascriptExecutor) driver).executeScript("sauce:job-name=" + scenario.getName());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        driver.manage().window().maximize();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        driver.get(ConfigReader.getProperties("app.baseurl"));
    }
    public static void quitDriver(Scenario scenario) {
        if (ConfigReader.getProperties("app.host").equalsIgnoreCase("sauceLabs")) {
           // ((JavascriptExecutor) driver).executeScript("sauce:job-result="+(scenario.isFailed()? "failed" : "passed"));
            //This ternary operator will do the same thing as the below if statement
            // //We are creating this if statement to determine wether the scenario failed or passed and are passing the
            //data to sauceLabs
            if(scenario.isFailed()) {
                ((JavascriptExecutor) driver).executeScript("sauce:job-result=failed");
            }else{
                ((JavascriptExecutor) driver).executeScript("sauce:job-result=passed");
            }
        }
        driver.quit();
    }
    public static WebDriver getDriver() {
        return driver;
    }
}