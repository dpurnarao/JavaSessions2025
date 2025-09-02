package Se01_SeleniumSessions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Se23_02_ExplicitWait {
	
	/*there are two types of Explicit waits
	 * 1.WebDriverWait and 2.FluentWait
	 * 	 * 
	 * Exceptions if the element is not found:
	 * TimeoutException
	 * NoSuchElementException
	 */

	public static WebDriver driver;
	
	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		By email = By.id("input-email");
		By pwd = By.id("input-password");
		By login = By.xpath("//input[@value='Login']");
		
		//webDriverWait reference 	
	/*	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		WebElement email_element = wait.until(ExpectedConditions.presenceOfElementLocated(email));
		email_element.sendKeys("testemailId@gmail.com");
		
		driver.findElement(pwd).sendKeys("password@123");
		
		driver.findElement(login).click(); */
		
		waitForElementPresence(email, 10).sendKeys("emailgmailcom");
		
		//getElement(pwd).sendKeys("pwdTest@123");
	//	waitForElementPresence(pwd,10).sendKeys("pwdTest");
		
		getElement(login).click();
		
		waitForElementVisible(pwd,10).sendKeys("testpwd");
		

	}
	/** difference between "presenceOfElementLocated" and "visibilityOfElementLocated"
	 * 
	 * presenceOfElementLocated: An expectation for checking that an element is present on the DOM of a page. 
	 * This does notnecessarily mean that the element is visible.
	 * 
	 * visibilityOfElementLocated: An expectation for checking that an element is present on the DOM of a page and 
	 *  visible.Visibility means that the element is not only displayed but also has a height and width that isgreater than 0
	 * @param locator
	 * @param timeOut
	 * @return
	 */
	//utility for the WebDriverWait webElement
	public static WebElement waitForElementPresence(By locator, int timeOut) {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	}
	
	public static WebElement waitForElementVisible(By locator, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		
	}
	//WebElement without a webDriverWait
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
	
	

}
