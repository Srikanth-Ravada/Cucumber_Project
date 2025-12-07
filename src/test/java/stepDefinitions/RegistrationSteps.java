package stepDefinitions;

import hooks.Hooks;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import pageObject.HomePage;
import pageObject.RegisterPage;

import java.util.List;
import java.util.Map;

public class RegistrationSteps {

    WebDriver driver= Hooks.getDriver();
    HomePage objHomePage=new HomePage(driver);
    RegisterPage objRegister=new RegisterPage(driver);

    @Given("the user directed to the NopCommerce Website page")
    public void the_user_directed_to_the_nop_commerce_website_page() {
        Assert.assertEquals("nopCommerce demo store. Home page title",driver.getTitle());
    }
    @Given("the user directed to the Register page contains {string}")
    public void the_user_directed_to_the_register_page(String reg) {
        objHomePage.clickRegisterBtn();
        Assert.assertEquals(reg,objRegister.getRegisterTitle());
    }
    @When("the user enters the valid data in compulsory fields {string},{string},{string},{string},{string}")
    public void the_user_enters_the_valid_data_in_compulsory_fields(String fname, String lname, String mail, String password, String conirm_password) {
        objRegister.sendingFname(fname);
        objRegister.sendingLname(lname);
        objRegister.sendingEmail(mail);
        objRegister.sendingPassword(password);
        objRegister.sendingConfirmPassword(conirm_password);
    }
    @When("the user clicks the Register button")
    public void the_user_clicks_the_register_button() {
        objRegister.clickRegisterBtn();
    }
    @Then("the system display successful registration message {string}")
    public void the_system_display_successful_registration(String success_msg) {
        Assert.assertEquals(success_msg,objRegister.getRegisterResult());
    }


    @When("the user enters the already registered email with change of other fields")
    public void the_user_enters_the_already_registered_email_with_change_of_other_fields(DataTable dataTable) {
        List<Map<String, String>> rows=dataTable.asMaps(String.class,String.class);
        for(Map<String,String> row:rows){
            driver.navigate().refresh();
            String fiName=row.get("fname");
            String laName=row.get("lname");
            String mail=row.get("email");
            String emailPassword=row.get("password");
            String confPassword=row.get("confirmPassword");


            objRegister.sendingFname(fiName);
            objRegister.sendingLname(laName);
            objRegister.sendingEmail(mail);
            objRegister.sendingPassword(emailPassword);
            objRegister.sendingConfirmPassword(confPassword);
            objRegister.clickRegisterBtn();

        }
    }
    @Then("the system displays the message {string}")
    public void the_system_displays_the_message(String existMsg) {
        Assert.assertEquals(existMsg,objRegister.getExistingEmailMsg());
    }

    @When("the user enters insufficient data {string} {string} {string} {string} {string}")
    public void the_user_enters_insufficient_data(String fname, String lname, String mail, String password, String conirm_password) {
        objRegister.sendingFname(fname);
        objRegister.sendingLname(lname);
        objRegister.sendingEmail(mail);
        objRegister.sendingPassword(password);
        objRegister.sendingConfirmPassword(conirm_password);
    }
    @Then("the system displays the requirment fields")
    public void the_system_displays_the_requirment_fields() {
        Assert.assertTrue(objRegister.requirementIsDisplayed());
    }

}
