package hooks;


import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import utility.ConfigReader;
import utility.DriverSetUp;

import java.time.Duration;
import java.util.Properties;

public class Hooks {
    private static WebDriver driver;
    private static Properties prop;
    @Before
    public void setUpDriver(){
        prop=ConfigReader.initialize();
        driver= DriverSetUp.driverCreation(prop.getProperty("browser"));
        driver.get(prop.getProperty("url"));
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @After
    public void teardown(){
        DriverSetUp.quitDriver();
    }
    public static WebDriver getDriver(){
        return driver;
    }
}
