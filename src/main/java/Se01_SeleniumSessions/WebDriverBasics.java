package Se01_SeleniumSessions;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class WebDriverBasics {
	
	// CTRL + SHIFT + o ---> to import the selenium binaries

	public static void main(String[] args) {
		//open chrome browser | enter url |get the title|close browser|
		//actual Vs Expected : validation
		
		ChromeDriver driver = new ChromeDriver(); //default constructor will be called
		
		//FirefoxDriver driver = new FirefoxDriver();
		
		// SafariDriver driver = new SafariDriver(); // MAC machine
		
		//EdgeDriver driver = new EdgeDriver();
		
		//driver.get("www.google.com"); // without https(https is mandatory) : Exception in thread "main" org.openqa.selenium.InvalidArgumentException: invalid argument
		
		//driver.get("https://google.com"); webdriver will invoke the web browser without the "www"
		
		driver.get("https://www.google.com");
		String title = driver.getTitle();
		
		System.out.println(title);
		
		if(title.equals("Google")) {
			System.out.println("Correct title - pass");
		}else {
			System.out.println("In-correct title - failed");
		}
		
		driver.quit();
		
		/*
		 * client: Global online fashion retailer
		 * problem:Cart test fails randomly at "Remove Item!
		 * logs: Passed click... but error on getText()
		 * Root Cause: Fade-out animation after item removal ... DOM re-rendered
		 * Fix Strategy:
		 *  wait.until(ExpectedConditions.invisibilityOf(element));
		 *  element = driver.findElement(......) re-locate
		 *  element.click();
		 *  
		 *  QA lead: add this to every AJAX interaction test
		 *  Thats how retry logic became your new best friend
		 */
		
		
		
		
		

	}

}
