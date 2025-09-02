package Se01_SeleniumSessions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Se20_02_BrowserMultipleWindowHandling {

	public static void main(String[] args) throws InterruptedException {
		// Multiple windows handling
		// target="-blank'
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.orangehrm.com/30-day-free-trial");
		
		String parentWindowId = driver.getWindowHandle(); // persisting parent window handlie id
		
         driver.findElement(By.xpath("//button[contains(text(),'Allow all')]")).click();
		
		Thread.sleep(1000);
		
		WebElement executiveProfile = driver.findElement(By.xpath("//footer//a[contains(text(),'Executive Profile')]"));
		WebElement pressRelease = driver.findElement(By.xpath("//footer//a[contains(text(),'Press Releases')]"));
		WebElement newsArticles = driver.findElement(By.xpath("//footer//a[contains(text(),'News Articles')]"));
		WebElement CSsupport = driver.findElement(By.xpath("//footer//a[contains(text(),'CS & Support')]"));
		
		Actions act = new Actions(driver);
		
		act.click(executiveProfile).perform();
		act.click(pressRelease).perform();
		act.click(newsArticles).perform();
		act.click(CSsupport).perform();
		
		System.out.println(driver.getTitle());
		
		//fetch window ids
		//Return a set of window handles which can be used to iterate over all open windows of thisWebDriver instance by passing them to switchTo().Options.window() 
		Set<String> handles = driver.getWindowHandles();
		
		Iterator<String> it = handles.iterator();
		
		//Returns true if the iteration has more elements
		while(it.hasNext() ) {
			
			String windowId = it.next();
			
			driver.switchTo().window(windowId);
			System.out.println(driver.getTitle());
			
			if(!windowId.equals(parentWindowId)) {
				
				System.out.println( windowId + " -- " + parentWindowId);
				//System.out.println(!windowId.equals(parentWindowId));
				driver.close();
			}
			
			Thread.sleep(1500);
				
		}
		
		driver.switchTo().window(parentWindowId);
		System.out.println("Parent window title after switching: " + driver.getTitle());

	}

}
