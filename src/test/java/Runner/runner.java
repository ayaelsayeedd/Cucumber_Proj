package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        //features = "src/main/resources/HomePagePagination.feature",
        //Hooks package name , Steps package's name
        features = "src/main/resources/",
        glue = {"StepsOfDefinition","Hooks"}
)
public class runner extends AbstractTestNGCucumberTests {

}
