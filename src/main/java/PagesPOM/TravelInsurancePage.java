package PagesPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtilities.WebDriverUtility;

public class TravelInsurancePage {

	
	 private WebDriver driver;
	    private WebDriverUtility wdu;

	    @FindBy(xpath = "//span[contains(text(),'Travel Insurance') or text()='Travel Insurance']")
	    private WebElement insuranceTab;

	    @FindBy(xpath = "//input[@id='tripStart' or @placeholder='Trip start date']")
	    private WebElement startDateInput;

	    @FindBy(xpath = "//input[@id='tripEnd' or @placeholder='Trip end date']")
	    private WebElement endDateInput;

	    @FindBy(xpath = "//button[contains(.,'Get Quote') or text()='Get Quote']")
	    private WebElement getQuoteBtn;

	    public TravelInsurancePage(WebDriver driver, WebDriverUtility wdu) {
	        this.driver = driver;
	        this.wdu = wdu;
	        PageFactory.initElements(driver, this);
	    }

	    public void openInsuranceTab() {
	        wdu.clickElement(insuranceTab);
	    }

	    public void setTripDates(String start, String end) {
	        wdu.sendKeysElement(startDateInput, start);
	        wdu.sendKeysElement(endDateInput, end);
	    }

	    public void getQuote() {
	        wdu.clickElement(getQuoteBtn);
	    }

	    public void startQuote(String start, String end) {
	        openInsuranceTab();
	        setTripDates(start, end);
	        getQuote();
	    }

		public void applyForTravelInsurance(String destination, String startDate, String endDate) {
			// TODO Auto-generated method stub
			
		}
}
