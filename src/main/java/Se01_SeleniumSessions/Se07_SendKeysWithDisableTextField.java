package Se01_SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se07_SendKeysWithDisableTextField {

	public static void main(String[] args) {
		// https://seleniumpractice.blogspot.com/2016/09/how-to-work-with-disable-textbox-or.html
		
		WebDriver driver = new ChromeDriver();

		driver.get("https://omayo.blogspot.com/");
		
		driver.findElement(By.id("but1")).sendKeys("test");
		//ElementNotInteractable Exception --- if the webElement is disabled
			

	}

}
