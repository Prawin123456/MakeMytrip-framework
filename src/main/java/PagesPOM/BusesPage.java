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

public class BusesPage {
	
	 private WebDriver driver;
	    public WebDriverUtility wdu;

	    @FindBy(xpath = "//span[text()='Buses' or contains(.,'Buses')]")
	    private WebElement busesTab;

	    @FindBy(xpath = "//input[@placeholder='From']")
	    private WebElement fromInput;

	    @FindBy(xpath = "//input[@placeholder='To']")
	    private WebElement toInput;

	    @FindBy(xpath = "//label[contains(.,'Date') or @for='onward']")
	    private WebElement dateLabel;

	    @FindBy(xpath = "//button[contains(.,'Search') or text()='Search']")
	    private WebElement searchBtn;

	    public BusesPage(WebDriver driver) {
	        this.driver = driver;
	        this.wdu = wdu;
	        PageFactory.initElements(driver, this);
	    }

	    private void chooseSuggestion(String city) {
	        By sug = By.xpath("//p[contains(text(),'" + city + "')]");
	       wdu.click(sug);
	    }

	    private void pickDate(LocalDate date) {
	        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("E MMM d yyyy", Locale.ENGLISH);
	        String aria = date.format(fmt);
	        By locator = By.xpath("//div[@aria-label='" + aria + "']");
	        wdu.click(locator);
	    }

	    public void searchBus(String from, String to, LocalDate date) {
	        wdu.clickElement(busesTab);
	        wdu.sendKeysElement(fromInput, from);
	        wdu.waitForSeconds(1);
	        chooseSuggestion(from);
	        wdu.sendKeysElement(toInput, to);
	        wdu.waitForSeconds(1);
	        chooseSuggestion(to);
	        wdu.clickElement(dateLabel);
	        pickDate(date);
	        wdu.clickElement(searchBtn);
	    }

		public void searchBuses(String from, String to, String date) {
			// TODO Auto-generated method stub
			
		}

}
