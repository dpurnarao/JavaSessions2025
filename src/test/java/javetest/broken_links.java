package javetest;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class broken_links {
	//how to get broken web links in a web portal using java selenium

	public static void main(String[] args) throws MalformedURLException, IOException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		List<WebElement> links = driver.findElements(By.tagName("a"));
		
		System.out.println("Total links :  " + links.size());
		for(WebElement link : links) {
			String url = link.getAttribute("href");
			
			HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
			
			conn.disconnect();
			
			if (conn.getResponseCode() !=200) {
				
				System.out.println("Http response :   " + conn.getResponseCode());
				System.out.println(url +  "   :    " +  conn.getResponseCode());
			}
		}
		
		

	}

}
