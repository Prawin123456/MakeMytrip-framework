package PagesPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtilities.WebDriverUtility;

public class VisaPage {
	
	
	
	 private WebDriver driver;
	    private WebDriverUtility wdu;

	    @FindBy(xpath = "//span[contains(text(),'Visa') or text()='Visa']")
	    private WebElement visaTab;

	    @FindBy(xpath = "//select[@id='visaCountry' or @name='country']")
	    private WebElement countryDropdown;

	    @FindBy(xpath = "//button[contains(.,'Apply') or contains(.,'Search') or text()='Proceed']")
	    private WebElement proceedBtn;

	    public VisaPage(WebDriver driver, WebDriverUtility wdu) {
	        this.driver = driver;
	        this.wdu = wdu;
	        PageFactory.initElements(driver, this);
	    }

	    public void openVisa() {
	        wdu.clickElement(visaTab);
	    }

	    public void selectCountryByVisibleText(String country) {
	        wdu.selectByVisibleText(countryDropdown, country);
	    }

	    public void proceed() {
	        wdu.clickElement(proceedBtn);
	    }

	    public void startVisaFlow(String country) {
	        openVisa();
	        selectCountryByVisibleText(country);
	        proceed();
	    }

		public void applyForVisa(String country) {
			// TODO Auto-generated method stub
			
		}

}
