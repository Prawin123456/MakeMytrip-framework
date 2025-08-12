package genericUtilities;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {

    /**
     * Maximize the browser window
     */
    public void maximizeWindow(WebDriver driver) {
        driver.manage().window().maximize();
    }

    /**
     * Minimize the browser window
     */
    public void minimizeWindow(WebDriver driver) {
        driver.manage().window().minimize();
    }

    /**
     * Wait for page to load using Implicit Wait
     */
    public void waitForPageLoad(WebDriver driver, int seconds) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
    }

    /**
     * Wait until an element is visible (Explicit Wait)
     */
    public WebElement waitUntilVisible(WebDriver driver, WebElement element, int seconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    /**
     * Wait until an element is clickable
     */
    public WebElement waitUntilClickable(WebDriver driver, WebElement element, int seconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    /**
     * Select dropdown by visible text
     */
    public void selectByVisibleText(WebElement element, String text) {
        Select sel = new Select(element);
        sel.selectByVisibleText(text);
    }

    /**
     * Select dropdown by index
     */
    public void selectByIndex(WebElement element, int index) {
        Select sel = new Select(element);
        sel.selectByIndex(index);
    }

    /**
     * Select dropdown by value
     */
    public void selectByValue(WebElement element, String value) {
        Select sel = new Select(element);
        sel.selectByValue(value);
    }

    /**
     * Mouse hover action
     */
    public void mouseHover(WebDriver driver, WebElement element) {
        Actions act = new Actions(driver);
        act.moveToElement(element).perform();
    }

    /**
     * Right-click on element
     */
    public void rightClick(WebDriver driver, WebElement element) {
        Actions act = new Actions(driver);
        act.contextClick(element).perform();
    }

    /**
     * Double click on element
     */
    public void doubleClick(WebDriver driver, WebElement element) {
        Actions act = new Actions(driver);
        act.doubleClick(element).perform();
    }

    /**
     * Scroll to element using JavaScript
     */
    public void scrollToElement(WebDriver driver, WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    /**
     * Scroll by pixels using JavaScript
     */
    public void scrollByPixels(WebDriver driver, int x, int y) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(" + x + "," + y + ")");
    }

    /**
     * Switch to frame by index
     */
    public void switchToFrame(WebDriver driver, int index) {
        driver.switchTo().frame(index);
    }

    /**
     * Switch to frame by element
     */
    public void switchToFrame(WebDriver driver, WebElement frameElement) {
        driver.switchTo().frame(frameElement);
    }

    /**
     * Switch to frame by name or ID
     */
    public void switchToFrame(WebDriver driver, String nameOrId) {
        driver.switchTo().frame(nameOrId);
    }

    /**
     * Switch back to default content
     */
    public void switchToDefaultContent(WebDriver driver) {
        driver.switchTo().defaultContent();
    }

    /**
     * Accept alert
     */
    public void acceptAlert(WebDriver driver) {
        driver.switchTo().alert().accept();
    }

    /**
     * Dismiss alert
     */
    public void dismissAlert(WebDriver driver) {
        driver.switchTo().alert().dismiss();
    }

    /**
     * Get alert text
     */
    public String getAlertText(WebDriver driver) {
        return driver.switchTo().alert().getText();
    }

    /**
     * Switch to window by title
     */
    public void switchToWindow(WebDriver driver, String partialTitle) {
        Set<String> allWindows = driver.getWindowHandles();
        for (String win : allWindows) {
            driver.switchTo().window(win);
            if (driver.getTitle().contains(partialTitle)) {
                break;
            }
        }
    }

    /**
     * Capture screenshot
     */
    public byte[] takeScreenshot(WebDriver driver) {
        TakesScreenshot ts = (TakesScreenshot) driver;
        return ts.getScreenshotAs(OutputType.BYTES);
    }

    /**
     * Press Enter key
     */
    public void pressEnter(WebDriver driver) {
        Actions act = new Actions(driver);
        act.sendKeys(Keys.ENTER).perform();
    }

    /**
     * Find multiple elements
     */
    public List<WebElement> findElements(WebDriver driver, By locator) {
        return driver.findElements(locator);
    }

	public void click(By sug) {
		// TODO Auto-generated method stub
		
	}

	public void clickElement(WebElement busesTab) {
		// TODO Auto-generated method stub
		
	}

	public void sendKeysElement(WebElement fromInput, String from) {
		// TODO Auto-generated method stub
		
	}

	public void waitForSeconds(int i) {
		// TODO Auto-generated method stub
		
	}
}
