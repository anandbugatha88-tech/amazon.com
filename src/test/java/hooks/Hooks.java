package hooks;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Hooks {

    // Static driver and wait to reuse across scenarios
    public static WebDriver driver;
    public static WebDriverWait wait;

    @Before
    public void setup() {
        if (driver == null) {
            // Initialize ChromeDriver (ensure chromedriver path is in system PATH or set via System.setProperty)
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); // optional implicit wait
            wait = new WebDriverWait(driver, Duration.ofSeconds(30)); // explicit wait for elements
            System.out.println("Browser opened");
        }
    }

    @After
    public void teardown() {
        // Optionally do not quit browser after each scenario if you want faster execution
        // Hooks.closeBrowser(); // call manually after all tests if needed
    }

    // Call this at the end of all tests to close browser
    public static void closeBrowser() {
        if (driver != null) {
            driver.quit();
            driver = null;
            System.out.println("Browser closed");
        }
    }
}
