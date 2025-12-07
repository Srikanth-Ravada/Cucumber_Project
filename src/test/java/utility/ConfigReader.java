package utility;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties prop;
    public static Properties initialize(){
        prop=new Properties();
        try{
            FileInputStream fi=new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/cofig.properties");
            prop.load(fi);
        }
        catch(Exception e){
            System.out.println(e);
        }
        return prop;
    }
}
