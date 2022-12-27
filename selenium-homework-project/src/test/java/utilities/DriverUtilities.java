
package utilities;

        import io.github.bonigarcia.wdm.WebDriverManager;
        import org.openqa.selenium.WebDriver;
        import org.openqa.selenium.WebElement;
        import org.openqa.selenium.chrome.ChromeDriver;
        import org.openqa.selenium.edge.EdgeDriver;
        import org.openqa.selenium.firefox.FirefoxDriver;
        import org.openqa.selenium.safari.SafariDriver;

        import java.time.Duration;

public class DriverUtilities {
    static WebDriver driver;

    public static void createDriver() {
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
        driver.manage().window().maximize();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        driver.get(ConfigReader.getProperties("app.baseurl"));
    }
    public static WebDriver getDriver () {
        return driver;
    }
}

