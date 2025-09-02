package Se01_SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Se10_SelectDropDownHandling {
	
	static WebDriver driver;

	public static void main(String[] args) {
		// select drop down
		
		 driver = new ChromeDriver();
		
		driver.get("https://www.orangehrm.com/en/30-day-free-trial");
		
		driver.findElement(By.id("CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll")).click();
		
		By country =  By.id("Form_getForm_Country");
		
		WebElement countryElement = driver.findElement(country);
		
		Select select = new Select(countryElement); // no default constructor available for select class
		//Models a SELECT tag, providing helper methods to select and deselect options. 
		
		//select.selectByVisibleText("India"); // actual value displayed on the portal
		
		//select.selectByIndex(6); // if the data is constant. for example month, day etc...
		
		//select.selectByValue("india");
		//Exception in thread "main" org.openqa.selenium.NoSuchElementException: Cannot locate option with value: india
		
		//selectDropDownValueByVisibleText(country, "India");
		
		//selectDropDownValueByIndex(country, 5);
		
		selectDropDownValueByValue(country, "Zaire");
		
		List<WebElement> countryOptionsCount = select.getOptions();
		//int count = countryOptionsCount.size();
		//System.out.println("Number of countries : " + count);
		
		int listCount = getDropDownOptionsCount(country);
		
		System.out.println("list count : " + listCount);
		

	}
	
	//this method finds the number of options in the drop down list
	public static int getDropDownOptionsCount(By locator) {
		Select select = new Select(getElement(locator));
		return select.getOptions().size();
	}
	
	
	public static void selectDropDownValueByValue(By locator, String value) {
		
		Select select = new Select(getElement(locator));
		select.selectByValue(value);
	}
	
	//select dropdown value by index
	public static void selectDropDownValueByIndex(By locator, int index) {
		
		Select select = new Select(getElement(locator));
		select.selectByIndex(index);
		
	}
	
	//select dropdown value by visible text
	public static void selectDropDownValueByVisibleText(By locator, String visibleText) {
		
		Select select = new Select(getElement(locator));
		select.selectByVisibleText(visibleText);
		
	}

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

}
