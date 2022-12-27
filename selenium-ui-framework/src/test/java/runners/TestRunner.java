package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features",
    glue = "stepdefs",
       // tags="@Wip",
        plugin = {"pretty","html:target/cucumber-regression-report.html"},
//dryRun = "true" will run all feature files
                dryRun = true)
public class TestRunner {

}
