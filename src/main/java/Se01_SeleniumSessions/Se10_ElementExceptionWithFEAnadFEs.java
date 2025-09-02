package Se01_SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se10_ElementExceptionWithFEAnadFEs {
	
	// element exception with FindElement and FindElements
   // findElement -> NoSuchElementException if the webElment is not found
	//findElements -> return null if the webelement list is not found

	static WebDriver driver;

	public static void main(String[] args) {
		
    driver = new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		//Exception in thread "main" org.openqa.selenium.NoSuchElementException: no such element: Unable to locate element
		By logo = By.className("img-responsive1");
		
		//driver.findElement(logo).click(); // NoSuchElementException if the webElment is not found
		
		List<WebElement> logos = driver.findElements(logo);
		
		System.out.println(logos.size()); // returns zero

	}

}
