package Runner;

import io.cucumber.testng.CucumberOptions;
import listners.CustomAbstractTestNGCucumberTests;

@CucumberOptions(
        features = {"src/test/java/Feature"},
        glue = {"StepDefinitions"},
        plugin = {"pretty", "json:cucumberFiles/Report.json", "html:target/cucumber-results.html", "summary",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},
        tags = "@Smoke1",
        monochrome = true
)
public class singleCaseRunner extends CustomAbstractTestNGCucumberTests {
}