package Se01_SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se06_LocatorsConcept {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
		 driver = new ChromeDriver(); 
		 
		 driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		/* there are 8 locators in selenium:
		 * 1. id: is an attribute : uniquie
		 * 2. name: is an attribute, can be duplicate
		 * 3.className: is an attribute, can be duplicate 
		 * 4.xpath : is not an attribute | it is and expression to traverse and search an webElement in DOM |
		 *    |address of the webElement in DOM |
		 *  5.cssSelector : is not an attribute. Cascaded Style Sheet | backwards traversing is not possible | 
		 *  
		 *  6.linkText : only for links | html tag = <a> [anchor tag] | 
		 *  7.partialLinkText: only for links
		 *  8 tagName : html tag of an element	 *  
		 * 
		 */
		
		//*[@id="column-right"]/div/a[1]  XPATH
				//#column-right > div > a:nth-child(1) CSS selector
				// #input-email CSS selector

		//*[@id="column-right"]/div/a[3]
		//*[@id="content"]/div/div[2]/div/form/div[2]/a
		
		// #content > div > div:nth-child(2) > div > form > div:nth-child(2) > a
		// #column-right > div > a:nth-child(3)
		
		String header = driver.findElement(By.tagName("h2")).getText();
		System.out.println(header);
		
		
		
	}

}
