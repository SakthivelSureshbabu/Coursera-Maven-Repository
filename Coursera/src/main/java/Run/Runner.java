package Run;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "FeatureFiles/Coursera.feature", glue = "StepDefinition", dryRun = false  )
public class Runner extends AbstractTestNGCucumberTests {

}
