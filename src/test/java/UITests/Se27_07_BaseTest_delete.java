package UITests;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class Se27_07_BaseTest_delete { //this can be deleted. BaseTest covered under base/Se27_BaseTest
	
	protected WebDriver driver;	
	
	
	
	//WebDriver driver;// It is a DEFAULT accessmodifer. And its scope is within the package 
	
	//PROTECTED modifer variables can be accessed from outside of the package.
	//PROTECTED Variables can be accessed within the package and outside of the package. it should be a class
	
	//PUBLIC variables can be accessed any package or class prone to security concerns
	
	//PRIVATE variables can be accessed with in the class
	
	@BeforeTest
	public void setUp() {
		driver = new ChromeDriver();
		//driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	@AfterTest
	public void tearDown() {
		driver.quit();
	}

}
