package Se01_SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se07_SendKeysWithCharSequence {

	public static void main(String[] args) {
		//charSequence is an interface(charSequence...). It implements String, StringBuilder & String Buffer
		
		WebDriver driver = new ChromeDriver();

		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		String name = "naveen";
		StringBuilder sb = new StringBuilder("Automation");
		StringBuffer sf = new StringBuffer("Labs");
		String lastName = null; // nullpointer exception
		
		driver.findElement(By.id("input-email")).sendKeys(name, " ", sb, " ", sf, " ", "Selenium");
		

	}

}
