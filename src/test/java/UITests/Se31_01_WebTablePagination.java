package UITests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Se31_01_WebTablePagination {

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();
		
		driver.get("https://selectorshub.com/xpath-practice-page/");
		Thread.sleep(5000);
		
		// single selection
		
		while(true){
			// if webElement is on the 1st page itself
			
			if (driver.findElements(By.xpath("//td[text()='Denmark']")).size() > 0) {
				
				//act.click(driver.findElement(By.name("agree"))).perform();
				selectCountry("Denmark");
				break;
			}
			else {
				//pagination logice ... select NEXT button
				
				WebElement next = driver.findElement(By.cssSelector("button[aria-label='Next']"));
				//xpath - //button[@aria-label='Next']
				
				//If the given country is not in the webtable
				  if(next.getAttribute("class").contains("disabled")) {
					  System.out.println("No more pages....country is not found");
					  break;
				  }
     			next.click();
     			
				Thread.sleep(1000);
			}
			
		}
	}
	
	public static void selectCountry(String countryName) {
		//Actions act = new Actions(driver);
		//act.click(driver.findElement(By.xpath("//td[text()='"+countryName+"']/preceding-sibling::td/input[@type='checkbox']"))).perform();
		
		driver.findElement(By.xpath("//td[text()='"+countryName+"']/preceding-sibling::td/input[@type='checkbox']")).click();
		
		
		
	}

	
}
