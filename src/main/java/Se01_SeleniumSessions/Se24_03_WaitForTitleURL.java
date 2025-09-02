package Se01_SeleniumSessions;

import java.time.Duration;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class Se24_03_WaitForTitleURL {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		
		driver.get("https://classic.crmpro.com/");
		
//		String title = driver.getTitle();
//		System.out.println(title);
//		
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
//		if(wait.until(ExpectedConditions.titleIs("Free CRM software for customer relationship management, sales, and support."))) {//returns boolean
//			
//			System.out.println(driver.getTitle());
//		}
//		else {
//			System.out.println("title is not matched");
//		}
		
	/*	boolean flag = false;
		try {
		
		flag = wait.until(ExpectedConditions.titleIs("Free CRM software for customer relationship management, sales, and support."));
				
				flag = true;
		
		}catch(TimeoutException e) {
			
			System.out.println("Title is not matched!");
			
		}
		
		if(flag) {
			System.out.println("PASS");
		}
		else {
			System.out.println("FAIL");
		}
		
	} */
		
		//String ptitle = getPageTitle("Naveen", 5);
		
		//String ptitle = getPageTitle("Free CRM software for customer relationship management, sales, and support.",5);
		
		String ptitle = getPageTitleContains("customer relationship management", 5);
		System.out.println(ptitle);
		
		
		
		String pageurl = getPageURLContains("classic.crmpro", 5);
		System.out.println(pageurl);
	}		
	
	//full text string as expected
	public static String getPageTitle(String expectedTitle, int timeOut) {
		if(waitForTitle(expectedTitle, timeOut)) {
			return driver.getTitle();
		}
		else {
			return "-1";
		}
		
	}
	
	public static String getPageTitleIs(String expectedTitle, int timeOut) {
		
		if(waitForTitleIs(expectedTitle, timeOut)) {
			return driver.getTitle();
			
		}
		else {
			return "-1";
		}
		
	}
	
	//partial text string as expected
	public static String getPageTitleContains(String expectedTitle, int timeOut) {
		if(waitForTitleContains(expectedTitle, timeOut)) {
			return driver.getTitle();
		}
		else {
			return "-1";
		}
		
	}
	
	//waitforTitleContains
	public static boolean waitForTitleContains(String fractionTitle, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		boolean flag = false;
		try {
			return wait.until(ExpectedConditions.titleContains(fractionTitle));
		} catch(TimeoutException e) {
			System.out.println("Title is not matched");
			return flag;
		}
		
	}
	
	public static boolean waitForTitleIs(String expectedTitle, int timeOut) {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		boolean flag =false;
		try {
			return wait.until(ExpectedConditions.titleIs(expectedTitle));//il title not matched, it will be throw timeOut exception
		}catch(TimeoutException e) {
			System.out.println("Title is not matched");
			return flag;
		}
	}
		
	//titleIS
	public static boolean waitForTitle(String expectedTitle, int timeOut) {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		
		boolean flag = false;
		
		try {
			wait.until(ExpectedConditions.titleIs(expectedTitle)); // if title is not matched, it will be throwing timeOut exception
			flag = true;
			return flag;
		}catch (TimeoutException e) {
			System.out.println("Title is not matched");
			return flag;
		}
		
	}
	
	// getcurrentURL
	public static String getPageURLContains(String fractionURL, int timeOut) {
		if(waitForURLContains(fractionURL, timeOut)) {
			return driver.getCurrentUrl();
			
		}
		else {
			return "-1";
		}
	}
	
	//urlContains
	public static boolean waitForURLContains(String fractionURL, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		boolean flag = false;
		try {
			return wait.until(ExpectedConditions.urlContains(fractionURL));
		}catch(TimeoutException e) {
			System.out.println("URL is not matched");
			return flag;
			
		}
	}
	
	//method combining both wait and title return
	public static String waitForTitleContainsAndReturnTitle(String fractionTitle, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		try {
			wait.until(ExpectedConditions.titleContains(fractionTitle));
			return driver.getTitle();
			
		}catch(TimeoutException e) {
			System.out.println("Title is not matched...");
			return "-1";
		}
		
	}
	
	//methods combining both wait page url return
	public static String waitForURLContainsAndReturnURL(String fractionalURL, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		
		try {
			wait.until(ExpectedConditions.urlContains(fractionalURL));
			return driver.getCurrentUrl();
		}catch(TimeoutException e) {
			System.out.println("URL is not matched");
			return "-1";
		}
		
	}
}
