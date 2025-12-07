package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utility.WaitClass;

public class RegisterPage extends BasePage{
    public RegisterPage(WebDriver driver){
        super(driver);
    }

    @FindBy(xpath ="//div[@class='page-title']/h1") WebElement registerTitle;
    @FindBy(id ="FirstName")
    WebElement fName;
    @FindBy(id ="LastName")
    WebElement lName;
    @FindBy(id ="Email")
    WebElement email;
    @FindBy(id="Password") WebElement password;
    @FindBy(id="ConfirmPassword") WebElement confirmPassword;
    @FindBy(id="register-button") WebElement registerBtn;

    @FindBy(xpath ="//div[@class='result']") WebElement result;
    @FindBy(xpath="//div[@class='fieldset']/preceding-sibling::div//li") WebElement existMessage;

    @FindBy(xpath="//span[contains(@id,'error')]") WebElement errorMessage;

    public String getRegisterTitle(){
        WebElement regMsg= WaitClass.elementVisibility(driver,registerTitle);
        return regMsg.getText();
    }
    public void sendingFname(String fn){
        fName.clear();
        fName.sendKeys(fn);
    }
    public void sendingLname(String ln){
        lName.clear();
        lName.sendKeys(ln);
    }
    public void sendingEmail(String em){
        email.clear();
        email.sendKeys(em);
    }
    public void sendingPassword(String pass){
        password.clear();
        password.sendKeys(pass);
    }
    public void sendingConfirmPassword(String c_pass){
        confirmPassword.clear();
        confirmPassword.sendKeys(c_pass);
    }
    public void clickRegisterBtn(){
        WebElement regBtn=WaitClass.elementClickable(driver,registerBtn);
        regBtn.click();
    }
    public String getRegisterResult(){
        WebElement regRes=WaitClass.elementVisibility(driver,result);
        return regRes.getText();
    }
    public String getExistingEmailMsg(){
        WebElement  existMsg=WaitClass.elementVisibility(driver,existMessage);
        return existMsg.getText();
    }

    public boolean requirementIsDisplayed(){
        WebElement errorMsg=WaitClass.elementVisibility(driver,errorMessage);
        return errorMsg.isDisplayed();
    }

}
