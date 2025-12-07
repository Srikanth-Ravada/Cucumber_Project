package utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class DriverSetUp {
    private static WebDriver driver=null;
    public static WebDriver driverCreation(String browser){
        switch(browser.toLowerCase()){
            case "chrome": driver=new ChromeDriver();
                break;
            case "edge": driver=new EdgeDriver();
                break;
            default:
                System.out.println("browser not supported");
        }
        return driver;
    }

    public static void quitDriver(){
        driver.quit();
    }
}
