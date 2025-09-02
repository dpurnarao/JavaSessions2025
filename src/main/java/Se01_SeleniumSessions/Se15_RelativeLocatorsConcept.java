package Se01_SeleniumSessions;

import org.openqa.selenium.By;
import static org.openqa.selenium.support.locators.RelativeLocator.with;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se15_RelativeLocatorsConcept {

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		
		driver =new ChromeDriver();
		
		//driver.get("https://aqi.in/dashboard/canada");
		
		
		
//	WebElement ele = driver.findElement(By.linkText("Lethbridge, Canada"));
//	System.out.println(ele.getText());
/*		WebElement ele = driver.findElement(By.linkText("Prince George, Canada"));
    String rank = driver.findElement(with(By.tagName("p")).toLeftOf(ele)).getText();
    System.out.println(rank);
    
    String aqi = driver.findElement(with(By.tagName("p")).toRightOf(ele)).getText();
    System.out.println(aqi);
    
    String belowCity = driver.findElement(with(By.tagName("p")).below(ele)).getText();
    System.out.println(belowCity);
    
    String aboveCity = driver.findElement(with(By.tagName("p")).above(ele)).getText();
    System.out.println(aboveCity);  */
		
		driver.get("https://www.icc-cricket.com/rankings/team-rankings/mens/test");
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//div/button[@id='onetrust-accept-btn-handler']")).click();
		
		Thread.sleep(2000);
		
		WebElement ele = driver.findElement(By.xpath("//span[contains(text(),'India')]"));
		String country = ele.getText();
		
		System.out.println(country);
		
    
    
	}

}
