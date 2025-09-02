package Se01_SeleniumSessions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se13_XpathAxis {
	
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		
		driver.get("https://selectorshub.com/xpath-practice-page/");
		
		//Thread.sleep(5000);
		//driver.manage().window().maximize();
		
		//Thread.sleep(5000);
		
		//label[normalize-space()='Yes'] ----> normalizes if there is a space in the property value. immidiate 
		////input[@id='username']/../../../../..   ......> backward traversing in the DOM
		
		// input[@id='username']/parent::div  ----> immediate parent div
		
		//input[@id='username']/ancestor::form ......> traversing to the grandparent node 'form' - child to ancestor
		
		//input[@id='input-firstname']//ancestor::div[@id='content'] ----> traversing from input node to its grandparent node div with id 'content'
		
	//	WebDriverWait wait = new WebDriverWait(driver, 10);
		
		//driver.findElement(By.xpath("//a[text()='Joe.Root']/parent::td/preceding-sibling::td/input[@type='checkbox']")).click();
		//Thread.sleep(3000);
		//driver.findElement(chkBox1).click();
		
		//selectUser("Joe.Root");
		
		//Thread.sleep(3000);
		
		//a[text()='Joe.Root']//ancestor::tr//input[@type='checkbox']   ----> 2nd approach
		//selectUser("Jasmine.Morgan");
		
		
		//get details of Jor.Roots (column details)
		//a[text()='Joe.Root']/parent::td/following-sibling::td
		
	/*	List<WebElement> userDetails = driver.findElements(By.xpath("//a[text()='Joe.Root']/parent::td/following-sibling::td"));
		for(WebElement e: userDetails) {
			String text = e.getText();
			System.out.println(text);
		} */
		
		//getUserDetails("Joe.Root");
		
		System.out.println(getUserDetails("Joe.Root"));

	}
	
	//utility to pass a user
	public static void selectUser(String userName) throws InterruptedException {
		
		//By chkBox1 = By.xpath("//a[text()='"+userName+"']/parent::td/preceding-sibling::td/input[@type='checkbox']")
		
		driver.findElement(By.xpath("//a[text()='"+userName+"']/parent::td/preceding-sibling::td/input[@type='checkbox']")).click();
		
		Thread.sleep(3000);
		
		//driver.findElement(chkBox1).click();
		
		
			}
	public static List<String> getUserDetails(String userName) {
		
		List<WebElement> userDetails = driver.findElements(By.xpath("//a[text()='"+userName+"']/parent::td/following-sibling::td"));
		
		List<String> userDetailsList = new ArrayList<String>();
		
		for(WebElement e: userDetails) {
			String text = e.getText();
			//System.out.println(text);
			userDetailsList.add(text);
			
		}
		return userDetailsList;	
			
	}

}
