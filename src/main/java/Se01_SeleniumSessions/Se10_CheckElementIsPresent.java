package Se01_SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se10_CheckElementIsPresent {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
    driver = new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		By logo = By.className("img-responsive");
		
		By rightPanelList = By.xpath("//div[@class='list-group']/a");
		
		By test = By.id("test"); // element not present
		
		By forgotPwd = By.linkText("Forgotten Password");
		
/*		int count = driver.findElements(logo).size();
		
		if(count == 1) {
			System.out.println("logo is present");
		}
		else {
			System.out.println("logo is not present");
		}   */

		boolean l = isElementPresent(logo);
		System.out.println(l);
		
		System.out.println(isElementPresent(logo, 1));
		
		System.out.println(isElementPresent(rightPanelList,13));
		
		System.out.println(isElementPresent(test,0)); // should be true
		
		System.out.println(isElementPresentMultipleTimes(forgotPwd));
	}
	
	public static boolean isElementPresentMultipleTimes(By locator) {
		
		if(getElementsCount(locator) >=1) {
			return true;
		}
		return false;
		
	}
	
	
	//check if the elementIsNotPresent
	public static boolean isElementNotPresent(By locator) {
		if(getElementsCount(locator) == 0) {
			
			return true;
		}
		return false;
	}
	
	
	//checks if the logo or icon(s) is present as expected
	public static boolean isElementPresent(By locator, int expectedElementCount) {
		if(getElementsCount(locator) == expectedElementCount) {
			return true;
		}
		return false;
	}
	
	//checks if the logo or icon is present
	public static boolean isElementPresent(By locator) {
		if(getElementsCount(locator) == 1) {
			return true;
		}
		return false;
	}
	
	
	//this method returns the count of the elements list
			public static  int getElementsCount(By locator) {
				return getElements(locator).size();
			}
			
			//return the webElements list
			public static List<WebElement> getElements(By locator) {
				return driver.findElements(locator);
			}

}
