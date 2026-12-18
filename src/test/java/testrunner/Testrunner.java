
package testrunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/resources/feature",glue = "step",monochrome = true,plugin = {"pretty","html:target/HexaClothesReport.html"})
public class Testrunner {
}
