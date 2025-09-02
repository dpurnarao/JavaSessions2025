package Se01_SeleniumSessions;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se23_01_ImplicitlyWaitConcept {

	public static void main(String[] args) {
		// ImplicitlyWait is a dynamic and Global wait
		//it will be applied on all the web elements by default
		
		WebDriver driver = new ChromeDriver();
		//selenium 3.x version and it is deprecated
		//driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		//selenium 4.x version onwards
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		

	}

}
