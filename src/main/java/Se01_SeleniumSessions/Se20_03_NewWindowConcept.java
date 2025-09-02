package Se01_SeleniumSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se20_03_NewWindowConcept {

	public static void main(String[] args) {
		// NewWindow() available from selenium 4.0
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.orangehrm.com/30-day-free-trial");
		
		String parentWindowId = driver.getWindowHandle();
		
		//it will open a blank tab and switch to it as well		
		//driver.switchTo().newWindow(WindowType.TAB);
		
		//it will open a new window browser not extension to the existing browser window
		driver.switchTo().newWindow(WindowType.WINDOW);
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		System.out.println(driver.getTitle());
		driver.close();
		
		driver.switchTo().window(parentWindowId);
		
		System.out.println(driver.getTitle());
		
		

	}

}
