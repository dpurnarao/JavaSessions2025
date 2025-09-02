package Se01_SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se08_FetchTextFieldValue {
	
	static  WebDriver driver;
	
	//text : getText();
	//attribute: getAttribute();
	//type : sendKeys();
	//click: click();
	//isDisplayed, isEnabled, isSelected
	//findElement() -> WebElement
	//findElements() -> list<WebElements>

	public static void main(String[] args) {
		
        driver = new ChromeDriver();
		
	/*	driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		WebElement id = driver.findElement(By.id("input-email"));
		id.sendKeys("dpurna@yahoo.com");
		String attValue = id.getAttribute("value"); 
		
		System.out.println(attValue); */
        
        driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
     /*  WebElement firstName =  driver.findElement(By.id("input-firstname"));
       firstName.sendKeys("NAveenAutomtion");
       String AttValue = firstName.getAttribute("value");
       
       System.out.println("AttValue : " + AttValue); */
        
        By emailId = By.id("input-email");
        By password = By.id("input-password");
        
        //test 1
        doSendKeys(emailId, "test123@gmail.com");
        
        String AttValue = doElementGetAttribute(emailId, "value");
        
        System.out.println("Email AttrValue :  " + AttValue);
        
        //test2
        doSendKeys(password, "password@3333");
        String pwdAttValue = doElementGetAttribute(password, "value");
        
        System.out.println("password attribute value : " + pwdAttValue);
    
	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
	
	public static void doSendKeys(By locator, String value) {
		getElement(locator).sendKeys(value);
	}
	
	public static String doElementGetAttribute(By locator, String attrName) {
		return getElement(locator).getAttribute(attrName);
		
	}

}
