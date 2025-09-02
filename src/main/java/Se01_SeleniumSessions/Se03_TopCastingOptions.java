package Se01_SeleniumSessions;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Se03_TopCastingOptions {

	public static void main(String[] args) {
		//webDriver top casting
		
		//ChromeDriver driver = new ChromeDriver(); // only for specifice driver
		//WebDriver driver = new ChromeDriver(); // recommended and valid ---- LOCAL 
		
		// 3.recommended and valid - used to access remote machine(cloud, AWS, server machine) - Seleniun GRID
		//WebDriver driver = new RemoteWebDriver(remoteAddress, capabilities);
		
		//4.Valid but not recommended
		//SearchContext driver = new ChromeDriver(); // 
		
		//5..recommended and valid --
		RemoteWebDriver driver = new ChromeDriver(); //there are no individual methods of ChromeDriver. only remoteWebDriver methods
		
		//6.valid only for chrome / edge
		//ChromiumDriver driver = new ChromeDriver(); //
		// driver = new FirefoxDriver(); chromium is only parent of chrome and edge hence firefoxdriver not available
		
		//7.valid not recommended
		// SearchContext driver = new RemoteWebDriver(remoteAddress, capabilities);
		
		
		
		
		
		
	}

}
