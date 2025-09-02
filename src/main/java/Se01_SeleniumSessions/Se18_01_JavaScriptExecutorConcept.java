package Se01_SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se18_01_JavaScriptExecutorConcept {
	
	public static WebDriver driver;
	

	public static void main(String[] args) {
		// JavaScriptExecutor interface
		//Java  -->JS Code --->JavaScriptExecutor(I) --->executeScript(JS)
		
		driver = new ChromeDriver(); //top casting
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		//Interface casting
	/*	JavascriptExecutor js = (JavascriptExecutor)driver;//casting JS able to access the webDriver
		String title = js.executeScript("return document.title").toString();
		System.out.println(title);
		
		String url = js.executeScript("return document.URL").toString();
		System.out.println(url); */
		//getTitle();
		//getURL();
		
		Se18_02_JavaScriptUtil jsUtil = new Se18_02_JavaScriptUtil(driver);
		String pageTitle = jsUtil.getPagetitle();
		System.out.println(pageTitle);
		
		String pageUrl = jsUtil.getPageURL();
		System.out.println(pageUrl);
		
		// jsUtil.generateJsAlert("I am on the Login page");
		//System.out.println(alertString);
		
		String pageText = jsUtil.getPageInnerText().toString();
		System.out.println(pageText);
		
		if(pageText.contains("Privacy Policy")) {
			System.out.println("Pass");		
			
		}
		else 
			System.out.println("Fail");
		
		WebElement forgotPwd = driver.findElement(By.linkText("Forgotten Password"));
		
		jsUtil.drawBorder(forgotPwd);
		
	}
	
	public static String getTitle() { // get page title using javascriptExecutor interface
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		String title = js.executeScript("return document.title").toString();
		System.out.println(title);
		return title;
	
	}
	
	public static String getURL() {   // get web page url using javascriptExecutor
		JavascriptExecutor js = (JavascriptExecutor)driver;
		String UrlTitle = js.executeScript("return document.URL").toString();
		System.out.println(UrlTitle);
		return UrlTitle;
		
	}
	
	public static void getpageInnerText() { // fetching web portal innertext using the javascriptExecutor interface
		
		JavascriptExecutor js = (JavascriptExecutor)driver;		
		String pageInnerText = js.executeScript("return document.documentElement.innerText").toString();
		
		System.out.println(pageInnerText);
		
	}
	
	

}
