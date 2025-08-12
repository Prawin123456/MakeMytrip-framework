package PagesPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TrainsPage {
	
	 WebDriver driver;

	    // Constructor
	    public TrainsPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    // Locators
	    @FindBy(xpath = "//label[@for='fromCity']")
	    private WebElement fromCityInput;

	    @FindBy(xpath = "//input[@placeholder='From']")
	    private WebElement fromCityTextbox;

	    @FindBy(xpath = "//label[@for='toCity']")
	    private WebElement toCityInput;

	    @FindBy(xpath = "//input[@placeholder='To']")
	    private WebElement toCityTextbox;

	    @FindBy(xpath = "//label[@for='travelDate']")
	    private WebElement travelDatePicker;

	    @FindBy(xpath = "//a[contains(text(),'Search')]")
	    private WebElement searchTrainsBtn;

	    // Actions
	    public void enterFromCity(String fromCity) {
	        clickElement(fromCityInput);
	        sendKeysElement(fromCityTextbox, fromCity);
	    }

	    private void sendKeysElement(WebElement fromCityTextbox2, String fromCity) {
			// TODO Auto-generated method stub
			
		}

		private void clickElement(WebElement fromCityInput2) {
			// TODO Auto-generated method stub
			
		}

		public void enterToCity(String toCity) {
	        clickElement(toCityInput);
	        sendKeysElement(toCityTextbox, toCity);
	    }

	    public void selectTravelDate(String date) {
	        clickElement(travelDatePicker);
	        // Add date selection logic here
	    }

	    public void clickSearchTrains() {
	        clickElement(searchTrainsBtn);
	    }

		public void searchTrains(String from, String to, String date) {
			// TODO Auto-generated method stub
			
		}

}
