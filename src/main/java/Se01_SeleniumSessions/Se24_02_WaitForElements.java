package Se01_SeleniumSessions;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Se24_02_WaitForElements {
	
 static WebDriver driver;
 
	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		By footers = By.cssSelector("footer a");
		
		//By footers = By.xpath("//footer//a");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		/**visibilityOfAllElementsLocated method: for the WebElements
		 * An expectation for checking that all elements present on the web page that match the locatorare visible. 
		 * Visibility means that the elements are not only displayed but also have a heightand width that is greater than 0
		 */
		
		List<WebElement> footerList =  wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(footers));
		
		System.out.println(footerList.size());

	}
	
	//visibilityOfAllElementsLocatedBy
	public static List<WebElement> waitForElementsVisible(By locator, int timeOut) {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
	}
	
	//presenceOfAllElementsLocatedBy
	public static List<WebElement> waitForElementsPresence(By locator, int timeout) {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
	}

}
