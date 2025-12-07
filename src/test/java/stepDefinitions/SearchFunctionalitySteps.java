package stepDefinitions;

import hooks.Hooks;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import pageObject.HomePage;

public class SearchFunctionalitySteps {

    WebDriver driver= Hooks.getDriver();
    HomePage objHomePage=new HomePage(driver);

    @When("the user enters product in search bar {string}")
    public void the_user_enters_product_in_search_bar(String product) {
        objHomePage.enterProduct(product);
    }

    @When("the user clicks the search button")
    public void the_user_clicks_the_search_button() {
        objHomePage.clickSearchBtn();
    }

    @Then("the user will finds the product which he enters")
    public void the_user_will_finds_the_product_which_he_enters() {
        Assert.assertTrue(objHomePage.productDisplay());
    }

    @Then("the user will finds the {string}")
    public void the_user_will_finds_the_pop_up_which_contains(String message) {
        Assert.assertEquals(message,objHomePage.noResultDisplay());
    }
}
