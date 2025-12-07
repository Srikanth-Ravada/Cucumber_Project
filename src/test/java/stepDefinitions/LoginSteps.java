package stepDefinitions;

import hooks.Hooks;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.core.Serenity;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import pageObject.HomePage;
import pageObject.LoginPage;

import java.util.Map;

public class LoginSteps {



//    WebDriver driver= Hooks.getDriver();
//    HomePage objHomePage=new HomePage(driver);
//    LoginPage objLoginPage=new LoginPage(driver);

    WebDriver driver;
    HomePage objHomePage;
    LoginPage objLoginPage;
    public LoginSteps(){

    }
    @Given("the user directed to the login page contains {string}")
    public void the_user_directed_to_the_login_page_contains(String sign) {
        driver=Hooks.getDriver();
        objHomePage=new HomePage(driver);
        objLoginPage=new LoginPage(driver);

        objHomePage.clickLoginBtn();
        Assert.assertEquals(sign,objLoginPage.getLoginTitle());

    }
    @When("the user enters valid login credentials")
    public void the_user_enters_valid_login_credentials(DataTable dataTable) {

        Map<String, String> credentials = dataTable.asMap(String.class, String.class);

        String email = credentials.get("email");
        String password = credentials.get("password");

        objLoginPage.sendingEmailField(email);
        objLoginPage.sendingPassword(password);
    }
    @When("the user clicks the login button")
    public void the_user_clicks_the_login_button() {
        objLoginPage.clickLoginBtn();
    }
    @Then("the system directed to his account contains {string} link")
    public void the_system_directed_to_his_account_contains_link(String txt) {
        Serenity.takeScreenshot();
        Assert.assertEquals(txt,objLoginPage.getMyAccountTxt());
    }

    @When("the user enters invalid login credentials {string} {string}")
    public void the_user_enters_invalid_login_credentials(String email, String pass) {
        objLoginPage.sendingEmailField(email);
        objLoginPage.sendingPassword(pass);
    }
    @Then("the system displays message No customer account found message")
    public void the_system_displays_message() {
        Assert.assertTrue(objLoginPage.getInvalidMsg());
        Serenity.takeScreenshot();
    }

}

