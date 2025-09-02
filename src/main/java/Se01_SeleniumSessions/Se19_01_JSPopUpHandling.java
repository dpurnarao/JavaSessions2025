package Se01_SeleniumSessions;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se19_01_JSPopUpHandling {
	
	public static WebDriver driver;
	

	public static void main(String[] args) throws InterruptedException {
		// Handling JavaScript based pop-up
		// JavaScript pop-up is not a WebElement
		// Alert pop-up, Confirmation popup & prompt pop-up
		
		driver = new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
		driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
		
		Alert alert = driver.switchTo().alert();
		String alertMsg = alert.getText();
		System.out.println(alertMsg);
		
		//alert.accept(); // click ok
		alert.dismiss(); // escape or cancel
		
		//2.Confirm
		driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
		
		Alert alertConfirm = driver.switchTo().alert();
		String alertConfirmText = alertConfirm.getText();
		System.out.println(alertConfirmText);
		
	//	alertConfirm.accept();
		Thread.sleep(5000);
		alertConfirm.dismiss();
		
		//Prompt 
		driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
		
		Alert alertPrompt = driver.switchTo().alert();
		String alertPromptText = alertPrompt.getText();
		System.out.println(alertPromptText);
		alertPrompt.sendKeys("Navenn Automationlabs");
		Thread.sleep(5000);
		alertPrompt.accept();
		
		
		
		
	}

}
