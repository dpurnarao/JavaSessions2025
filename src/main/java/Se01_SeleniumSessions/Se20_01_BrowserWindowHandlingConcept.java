package Se01_SeleniumSessions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Se20_01_BrowserWindowHandlingConcept {

	public static void main(String[] args) throws InterruptedException {
		// when the attribute target="_blank" then the new window/tab will be opened
		
		WebDriver driver = new ChromeDriver();
		
		//parent window		
		driver.get("https://www.orangehrm.com/30-day-free-trial");
		
		driver.findElement(By.xpath("//button[contains(text(),'Allow all')]")).click();
		
		Thread.sleep(1000);
		
		WebElement executiveProfile = driver.findElement(By.xpath("//footer//a[contains(text(),'Executive Profile')]"));
		// executiveProfile.click(); // navigated to child window
		//Exception in thread "main" org.openqa.selenium.ElementClickInterceptedException: 
		//element click intercepted: Element is not clickable at point (101, 1317)
		
		//due to above ElementClickInterceptedException using Action class to click on a WebElement
		Actions act = new Actions(driver);
		act.click(executiveProfile).perform();
		
		//fetch the window ids for parent and child
		Set<String> handles = driver.getWindowHandles(); // returns a set of windowhandles
		
		Iterator<String> it = handles.iterator(); // returns an iterator over the elements 
		
		String parentWindowId = it.next();
		System.out.println("Parent Window Id:   " + parentWindowId );
		
		String childWindowId = it.next();
		System.out.println("Child window Id:  " + childWindowId);
		
		//swithch to childwindow and switch back to parentwindow
		driver.switchTo().window(childWindowId);
		System.out.println("Title of the child window:  " + driver.getTitle());
		//driver.close(); // closes the child window
		
		driver.switchTo().window(parentWindowId);
		System.out.println("Title of the parent window:  " + driver.getTitle());
		driver.quit(); // quits from the parent window and also closes the child window
		//driver.close(); closes only the parent window

	}

}
