package Se01_SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se08_TotalTextFields {

	public static void main(String[] args) {
		// find total text fields in a webpage
		
       WebDriver driver = new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		List<WebElement> listColumn = driver.findElements(By.className("form-control"));
		
		int columnCount = listColumn.size();
		
		System.out.println("Column list in registration page :  " + columnCount);
		
		for(WebElement e : listColumn) {
			
			String colPlaceholder = e.getAttribute("placeholder"); // get placeholder value
			System.out.println(colPlaceholder);
			
		}

	}

}
