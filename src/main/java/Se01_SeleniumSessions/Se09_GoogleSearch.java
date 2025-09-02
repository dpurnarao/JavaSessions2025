package Se01_SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se09_GoogleSearch {
	//search a string in Google and click a suggestion from the list
	static WebDriver driver;

	public static void main(String[] args) throws Exception {
		
		driver = new ChromeDriver();
		
		driver.get("https://www.google.com/");
		
		driver.findElement(By.xpath("//div[text()='Accept all']")).click();
		
		//driver.findElement(By.name("q")).sendKeys("selenium");
		
		By searchField = By.name("q");
		
		Thread.sleep(3000);
		
		By suggestions = By.xpath("//ul/li//div[@class='lnnVSe']");
		List<WebElement> sugList = driver.findElements(suggestions);
		
	/*	System.out.println("size of the suggestion list : " + sugList.size());
		
		//ul/li//div[@class='lnnVSe']
		
		for(WebElement e : sugList) {
			String text = e.getText();
			System.out.println(text);
			
			if(text.contains("selenium testing")) {
				
				e.click();
				break;
		}
			
		}  */
		
		ElementUtil eleUtil = new ElementUtil(driver);
		
		eleUtil.doSearch(searchField, suggestions, "selenium", "cypress");
		
		//doSearch(searchField, suggestions, "", "python" );
	
	}
	
	//GoogleSearch and collecting the search suggestions list
	public static void doSearch(By searchField, By suggestions, String searchKey, String matchValue ) throws InterruptedException {
		
		driver.findElement(searchField).sendKeys(searchKey);
		
		Thread.sleep(3000);
		
		List<WebElement> sugList = driver.findElements(suggestions);
		
		System.out.println(sugList.size());
		
		for(WebElement e : sugList) {
			String text = e.getText();
			System.out.println(text);
			
			if(text.contains(matchValue)) {
				
				e.click();
				break;
		}
	
		
	}

}
}
