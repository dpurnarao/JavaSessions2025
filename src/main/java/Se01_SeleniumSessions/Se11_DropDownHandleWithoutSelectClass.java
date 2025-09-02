package Se01_SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se11_DropDownHandleWithoutSelectClass {

	static WebDriver driver;

	public static void main(String[] args) {
		// get all the options using Select and without select
		//select a country : "India"
		
		 driver = new ChromeDriver();
		
		driver.get("https://www.orangehrm.com/en/30-day-free-trial");
		
		driver.findElement(By.id("CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll")).click();
		By country = By.xpath("//select[@id='Form_getForm_Country']/option");
		List<WebElement> countryList = driver.findElements(country);
		System.out.println("Countries list count : " + countryList.size());
		
		int i=0;
		for(WebElement e: countryList) {
			
			String text = e.getText();
			
			//System.out.println(i + " : " + text);
			
			if (text.equals("India")) {
				System.out.println("Country is : " + text);
				e.click();
				break;
			}
			
			//i++;
		}
		selectDropDownValue(country, "India");
	
	}
	
	//utility to select a value from the dropdown options list
	public static void selectDropDownValue(By locator, String value) {
		
		List<WebElement> countryOptionsList= driver.findElements(locator);
		
		int count = countryOptionsList.size();
		
		System.out.println("count =  " + count);
		
		for(WebElement e : countryOptionsList ) {
			
			String text = e.getText();
			
			System.out.println(text);
			
			if(text.equals(value)) {
				System.out.println("Country =  " + text);
				e.click();
				
				break;
			}
		}
		
		
		
		
	}

}
