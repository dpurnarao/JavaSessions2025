package Se01_SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Se16_ActionsMoveToElement {
	//14/07/2025 --- Actions class for the mouse movements
	// user actions : mouse and keyboard actions
	//Actions class : default
	
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		
		driver.get("https://www.spicejet.com/");
		
	/*	By addons = By.xpath("//div[text()='Add-ons']");  // generic function is written
		
		By visaServices = By.xpath("//div[text()='Visa Services']");
		
		Actions actClass = new Actions(driver);
		
		actClass.moveToElement(driver.findElement(addons)).perform();
		
		Thread.sleep(1500);
		
		driver.findElement(visaServices).click();  */ 
		
		//parentChildMenu("Add-ons", "Visa Services" );
		
		// it can also be like below By parentMenu = By.xpath("//div[text()='Add-ons']"); 
		By parentMenu = By.xpath("//*[text()='Add-ons']");  // By locators approach
		By childMenu = By.xpath("//*[text()='Visa Services']");
		
		//parentChildMenu(parentMenu, childMenu );
		
		parentChildMenu("Add-ons", "Visa Services" );
		

}
	public static void parentChildMenu(By parentMenu, By childMenu) {
		
		Actions act = new Actions(driver);
		
		//act.moveToElement(getElement(By.xpath("//div[text()='"+parentMenu+"']"))).perform();
		
		act.moveToElement(getElement(parentMenu)).perform();
		getElement(childMenu).click();
		
	}
	
	public static void parentChildMenu(String parentMenu, String childMenu) {
		
		Actions act = new Actions(driver);
		act.moveToElement(getElement(By.xpath("//*[text()='"+parentMenu+"']"))).perform();
		
		getElement(By.xpath("//*[text()='"+childMenu+"']")).click();
		
		
	}
	
	public static WebElement getElement(By locator) {
		
		return driver.findElement(locator);
	}
	
}


