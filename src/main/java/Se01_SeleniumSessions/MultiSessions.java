package Se01_SeleniumSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class MultiSessions {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver = new ChromeDriver();
		driver = new ChromeDriver(); // browser session id will be different from above
		
		driver = new FirefoxDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart");
		driver.quit(); // closes the firefox driver session / browser

	}

}
