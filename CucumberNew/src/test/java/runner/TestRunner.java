package runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(

                features = "src//test//resources//features",
                glue = "cucumber.steps",
                tags = "@Smoke",
                plugin = {"html:html-report/report.html", "json:target/cucumber.json"},
                dryRun = true
)

public class TestRunner {
}
