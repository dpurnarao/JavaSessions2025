package Se01_SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se11_CustomXpath {
	static WebDriver driver;


	public static void main(String[] args) {
		
		/* 1.Relative xpath: can traverse from anywhere in the DOM structure 
		 * 2.Relative xpath starts from (//) two backward slashes
		 * 3.Note: is it is a single (/) backward slash it can be Absolute xpath or to traverse very immediate child attribute
		 * 4.Relative xpath formula: //htmltag[@attribute='attributevalue']
		 * 
		 */
		//xpath for email text edit field in the login page
		//input[@id='input-email']
		//input[@id='input-email' and @name='email']
		//input[@id='input-email' and @name='email' and @type='text']
		
		//text () function in XPATH ***********
		//h2[text()='New Customer']
		//div/a[text()='Register']
		//input[@type='text' or @name='password']
		
		//input --- input fields
		//a --- total links
		//img --- total number of images
		//h1 headers
		
		//a[@href]  --- href attribute with links
		//a[not(@href)] ---- link with no 'href'  ... not operator
		
		//the below locator strategy is same for links tab a
		driver.findElements(By.tagName("a")); 
		driver.findElements(By.xpath("//a")); // //a[@href] to filter with href
		driver.findElements(By.xpath("//a[@href]"));
		
		//a[text()='Wish List' and @class='list-group-item']  ----> text() function and class attribute
		
		//span[text()='Sign in with Google' and @class='RveJvd snByac'] ---> in XPATH class attribute can have two classes in the class value
		//however if we us className property then the classAttribute value should have only one class
		
		// contains();  function *********************
		//input[contains(@id,'firstname')] ----> one attribute
		
		//input[contains(@id,'firstname') and contains(@placeholder,'First')]   ---> two attributes with contains() function
		//input[contains(@id.'firstname') and @placeholder='First Name']  ---> contains and attribute
		//input[@placeholder='First Name' and contains(@id,'firstname')] ----> sequence change attribute and contains
		
		
		
			
	    driver = new ChromeDriver();
			
			driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
			
			
			
			
	}

}
