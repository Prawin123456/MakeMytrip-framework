package PagesPOM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import genericUtilities.WebDriverUtility;

public class HomePage {
	
	private WebDriver driver;

	public HomePage(WebDriver driver) {
        this.driver = driver;
        WebDriverUtility wUtil = new WebDriverUtility();
        PageFactory.initElements(driver, this);
    }

    // ===== Methods =====

    /**
     * Handles all the popups on home page
     * @param notificationPopup 
     */
    public void handlePopups(By notificationPopup) {
        try {
            WebElement loginPopupCloseBtn = null;
			if (loginPopupCloseBtn.isDisplayed()) {
                loginPopupCloseBtn.click();
                System.out.println("Login popup closed.");
            }
        } catch (Exception e) {
            System.out.println("No login popup found.");
        }

        try {
            WebElement notifPopup = driver.findElement(notificationPopup);
            if (notifPopup.isDisplayed()) {
                notifPopup.click();
                System.out.println("Notification popup closed.");
            }
        } catch (Exception e) {
            System.out.println("No notification popup found.");
        }

        try {
            WebElement languagePopupCloseBtn = null;
			if (languagePopupCloseBtn.isDisplayed()) {
                languagePopupCloseBtn.click();
                System.out.println("Language popup closed.");
            }
        } catch (Exception e) {
            System.out.println("No language popup found.");
        }
    }


}
