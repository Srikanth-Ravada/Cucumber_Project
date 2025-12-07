package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utility.WaitClass;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver){
        super(driver);
    }

    @FindBy(linkText="Register")
    WebElement registerBtn;

    @FindBy(xpath="//a[@class='ico-login']") WebElement loginBtn;

    @FindBy(xpath = "//input[@type='text' and @id='small-searchterms']") WebElement searchBar;
    @FindBy(xpath = "//button[@type='submit']") WebElement searchBtn;
    @FindBy(xpath = "//h2[@class='product-title']/a") WebElement productDetails;
    @FindBy(xpath = "//div[@class='products-wrapper']/div") WebElement noResult;

    public void clickRegisterBtn(){
        registerBtn.click();
    }

    public void clickLoginBtn(){
        loginBtn.click();
    }

    public void enterProduct(String product){
        searchBar.sendKeys(product);
    }

    public void clickSearchBtn(){
        searchBar.click();
    }

    public boolean productDisplay(){
        WebElement productVisibility=WaitClass.elementVisibility(driver,productDetails);
        return productVisibility.isDisplayed();
    }

    public String noResultDisplay(){
        WebElement emptyResult=WaitClass.elementVisibility(driver,noResult);
        return emptyResult.getText();
    }



}
