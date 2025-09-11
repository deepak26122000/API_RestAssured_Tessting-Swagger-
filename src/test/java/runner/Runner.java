package runner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "/Users/softsuave/Desktop/API_Testing_Java/src/test/java/features/PostObject.feature",
        glue = {"stepdefinitions"},
        plugin = {"pretty",
                "html:target/cucumber-reports/index.html",
                "json:target/cucumber-reports/cucumber.json"},
        tags = "@test"

)
public class Runner extends AbstractTestNGCucumberTests {

}
