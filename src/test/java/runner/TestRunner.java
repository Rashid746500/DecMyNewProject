package runner;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/resources/featureFile",
        plugin={"pretty","html:target/TestReport/test.html","json:target/TestReport/test.json"},
        glue={"stepDefinitions","base"}, tags="@Regg")

public class TestRunner {
}
