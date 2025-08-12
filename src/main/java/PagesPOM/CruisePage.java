package PagesPOM;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtilities.WebDriverUtility;

public class CruisePage {
	
	
	 private WebDriver driver;
	    private WebDriverUtility wdu;

	    @FindBy(xpath = "//span[contains(text(),'Cruise') or text()='Cruise']")
	    private WebElement cruiseTab;

	    @FindBy(xpath = "//input[@placeholder='Enter destination' or @placeholder='From']")
	    private WebElement destinationInput;

	    @FindBy(xpath = "//label[contains(.,'Departure Date') or @for='cruiseDeparture']")
	    private WebElement departLabel;

	    @FindBy(xpath = "//button[contains(.,'Search') or text()='Search']")
	    private WebElement searchBtn;

	    public CruisePage(WebDriver driver, WebDriverUtility wdu) {
	        this.driver = driver;
	        this.wdu = wdu;
	        PageFactory.initElements(driver, this);
	    }

	    private void pickDate(String date) {
	        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("E MMM d yyyy", Locale.ENGLISH);
	        String aria = date.formatted(fmt);
	        By locator = By.xpath("//div[@aria-label='" + aria + "']");
	        wdu.click(locator);
	    }

	    public void searchCruise(String destination, String date) {
	        wdu.clickElement(cruiseTab);
	        wdu.sendKeysElement(destinationInput, destination);
	        wdu.waitForSeconds(1);
	        wdu.click(By.xpath("//p[contains(text(),'" + destination + "')]"));
	        wdu.clickElement(departLabel);
	        pickDate(date);
	        wdu.clickElement(searchBtn);
	    }

}
