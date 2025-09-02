package Se01_SeleniumSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se04_QuitVsClose {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		System.out.println("Title of the web page ... " + driver.getTitle());
		
		driver.quit(); //session ID is NULL
		
		//driver.close(); // invalid session ID / driver session expired
		
		 //Exception in thread "main" org.openqa.selenium.NoSuchSessionException: Session ID is null. Using WebDriver after calling quit()?
		
		/* driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart");
		
		System.out.println(driver.getTitle());
		
		driver.close(); */
		
		

	}

}
