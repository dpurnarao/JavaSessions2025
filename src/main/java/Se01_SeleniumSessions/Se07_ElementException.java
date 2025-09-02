package Se01_SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se07_ElementException {
	static WebDriver driver;

	public static void main(String[] args) {
		driver = new ChromeDriver();

		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		//org.openqa.selenium.NoSuchElementException: 
		WebElement element = driver.findElement(By.id("input-email"));
		element.sendKeys("test@gmail.com");

	}

}
