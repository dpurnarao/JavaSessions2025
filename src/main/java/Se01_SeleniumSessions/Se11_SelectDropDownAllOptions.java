package Se01_SeleniumSessions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Se11_SelectDropDownAllOptions {
	
	//get text from the drop down list

	static WebDriver driver;

	public static void main(String[] args) {
		// select drop down
		
		 driver = new ChromeDriver();
		
		driver.get("https://www.orangehrm.com/en/30-day-free-trial");
		
		driver.findElement(By.id("CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll")).click();
		
		By country =  By.id("Form_getForm_Country");
		
	/*	WebElement countryElement = driver.findElement(country);
		
		Select select = new Select(countryElement);
		
		List<WebElement> optionsList = select.getOptions();
		int count = optionsList.size();
		
		System.out.println("List count : " + count);
		
		int i=1;
		String value = null;
		for(WebElement e: optionsList) {
			
			//String text = e.getText();
						
			//System.out.println(i + " : " + text);
			
			String attribText = e.getAttribute("value"); // here the "value" is the attribute property in DOM html
			
			//System.out.println(i + " : " + attribText); // prints the attribute value
			
			i++;
		} */
		
		// getDropDownOptionsTextList(country); prints the list options from the drop down 
		
		// test 1: verify if the India contained in the dropdown list
		   if(getDropDownOptionsTextList(country).contains("India")){
			   System.out.println("PASS");
			   
		   }
		   
		// test 2: verifying multiple values from the drop down list
		  List<String> expectedCountryList =  Arrays.asList("India", "Brazil", "Austria");
		  
		  if(getDropDownOptionsTextList(country).containsAll(expectedCountryList)){
			  System.out.println("PASS");
			  
		  }

	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
	
	public static List<String> getDropDownOptionsTextList(By locator) {
		
		Select select = new Select(getElement(locator));
		List<WebElement> optionsList = select.getOptions();
		
		System.out.println("Dropdown list count :  " + optionsList.size());
		
		List<String> optionsTextList = new ArrayList<String>();
		int i=0;
		for(WebElement e : optionsList) {
			String optionsText = e.getText();
			//System.out.println(i + " :: " + optionsText); // prints the 
			optionsTextList.add(optionsText);
			
			i++;
		}
		
		return optionsTextList;
	
	}

}
