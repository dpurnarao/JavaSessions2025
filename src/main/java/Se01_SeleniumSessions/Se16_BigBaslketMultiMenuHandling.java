package Se01_SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Se16_BigBaslketMultiMenuHandling {
	
	// Multi menu traversing using Actions class
	
	public static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();
		
		driver.get("https://www.bigbasket.com/");
		
		By level1Menu = By.xpath("(//*[text()='Shop by'])[2]");
		
		By level2Menu = By.linkText("Beverages");
		By level3Menu = By.linkText("Tea");
		By level4Menu = By.linkText("Tea Bags");
		
		parentChildMenu(level1Menu, level2Menu, level3Menu, level4Menu);
		
	}
	
	public static void parentChildMenu(By level1Menu, By level2Menu, By level3Menu, By level4Menu ) throws InterruptedException {
		
		getElement(level1Menu).click();
		
		Thread.sleep(1000);
		
		Actions act = new Actions(driver);
		
		act.moveToElement(getElement(level2Menu)).perform();
		
		Thread.sleep(1000);
		
		act.moveToElement(getElement(level3Menu)).perform();
		
		Thread.sleep(1000);
		
		getElement(level4Menu).click();
		
		
		
	}
	
	public static WebElement getElement(By locator) {
		
		return driver.findElement(locator);
		
	}

}
