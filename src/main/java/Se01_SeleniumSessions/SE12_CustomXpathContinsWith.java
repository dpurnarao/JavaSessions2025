package Se01_SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SE12_CustomXpathContinsWith {
static WebDriver driver;
	public static void main(String[] args) {
		
		 driver = new ChromeDriver();
			
			// driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		 driver.get("https://app.hubspot.com/login");
		
		
		//span[text()='Sign in with Google' and @class='RveJvd snByac'] ---> in XPATH class attribute can have two classes in the class value
				//however if we us className property then the classAttribute value should have only one class
				
				// contains();  function *********************
				//input[contains(@id,'firstname')] ----> one attribute
				
				//input[contains(@id,'firstname') and contains(@placeholder,'First')]   ---> two attributes with contains() function
				//input[contains(@id.'firstname') and @placeholder='First Name']  ---> contains and attribute
				//input[@placeholder='First Name' and contains(@id,'firstname')] ----> sequence change attribute and contains
			   //input[@placeholder='First Name' and contains(@id,'firstname') and @type='text'] ----> 3 attributes
				
				//***********contains() with text() functions****************
			    // htmltag[contains(text(),'value')]
			    // h1[contains(text(),'Register')]
			    // legend[contains(text(),'Personal')]
			   // p[contains(text(),'shop faster']
			
			//*********** Dynamic IDs / Dynamic attribute ************
			// <input "id=firstname_123">
			// <input "id=firstname_456">
			// <input "id=firstname_789">
			
			//xpath for the above dynamic attributes: firstname is common
			//input[contains(@id,'firstname_')]
			
			//<span "type=text" your transaction id is 1234 /span>   ---> dynamic text 1234 changes(OTP)
			// xpath for the above html tag is //span[contains(text(),'your transaction id is')]
			By.xpath("//span[contains(text(),'your transaction id is')]");
			
			//contains() with attribute and no contains with text:
			// htmltag[contains(@attr,'value') and text()='value'] ---> formula
			
			//a[contains(@href,'/Wishlist') and text()='Wish List']
			
			//contains() with attribute and contains() with text():
			//htmltab[contains(@attr,'value') and contains(text(),'value')] ----> formula
			//   //a[contains(@href,'/wishlist') and contains(text(),'Wish List')]
			
			//*********** starts-with()***************** dynamic elements
			//htmltag[starts-with(@attr,'value')] : formula for starts-with()
			//input[starts-with(@placeholder,'First')]
			////input[starts-with(@name,'confirm')]
			////h1[starts-with(text(),'Register')] ----> starts-with & text() function combination
			
			//************ ends-with() *************  Not available - depricated
			
			
			
			//**********className attribute with xpath and By className*************
			//driver.findElement(By.className("form-control private-form__control login-email")).sendKeys("test@123"); //not valid
			//Exception in thread "main" org.openqa.selenium.InvalidSelectorException: Compound class names not permitted
			//if we use className attribute and if it contains multiple classes then the className locator throws InvalidSelecterException
			
			//driver.findElement(By.xpath("//input[@class='form-control private-form__control login-email']")).sendKeys("test@gmail.com"); //valid
			//the above xpath contains the class property with multiple classess still it is valid with xpath
			
			//valid
			//driver.findElement(By.xpath("//input[contains(@class,'login-email')]")).sendKeys("test@gmail.com");
			//driver.findElement(By.className("login-email")).sendKeys("test@test.com"); // valid
			
			//driver.findElement(By.xpath("//input[@@@@id,testing//test]/option")).sendKeys("test@test.com");
			//InvalidSelectorException
			
			
			
			
			
				
					
			   

	}

}
