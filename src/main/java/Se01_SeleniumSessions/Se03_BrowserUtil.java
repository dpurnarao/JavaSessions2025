package Se01_SeleniumSessions;

import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Se03_BrowserUtil {
	
	WebDriver driver;
	
	/**
	 * This method is used to initiate the driver on the basis of given browser name
	 * @param browserName
	 * @return  this returns driver
	 */
	public WebDriver initDriver(String browserName) {
		
		System.out.println("browser name :  " + browserName);
		
		switch(browserName.trim().toLowerCase()) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
			
		default:
			System.out.println("please pass the right browser ..");
			throw new BrowserException("********Invalid Browser******");
		
		}
		
		return driver;
			
	}
	
 public void launchURL(String url) { //if the url misses "http" then throw custom exception message
		if(url.indexOf("http") !=0 || url.length() == 0) {
			throw new BrowserException("http(s) is missing in URL");
		}
		driver.get(url);
		
	} 
	
	public void launchURL(URL url) {
		driver.navigate().to(url);
		
	}
	
	
	public String getPageTitle() {
		return driver.getTitle();
	}
	
	public String getPageUrl() {
		return driver.getCurrentUrl();
	}
	
	public void quitBrowser() {
		driver.quit();
	}
	
	public void closeBrowser() {
		driver.close();
	}
	
	

}
