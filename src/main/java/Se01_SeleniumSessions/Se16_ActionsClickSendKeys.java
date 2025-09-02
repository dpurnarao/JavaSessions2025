package Se01_SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Se16_ActionsClickSendKeys {
	
	public static WebDriver driver;

	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		Actions act = new Actions(driver);
		
		//sendKeys with Actions class		
	//	act.sendKeys(driver.findElement(By.id("input-firstname")), "Naveen").perform();
		
		//click action with Actions class
		//act.click(driver.findElement(By.name("agree"))).perform();
		
		
		
		/**
		 * 1.Sendkeys action can be performed 3 ways:
		 * using Actions class, WebElement & JavaScrip executor
		 * 2.Click action can be performed using WebElement & Actions class and javaScript executor
		 *   
		 */
		By firstName = By.id("input-firstname");
		By clickChkBox = By.name("agree");
		
		doActionsSendKeys(firstName, "Naveen");
		doClickCheckBox(clickChkBox);
	
	}
	
	public static void  doActionsSendKeys(By locator, String value) {
		Actions act = new Actions(driver);
		act.sendKeys(getElement(locator), value).perform();
	}
	
	public static void doClickCheckBox(By locator) {
		Actions act = new Actions(driver);
		act.click(getElement(locator)).perform();
	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
		
	}

}
