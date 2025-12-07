package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utility.WaitClass;

public class LoginPage extends BasePage{


    public LoginPage(WebDriver driver){

        super(driver);
    }

    @FindBy(xpath ="//div[@class='page-title']/h1") WebElement loginTitle;
    @FindBy(css=".email") WebElement emailField;
    @FindBy(css="#Password") WebElement passwordField;
    @FindBy(xpath="//button[@class='button-1 login-button']") WebElement loginBtn;
    @FindBy(xpath="//a[@class='ico-account']") WebElement myAccountText;

    @FindBy(xpath="//form//li") WebElement invalidMsg;


    public String getLoginTitle(){
        WebElement loginTitled=WaitClass.elementVisibility(driver,loginTitle);
        return loginTitled.getText();
    }

    public void sendingEmailField(String em){
        WebElement emailData= WaitClass.fieldEnabled(driver,emailField);
        emailData.sendKeys(em);
    }
    public void sendingPassword(String pass){
        WebElement passwordData= WaitClass.fieldEnabled(driver,passwordField);
        passwordData.sendKeys(pass);
    }
    public void clickLoginBtn(){
        WebElement loginClick=WaitClass.elementClickable(driver,loginBtn);
        loginClick.click();
    }
    public String getMyAccountTxt(){
        WebElement accTxt=WaitClass.elementVisibility(driver,myAccountText);
        return accTxt.getText();
    }

    public boolean getInvalidMsg(){
        WebElement invalidLoginMsg=WaitClass.elementVisibility(driver,invalidMsg);
        return invalidLoginMsg.isDisplayed();
    }


}
