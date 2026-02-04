package testrunners;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/Appfeature",
        glue = {"stepdefinitions", "hooks"},
        plugin = {"pretty", "html:target/cucumber-reports.html"},
        monochrome = true
)
public class AmazonTest {
	// Optionally, you can close the browser here after all scenarios:
    // @AfterClass
    // public static void tearDown() {
    //     Hooks.closeBrowser();
    // }
}
