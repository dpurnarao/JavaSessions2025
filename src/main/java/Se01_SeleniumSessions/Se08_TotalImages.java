package Se01_SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se08_TotalImages {

	public static void main(String[] args) {
		// capture and print total images in a website
		
WebDriver driver = new ChromeDriver();
		
		//driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

         driver.get("https://www.flipkart.com/");
        List<WebElement> imageList =  driver.findElements(By.tagName("img")); // can not perform click action on list
        
        int imageCount = imageList.size();
        
        System.out.println("total images count:  " + imageCount);
        
      /*  int count = 0;
        for (WebElement e : imageList) {
        	
        	
        	
        	String srcValue =  e.getAttribute("src");
        	
        	System.out.println(srcValue);
        	
        	count ++;
        	
        }
        
        System.out.println("count = " + count); */
        
        //web scraping --capture all the links
        //pring the link text and href value
        
        List<WebElement> linksList = driver.findElements(By.tagName("a"));
        
        int linksCount = linksList.size();
        
        System.out.println(" Total links count =  " + linksCount);
        
        for(WebElement e : linksList) {
        	
        	String linksText = e.getText();
        	String hrefList = e.getAttribute("href"); //web scraping
        	
        	System.out.println(linksText + " : " + hrefList);
        	
        }
        
        
	}

}
