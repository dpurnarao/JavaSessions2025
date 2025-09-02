package Se01_SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se06_ElementClick {
	static WebDriver driver;
	
	

	public static void main(String[] args) {
		
		 driver = new ChromeDriver(); // as Webdriver variable is static can be accessed directly	 
		
		
		driver.get(("https://naveenautomationlabs.com/opencart/index.php?route=account/login"));
		
	/*	driver.findElement(By.linkText("Login")).click(); // plain script ... develop a utility
		driver.findElement(By.linkText("Register")).click();
		driver.findElement(By.name("agree")).click();  */
		
		By loginLink = By.linkText("Login");
		By registerLink = By.linkText("Register");
		By nameCheckBox = By.name("agree");	
		
		doClick(loginLink);
		doClick(registerLink);
		doClick(nameCheckBox);
		
		

	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
	
	public static void doClick(By locator) {
		getElement(locator).click();
	}

}
