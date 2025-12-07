package runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features={"src/test/resources/features/registration.feature"},
        tags = "@Register",   //runs entire feature
        //tags="@Smoke and @Sanity",    //runs valid registration
        //tags="@Regression",    //runs invalid registration
        //tags="@Sanity",    //runs insufficient data registration
        glue={"stepDefinitions","hooks"}
        //plugin ={"pretty","html:reports/myreport.html"}
)
public class RegisterRunner {
}
