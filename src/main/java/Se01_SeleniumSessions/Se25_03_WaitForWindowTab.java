package Se01_SeleniumSessions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Se25_03_WaitForWindowTab {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		
		driver.get("https://www.orangehrm.com/30-day-free-trial");
		
		WebElement pressRelease = driver.findElement(By.xpath("//footer//a[contains(text(),'Press Releases')]"));
		
		//pressRelease.click(); //Exception in thread "main" org.openqa.selenium.ElementClickInterceptedException: element click intercepted: Element is not clickable at point 
		
		//when directly clicked "ElementClickInterceptedException" occurred above.
		//to resolve Actions class is used to click the webElement. like below
	/*	Actions act = new Actions(driver);
		
		act.click(pressRelease).perform(); // navigated to child window
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		boolean flag = wait.until(ExpectedConditions.numberOfWindowsToBe(2));
		System.out.println(flag); */
		
		waitForNewWindowOrTab(1,10);
	
	}
	
	//method for wait window / tab
	public static boolean waitForNewWindowOrTab(int expectedNumberOfWindows, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		try {
			if(wait.until(ExpectedConditions.numberOfWindowsToBe(expectedNumberOfWindows))) {
				return true;
			}
		}catch (TimeoutException e) {
			System.out.println("Number of windows are not matched...");
			
		}
		return false;
	}

}
