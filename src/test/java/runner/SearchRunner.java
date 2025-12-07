package runner;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features={"src/test/resources/features/searchFunctionality.feature"},
        tags = "@SearchFunctionality",   //entire feature
        //tags="@Regression",  //runs only invalid login scenario
        //tags="@Smoke and not @Regression",  //runs valid login
        glue={"stepDefinitions","hooks"}
        //plugin ={"pretty","html:reports/myreport.html"}
)
public class SearchRunner {
}
