package PagesPOM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtilities.WebDriverUtility;

public class CabsPage {
	
	
	 private WebDriver driver;
	    private WebDriverUtility wdu;

	    @FindBy(xpath = "//span[contains(text(),'Cabs') or text()='Cabs']")
	    private WebElement cabsTab;

	    @FindBy(xpath = "//input[@placeholder='Pickup location' or @placeholder='From']")
	    private WebElement pickupInput;

	    @FindBy(xpath = "//input[@placeholder='Drop location' or @placeholder='To']")
	    private WebElement dropInput;

	    @FindBy(xpath = "//button[contains(.,'Search') or text()='Search']")
	    private WebElement searchBtn;

	    public CabsPage(WebDriver driver, WebDriverUtility wdu) {
	        this.driver = driver;
	        this.wdu = wdu;
	        PageFactory.initElements(driver, this);
	    }

	    private void selectSuggestion(String place) {
	        By sug = By.xpath("//p[contains(text(),'" + place + "')]");
	        wdu.click(sug);
	    }

	    public void searchCab(String pickup, String drop) {
	        wdu.clickElement(cabsTab);
	        wdu.sendKeysElement(pickupInput, pickup);
	        wdu.waitForSeconds(1);
	        selectSuggestion(pickup);
	        wdu.sendKeysElement(dropInput, drop);
	        wdu.waitForSeconds(1);
	        selectSuggestion(drop);
	        wdu.clickElement(searchBtn);
	    }

		public void searchCabs(String from, String to, String date) {
			// TODO Auto-generated method stub
			
		}

}
