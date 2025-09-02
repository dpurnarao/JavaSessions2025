package Se01_SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.openqa.selenium.support.locators.RelativeLocator.with;

public class RelativeLocatorsWithLabels {

	static WebDriver driver;
	public static void main(String[] args) {
		
		driver =new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
/*		WebElement emailLabel = driver.findElement(By.xpath("//label[text()='E-Mail Address']"));
		//driver.findElement(with(By.id("input-email")).below(emailLabel)).sendKeys("test@gmail.com");
		
		WebElement passwordLabel = driver.findElement(By.xpath("//label[text()='Password']"));
		driver.findElement(with(By.id("input-email")).below(emailLabel).above(passwordLabel)).sendKeys("test2@gmail.com");
		
		*/
		
		WebElement firstName = driver.findElement(By.xpath("//label[text()='First Name']"));
		driver.findElement(with(By.id("input-firstname")).toRightOf(firstName)).sendKeys("Purna");
		
		WebElement lastName = driver.findElement(By.xpath("//label[text()='Last Name']"));
		driver.findElement(with(By.id("input-lastname")).toRightOf(lastName)).sendKeys("Davuluri");
		
		WebElement chkBox = driver.findElement(By.xpath("//input[@name='agree']"));
		
		WebElement pp = driver.findElement(By.xpath("//b[text()='Privacy Policy']"));
		
		String text1 = driver.findElement(with(By.tagName("b")).toLeftOf(chkBox)).getText();
		
		System.out.println(text1);
		
		String text2 = driver.findElement(with(By.xpath("//div[text()='I have read and agree to the ']")).toLeftOf(chkBox).toLeftOf(pp)).getText();
		
		System.out.println(text2);
				
				
				
			//	String aqi = driver.findElement(with(By.tagName("p")).toRightOf(ele)).getText();

	}

}
