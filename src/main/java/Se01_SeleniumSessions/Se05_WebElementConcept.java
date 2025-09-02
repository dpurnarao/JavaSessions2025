package Se01_SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se05_WebElementConcept {
	
	static WebDriver driver;  // static WebDriver variable... can be accessed with variable without creating an object

	public static void main(String[] args) {
		
		//https://naveenautomationlabs.com/opencart/index.php?route=account/login
		
		
		driver = new ChromeDriver(); // main() method is static so it can access the static variable WebDriver without an object
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		// create a WebElement | perform action[click, sendKeys, getText, isDisplayed]
		//1.approach
		// driver.findElement(By.id("input-email")).sendKeys("test@gmail.com");
		// driver.findElement(By.id("input-password")).sendKeys("password");
		
		////*[@id='input-email']
		//2 approach
	/* 	WebElement emailId = driver.findElement(By.id("input-email")); // findElement returns WebElement
		WebElement password = driver.findElement(By.id("input-password"));
		
		emailId.sendKeys("test@gmail.com");
		password.sendKeys("password"); */
		
		//3rd approach --- By locator approach
	/*	By emialID = By.id("input-email");
		By password = By.id("input-password");
		
		WebElement email_element = driver.findElement(emialID);
		WebElement pwd_element = driver.findElement(password);
		
		email_element.sendKeys("test@gmail.com");
		pwd_element.sendKeys("password"); */
		
		//4.By locator approach + generic method for WebElement
	/*	By emailId =By.id("input-email");
		By password = By.id("input-password");
		
		getElement(emailId).sendKeys("test@gmail.com");
		getElement(password).sendKeys("password"); */
		
		//5.By locator approach + generic method for WebElement + generic method for Action on webElement
		/*	By emailId = By.id("input-email");
		    By password = By.id("input-password");
		
		doSendKeys(emailId, "test@gmail.com");
		doSendKeys(password, "password"); */
		
		//6.By locator approach + generic method for WebElement and action in ElementUtil class
		    By emailId = By.id("input-email");
	        By password = By.id("input-password");
	        
	        ElementUtil elUtil = new ElementUtil(driver);
	        
	        elUtil.doSendKeys(emailId, "test@gmail.com");
	        elUtil.doSendKeys(password, "password");    
	        		
	}
	
	public static void doSendKeys(By locator, String value) { // static will create 1 copy in CMA.situation lock in situation with static
		getElement(locator).sendKeys(value);
	}
	
	public static WebElement getElement(By locator) {
		
		return driver.findElement(locator);
	}

}
