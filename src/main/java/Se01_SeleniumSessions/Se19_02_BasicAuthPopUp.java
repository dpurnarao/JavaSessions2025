package Se01_SeleniumSessions;

import org.openqa.selenium.HasAuthentication;
import org.openqa.selenium.UsernameAndPassword;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se19_02_BasicAuthPopUp {

	public static void main(String[] args) {
		// Basic authentication pop-ups
		
		WebDriver driver = new ChromeDriver();
		
		//username & pwd are added in the URL
		//driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
		//authentication pop-ups are not javascript alerts
		// can not switch to authentication pop-ups
		//@ can not be passed in the url two times. For example @admin can not be allowed it is a limitation
		
		//Selenium 4.X:HasAuthenticated interface to solve the limitation
		
		String username = "admin";
		String password = "admin"; //admin@ not allowed
		
		//driver.get("https://"+username+ ":" + pwd + "@" + "the-internet.herokuapp.com/basic_auth"); 
		
		((HasAuthentication)driver).register(() -> new UsernameAndPassword(username, password));
		
		driver.get("https://the-internet.herokuapp.com/basic_auth");
		
		
		

	}

}
