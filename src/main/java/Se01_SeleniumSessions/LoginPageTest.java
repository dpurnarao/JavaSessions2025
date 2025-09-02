package Se01_SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPageTest {

	public static void main(String[] args) {
		
		Se03_BrowserUtil brUtil = new Se03_BrowserUtil();
		WebDriver driver = brUtil.initDriver("chrome");
		
	brUtil.launchURL("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
	System.out.println(brUtil.getPageTitle());
	
	By emailId = By.id("input-email");
    By password = By.id("input-password");
	
	ElementUtil elUtil = new ElementUtil(driver); // calling the constructor by reference [ElementUtil(WebDriver driver)]
	
	elUtil.doSendKeys(emailId, "test@gmail.com");
	elUtil.doSendKeys(password, "password");
	
		
	brUtil.quitBrowser();
		

	}

}
