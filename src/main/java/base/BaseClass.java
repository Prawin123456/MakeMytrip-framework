package base;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import PagesPOM.HomePage;
import genericUtilities.PropertyFileUtility;
import genericUtilities.WebDriverUtility;

public class BaseClass {
	
	
	
	 public WebDriver driver;
	    public PropertyFileUtility pUtil = new PropertyFileUtility();
	    public WebDriverUtility wUtil = new WebDriverUtility();
        public HomePage hp=new HomePage(driver);
	    @BeforeClass
	    public void setUp() throws IOException {
	        String url = pUtil.getPropertyData("url");
	        String browser = pUtil.getPropertyData("browser");

	        driver = new ChromeDriver();
	        wUtil.maximizeWindow(driver);
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.get(url);
	    }

	    @AfterClass
	    public void tearDown() {
	    //    driver.quit();
	    
	}

}
