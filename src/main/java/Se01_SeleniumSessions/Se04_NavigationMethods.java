package Se01_SeleniumSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se04_NavigationMethods {

	public static void main(String[] args) throws InterruptedException {
		// BACK and FORWARD navigation methods
		//difference between driver.navigate().to() & driver.get() : both are same
		
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.google.com/");
		
		driver.navigate().to("https://www.google.com/");
		System.out.println(driver.getTitle());
		
		driver.manage().window().minimize();
		driver.manage().window().fullscreen();
		//viewport -- window size(customize)
		
		Thread.sleep(1000);
		
		driver.navigate().to("https://amazon.com/");
		System.out.println(driver.getTitle());
		
		Thread.sleep(1000);
		
		driver.navigate().back();
		System.out.println(driver.getTitle());
		
		Thread.sleep(1000);
		
		driver.navigate().forward();
		System.out.println(driver.getTitle());
		
		Thread.sleep(1000);
		
		driver.navigate().back();
		System.out.println();
		
		driver.navigate().refresh();
		
		//driver.quit();
		
		

	}

}
