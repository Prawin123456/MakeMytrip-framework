package PagesPOM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FlightsPage {
	
	 private WebDriver driver;

	    // ======== Locators ========
	    @FindBy(xpath = "//span[text()='From']")
	    private WebElement fromField;

	    @FindBy(xpath = "//input[@placeholder='From']")
	    private WebElement fromInput;

	    @FindBy(xpath = "//span[text()='To']")
	    private WebElement toField;

	    @FindBy(xpath = "//input[@placeholder='To']")
	    private WebElement toInput;

	    @FindBy(xpath = "//label[@for='departure']")
	    private WebElement departureDateField;

	    @FindBy(xpath = "//a[text()='Search']")
	    private WebElement searchButton;

	    // ======== Constructor ========
	    public FlightsPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    // ======== Actions ========
	    public void enterFromCity(String fromCity) {
	        clickElement(driver, fromField);
	        sendKeysElement(driver, fromInput, fromCity);
	        pressEnterKey(driver, fromInput);
	    }

	    private void pressEnterKey(WebDriver driver2, WebElement fromInput2) {
			// TODO Auto-generated method stub
			
		}

		private void sendKeysElement(WebDriver driver2, WebElement fromInput2, String fromCity) {
			// TODO Auto-generated method stub
			
		}

		private void clickElement(WebDriver driver2, WebElement fromField2) {
			// TODO Auto-generated method stub
			
		}

		public void enterToCity(String toCity) {
	        clickElement(driver, toField);
	        sendKeysElement(driver, toInput, toCity);
	        pressEnterKey(driver, toInput);
	    }

	    public void selectDepartureDate(String dateValue) {
	        // Example dateValue format: "Mon Sep 30 2025"
	        clickElement(driver, departureDateField);
	        WebElement dateElement = driver.findElement(By.xpath("//div[@aria-label='" + dateValue + "']"));
	        clickElement(driver, dateElement);
	    }

	    public void clickSearch() {
	        clickElement(driver, searchButton);
	    }

	    // ======== Business Logic ========
	    public void searchFlight(String fromCity, String toCity, String dateValue) {
	        enterFromCity(fromCity);
	        enterToCity(toCity);
	        selectDepartureDate(dateValue);
	        clickSearch();
	    }

		public void searchFlights(String from, String to, String date) {
			// TODO Auto-generated method stub
			
		}

}
