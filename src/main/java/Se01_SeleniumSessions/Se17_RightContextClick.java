package Se01_SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Se17_RightContextClick {
	
	public static WebDriver driver;
	
	
	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		
		driver.get("http://swisnl.github.io/jQuery-contextMenu/demo.html");
		
		// rigt click or context click both are same 
		Actions act = new Actions(driver);
		
		act.contextClick(driver.findElement(By.xpath("//span[text()='right click me']"))).perform();
		
		// driver.findElement(By.xpath("//span[text()='Paste']")).click();
		
		List<WebElement> optionsList = driver.findElements(By.cssSelector("ul.context-menu-list span"));
		System.out.println(optionsList.size());
		
		for(WebElement e : optionsList) {
			String text = e.getText();
			
			System.out.println(text);
			
			if(text.equals("Paste")) {
				e.click();
				break;
			}
		} 
		
//	By rightClick = By.xpath("//span[text()='right click me']");
//	
//	public static void rightClickAndCollectElements(By locator ) {
//		
//		Actions act = new Actions(driver);
//		act.contextClick((WebElement) locator).perform();
//		
//		
//	}
	}


}
