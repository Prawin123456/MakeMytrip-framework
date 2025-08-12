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

public class HotelsPage {
	
	
	private WebDriver driver;
    private WebDriverUtility wdu;

    @FindBy(xpath = "//span[contains(text(),'Hotels') or text()='Hotels']")
    private WebElement hotelsTab;

    @FindBy(xpath = "//input[@placeholder='Enter city/ Hotel/ Area/ Building']")
    private WebElement cityInput;

    @FindBy(xpath = "//label[@for='checkin']")
    private WebElement checkinLabel;

    @FindBy(xpath = "//label[@for='checkout']")
    private WebElement checkoutLabel;

    @FindBy(xpath = "//button[text()='Search' or contains(.,'Search')]")
    private WebElement searchButton;

    public HotelsPage(WebDriver driver, WebDriverUtility wdu) {
        this.driver = driver;
        this.wdu = wdu;
        PageFactory.initElements(driver, this);
    }

    private void clickSuggestion(String text) {
        By sug = By.xpath("//li//div//p[contains(text(),'" + text + "')]");
        wdu.click(sug);
    }

    private void selectDate(String checkIn) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("E MMM d yyyy", Locale.ENGLISH);
        String aria = checkIn.formatted(fmt);
        By locator = By.xpath("//div[@aria-label='" + aria + "']");
        wdu.click(locator);
    }

    public void openHotelsTab() {
        wdu.clickElement(hotelsTab);
    }

    public void setCity(String cityName) {
        wdu.clickElement(cityInput);
        wdu.sendKeysElement(cityInput, cityName);
        wdu.waitForSeconds(1);
        clickSuggestion(cityName);
    }

    public void setCheckIn(String checkIn) {
        wdu.clickElement(checkinLabel);
        selectDate(checkIn);
    }

    public void setCheckOut(String checkOut) {
        wdu.clickElement(checkoutLabel);
        selectDate(checkOut);
    }

    public void searchHotels(String city, String checkIn, String checkOut) {
        openHotelsTab();
        setCity(city);
        setCheckIn(checkIn);
        setCheckOut(checkOut);
        wdu.clickElement(searchButton);
    }
}
