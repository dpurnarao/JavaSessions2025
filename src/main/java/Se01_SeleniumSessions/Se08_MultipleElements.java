package Se01_SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se08_MultipleElements {

	public static void main(String[] args) {
		
		//fineElement -> gives single element
		//findElements > gives multiple elements
		//print text of each link and ignore the blank link
		//find out the broken links
		
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		List<WebElement> linksList = driver.findElements(By.tagName("a")); // list is an interface | order based collection or list |
		
		int totalLinks = linksList.size();
		
		System.out.println(" Total web links : "  + totalLinks);
	/*	int availableLinks = 0;
		for (int i = 0; i<totalLinks; i++) {
			
			String linkText =  linksList.get(i).getText();
			//System.out.println( i + " : " + linkText);
			// ignore the blank links
			if(linkText.length() != 0) {
				availableLinks  = 1 +  availableLinks;
				System.out.println( i + " : " + linkText);
			}
			availableLinks++;			
			
		} */
		
		//for each loop
		int count =0;
		int a = 0;
		for(WebElement e : linksList) {
			
			String text = e.getText();
			
			if(text.length() !=0 ) {
				System.out.println(count + ": " +text);
				a = 1+ a;
			}
			count++;
		}
		
		System.out.println(" links available : " + a);
		
		int brokenLinks = linksList.size() - a;
		
		System.out.println(" broken links : " + brokenLinks);
		
		int totalWebLinks = brokenLinks + a;
		System.out.println("Total  = broken + available links: " + totalWebLinks);
		
		
		
	}

}
