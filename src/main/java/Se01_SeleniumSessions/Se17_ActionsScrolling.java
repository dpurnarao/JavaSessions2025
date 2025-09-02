package Se01_SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Se17_ActionsScrolling {
	
	public static WebDriver driver;
	

	public static void main(String[] args) throws InterruptedException {
		// sendKeys with scrolling features
		// enum(enumeration) : enum is a special class that represents a group of constants
		/**
		 * enum example:
		 * 
		 * enum Level{
		 *          LOW,   (constants should be in capital letters
		 *          MEDIUM,
		 *          HIGH
		 *          }
		 *          
		 *     Level myVar = Level.LOW;(accessing enum constant with the dot syntax)     
		 *          
		 */
		
		driver = new ChromeDriver();
		//driver.get("https://www.freshworks.com/");
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		Actions act = new Actions(driver);
		
		//partial scrolling commands
	/*	act.sendKeys(Keys.PAGE_DOWN).perform(); // page scrolled down
		Thread.sleep(2000);
		act.sendKeys(Keys.PAGE_UP).perform(); // page scrolled up
		
		act.sendKeys(Keys.COMMAND).sendKeys(Keys.END).perform(); // scrolls to end of the page
		act.sendKeys(Keys.COMMAND).sendKeys(Keys.HOME); // scrolls up to the completely
		
		*/
		
		//scroll to element
		act.scrollToElement(driver.findElement(By.linkText("OpenCart")))
		    .pause(200)
		      .click(driver.findElement(By.linkText("OpenCart"))).perform();
		
		
		

	}

}
