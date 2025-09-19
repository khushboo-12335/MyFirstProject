package runners;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		tags = "@InvalidCredentials",
        features = "src/test/resources/features",
        glue = "stepDefinitions",
        plugin = { "pretty", // For console output
                "html:target/cucumber-reports/cucumber.html", // Basic HTML report
                "json:target/cucumber-reports/cucumber.json" // For external reporting tools
               
		}
    )
public class TestRunner extends AbstractTestNGCucumberTests{

}