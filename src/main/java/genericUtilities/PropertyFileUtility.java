package genericUtilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyFileUtility {
	
	 public String getPropertyData(String key) throws IOException {
	        FileInputStream fis = new FileInputStream("C:\\Users\\DELL\\eclipse-workspace\\MakeMyTrip\\config.properties");
	        Properties prop = new Properties();
	        prop.load(fis);
	        return prop.getProperty(key);
	    }

}
