package Se01_SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Se22_01_SVGElement {
	
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		// Handling SVG (Scalable Vector Graphics)
		// browser --> page -->iframe --> svg --> g --> path
		
		driver = new ChromeDriver();
		
	/*	driver.get("https://www.flipkart.com/");
		
		driver.findElement(By.name("q")).sendKeys("macbook");
		//driver.findElement(By.xpath("//*[local-name()='svg' and @fill='none']")).click();
		driver.findElement(By.xpath("//form[contains(@class,'header-form-search')]//*[local-name()='svg' and @fill='none']")).click();
		
		
		*/
		
		driver = new ChromeDriver();
		driver.get("https://petdiseasealerts.org/forecast-map");
		Thread.sleep(5000);
		
		driver.manage().window().maximize();
		
		Thread.sleep(5000);
		
		Actions act = new Actions(driver);
		
		act.sendKeys(Keys.PAGE_DOWN).perform(); // page scrolled down
		
		Thread.sleep(5000);		
		
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@id,'map-instance')]")));
		
		//*[local-name()='svg' and @id='map-svg']//
		
		String svgXpath = "//*[local-name()='svg' and @id='map-svg']//*[name()='g' and @id='regions']/*[name()='g' and @class='region']//*[name()='path']";
		List<WebElement> statesList = driver.findElements(By.xpath(svgXpath));
		System.out.println(statesList.size());
		
		//Actions act = new Actions(driver);
		
		for(WebElement e : statesList) {
			Thread.sleep(1000);
			act.moveToElement(e).perform();
			Thread.sleep(1000);
			//System.out.println(e.getAttribute("name"));
			
			String nameAttrib = e.getAttribute("name");
			System.out.println(nameAttrib);
			
			if(nameAttrib.contains("California")) {
				act.click(e).perform();
				break;
			}
			Thread.sleep(100);
			
			
			
		}

	}

}
