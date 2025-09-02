package UITests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.Se27_BaseTest;

public class Se27_03_LoginTest extends Se27_BaseTest {
	
	// as the LoginTest extending BaseTest setUp() & tearDown() are inherited from BaseTest
	//AAA - Arrange Act Assert
	//test = only assertion should be mentioned
	
	//WebDriver driver;
	//chrome browser will be launched only once and three test executed
/*	@BeforeTest  this method is inherited from BaseTest
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	} */
	
	//// as the LoginTest extending BaseTest setUp() & tearDown() are inherited from BaseTest
	@Test(priority=1)
	public void pageTitleTest() {
		
		//WebDriver reference is from BaseTest andd AUT url is invoked from testng.xml file
		//driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		String actualTitle = driver.getTitle();
		System.out.println(actualTitle);
		Assert.assertEquals(actualTitle, "Account Login");
	}
	
	@Test(priority=2)
	public void pageURLtest() {
		String actualURL = driver.getCurrentUrl();
		System.out.println(actualURL);
		Assert.assertTrue(actualURL.contains("index.php?route=account/login"));
		}
	@Test(priority=3)
	public void pageLogoTest() {
		Boolean con =driver.findElement(By.cssSelector("img.img-responsive")).isDisplayed();
		Assert.assertTrue(con);
		
	}
	
/*	@AfterTest   this method inherited from BaseTest
	public void tearDown() {
		driver.quit();
	} */
	

}
