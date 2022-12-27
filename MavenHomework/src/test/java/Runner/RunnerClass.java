package Runner;



import org.junit.runner.RunWith;

    @RunWith(Cucumber.class)
    @CucumberOptions(
        features = "src/test/resources/feature",
        glue = "com.automation",
        tags ="@Begaiym",
        plugin = {"html:html-report/report.html", "json:target/cucumber.json"}



)

public class RunnerClass {
}
