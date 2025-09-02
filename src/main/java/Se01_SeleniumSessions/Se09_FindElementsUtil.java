package Se01_SeleniumSessions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se09_FindElementsUtil {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
        driver = new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		By images = By.tagName("img");
		By links = By.tagName("a");
		
		int linksCount = getElementsCount(links);
		
		System.out.println("linksCount  :  " + linksCount);
		
		//test 1
//		List<WebElement> list = getElements(images);
//		System.out.println(list);
		
		System.out.println("******************************");
		
		//test 2
		List<String> eleTextList = getElementsTextList(links);
		System.out.println(eleTextList.contains("About Us"));
		System.out.println(eleTextList.contains("Contact Us"));
		
		System.out.println("******************************");
		
		//test 3
		printElementTextList(links);

	}
	
	//this method is responsible to print the list data
	public static void printElementTextList(By locator) {
		List<String> eleTextList = getElementsTextList(locator);
		
		for ( String e : eleTextList) {
			System.out.println(e);
		}
	}
	
	
	// this method utility is responsible to get list text based the tagName. fetch data from list of webElements. 
	//selenium does not provide list of strings. it provides list of webElements
	public static List<String> getElementsTextList(By locator){
	    List<WebElement> eleList =	getElements(locator);
	    
	    List<String> eleTextList = new ArrayList<String>();
	    
	    for(WebElement e : eleList) {
	    	String eleText = e.getText();
	    	
	    	if(eleText.length()!=0) {
	    		eleTextList.add(eleText); // collecting the webElements strings data
	    	}
	    	
	    }
	    return eleTextList;
	}
	
	//this method returns the count of the elements list
	public static int getElementsCount(By locator) {
		return getElements(locator).size();
	}
	
	//return the webElements list
	public static List<WebElement> getElements(By locator) {
		return driver.findElements(locator);
	}

}
