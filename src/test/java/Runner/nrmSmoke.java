package Runner;


import io.cucumber.testng.CucumberOptions;
import listners.CustomAbstractTestNGCucumberTests;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = {"src/test/java/Feature"},
        glue = {"StepDefinitions"},
        plugin = {"pretty", "json:cucumberFiles/Report.json", "html:target/cucumber-results.html", "summary",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},
        tags = "@Smoketest",
        monochrome = true
)
public class nrmSmoke extends CustomAbstractTestNGCucumberTests {
    @DataProvider(parallel = true)
    @Override
    public Object[][] scenarios() {
        return super.scenarios();
    }
}