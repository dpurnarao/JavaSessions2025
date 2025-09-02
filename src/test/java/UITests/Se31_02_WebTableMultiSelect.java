package UITests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se31_02_WebTableMultiSelect {
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		// Select multiple checkboxes in the webTable.
		
       driver = new ChromeDriver();
		
		driver.get("https://selectorshub.com/xpath-practice-page/");
		Thread.sleep(5000);
		
		while(true) {
			//If element is on the 1st page itself
		if (driver.findElements(By.xpath("//td[text()='India']")).size() > 0) {
			selectMultipleCountry("India");
		   }
			//pagination logic ... click on Next button
		
		WebElement next = driver.findElement(By.cssSelector("button[aria-label='Next']"));
		if(next.getAttribute("class").contains("disabled")) {
			System.out.println("End of pagination ... country is not found...");
			break;
		}
		next.click();
		Thread.sleep(1000);
			
		}
		

	}
	
	public static void selectMultipleCountry(String countryName) {
		List<WebElement> elements = driver.findElements(By.xpath("//td[text()='"+countryName+"']/preceding-sibling::td/input[@type='checkbox']"));
		for(WebElement e : elements) {
			e.click();
		}
	}

}

