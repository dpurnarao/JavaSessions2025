package Se01_SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class Se17_ActionsMethodChainingRegisterPage {
	
	public static WebDriver driver;

	public static void main(String[] args) {
		//Keys_TAB | Keys_SPACE | Keys_ENTER
		
		driver = new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		WebElement firstName = driver.findElement(By.id("input-firstname"));
		
		Actions act = new Actions(driver);
		
		act.sendKeys(firstName, "John")
		//Action action = act.sendKeys(firstName,"John");
		     .sendKeys(Keys.TAB)
		     .pause(1000)
		     .sendKeys("David")
		     .sendKeys(Keys.TAB)
		     .pause(1000)
		     .sendKeys("tab_test@gmail.com")
		     .sendKeys(Keys.TAB)
		     .pause(1000)
		     .sendKeys("5656565656")
		     .sendKeys(Keys.TAB)
		     .pause(1000)
		     .sendKeys("pwd@123")
		     .sendKeys(Keys.TAB)
		     .pause(1000)
		     .sendKeys("pwd@123")
		     .sendKeys(Keys.TAB)
		     .pause(1000)
		     .sendKeys(Keys.TAB)
		     .pause(1000)
		     .sendKeys(Keys.TAB)
		     .pause(1000)
		     .sendKeys(Keys.SPACE)
		     .pause(1000)
		     .sendKeys(Keys.TAB)
		     .pause(1000)
		     .sendKeys(Keys.ENTER)
		     .pause(1000)
		     .build().perform();
		
		// action.perform();
		     
		     
	}

}
