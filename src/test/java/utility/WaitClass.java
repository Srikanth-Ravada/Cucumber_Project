package utility;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitClass {
    public static WebElement elementClickable(WebDriver driver, WebElement ele){
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
        return wait.until(ExpectedConditions.elementToBeClickable(ele));
    }

    public static WebElement elementVisibility(WebDriver driver, WebElement ele){
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
        return wait.until(ExpectedConditions.visibilityOf(ele));
    }
    public static WebElement fieldEnabled(WebDriver driver, WebElement ele){
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
        return wait.until(ExpectedConditions.elementToBeClickable(ele));
    }


}
