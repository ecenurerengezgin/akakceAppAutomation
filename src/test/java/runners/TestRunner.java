package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = {"src/test/java/features"},
        glue = {"stepDefinitions","utils"},
        tags = "",
        plugin = {
                "summary","pretty", "html:Reports/CucumberReport/Reports.html"
        }

)

public class TestRunner extends AbstractTestNGCucumberTests {
}