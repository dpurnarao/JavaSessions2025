package Se01_SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se07_ElementIsEnabledSelected {
	static WebDriver driver;

	public static void main(String[] args) {
		
		//https://seleniumpractice.blogspot.com/
		
		driver = new ChromeDriver();

		// driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		driver.get("https://omayo.blogspot.com/");
		
		  boolean  f1 = driver.findElement(By.id("but1")).isDisplayed(); // T
		  
		  boolean  f2 = driver.findElement(By.id("but1")).isEnabled(); // F
		  boolean  f3 = driver.findElement(By.id("tb2")).isEnabled(); // F
		  
		  boolean  f4 = driver.findElement(By.id("tb2")).isDisplayed(); //T
		  
		  boolean  f5 = driver.findElement(By.xpath("//input[@value='Car']")).isSelected();
		  
		  driver.findElement(By.xpath("//input[@value='Car']")).click();
		  boolean  f6 = driver.findElement(By.xpath("//input[@value='Car']")).isSelected();
		  
		// //*[@id="HTML33"]/div[1]/input[2]
		
		
		System.out.println(f1);
		System.out.println(f2);
		System.out.println(f3);
		System.out.println(f4);
		System.out.println("f5 : " + f5);
		System.out.println("f6 : " + f6);
		
		

	}

}
