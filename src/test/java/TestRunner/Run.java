package TestRunner;

//import io.cucumber.junit.CucumberOptions;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;

@CucumberOptions(
        features = "/src/test/Features/LoginFeature.feature",
        glue = "StepDefinition",
        dryRun = false,
        monochrome = true,
        tags = "@Sanity",
        plugin = {
                "pretty",
                "html:target/cucumber-reports/reports_html.html"
        }
)

public class Run extends AbstractTestNGCucumberTests {

}