package Se01_SeleniumSessions;

import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se07_ElementDisplayed {
	
	static WebDriver driver;

	public static void main(String[] args) {
		driver = new ChromeDriver();

		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		//Exception in thread "main" org.openqa.selenium.NoSuchElementException:when the locator is not found.the execution does not reach to isDisplayed()
		/*	boolean flag = driver.findElement(By.className("img-responsivea")).isDisplayed();
		
		System.out.println(flag);
		
		if(flag) {
			System.out.println("Image is available...");
		}
		else {
			System.out.println("image is not available...");
		} */

		By logo = By.className("img-responsive");
		
		//boolean flag = isElementDisplayed(logo);
		
	/*	if(isElementDisplayed(logo)) {
			System.out.println("logo is present");
		}
		else {
			System.out.println("Logo is not present");
		}
		
		//System.out.println(flag); */
		
		ElementUtil eleUtil = new ElementUtil(driver);
		
		eleUtil.isElementDisplayed(logo);
	}
	
	public static boolean isElementDisplayed(By locator) {
		
		try {
			
			return getElement(locator).isDisplayed();			
			    
			
		}catch (NoSuchElementException e) {
			//e.printStackTrace();
			
			System.out.println("Element is not displayed : " + locator);
			
			return false;
		}
		
	}
	
	public static WebElement getElement(By locator) {
		
		return driver.findElement(locator);
	}
	

}
