package UITests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se_31_03_CarouselHandling {
	
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		// carousel handling and pagination
		
		driver = new ChromeDriver();
		driver.get("https://www.noon.com/uae-en");
		Thread.sleep(5000);
	}

}
