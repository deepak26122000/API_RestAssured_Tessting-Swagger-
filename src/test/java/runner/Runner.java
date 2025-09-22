package runner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "/Users/softsuave/Desktop/API_Testing_Java/src/test/java/features",
        glue = {"stepdefinitions","hooks"},
        plugin = {"pretty",
                "html:target/cucumber-reports/index.html",
                "json:target/cucumber-reports/cucumber.json"},
        tags = "@create"

)
public class Runner extends AbstractTestNGCucumberTests {

}
