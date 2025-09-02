package UITests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Se27_04_LoginTestWithBeforeMethod {
	//AAA - Arrange Act Assert
		//test = only assertion should be mentioned
	//BeforeTest Vs BeforeMethod
		
		WebDriver driver;
		//chrome browser will be launched for every test. in this case 3 time
		
		@BeforeMethod    
		public void setUp() {
			driver = new ChromeDriver();
			driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		}  
		
		@Test
		public void pageTitleTest() {
			driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
			String actualTitle = driver.getTitle();
			System.out.println(actualTitle);
			Assert.assertEquals(actualTitle, "Account Login");
		}
		
		@Test
		public void pageURLtest() {
			String actualURL = driver.getCurrentUrl();
			System.out.println(actualURL);
			Assert.assertTrue(actualURL.contains("index.php?route=account/login"));
			}
		@Test
		public void pageLogoTest() {
			Boolean con =driver.findElement(By.cssSelector("img.img-responsive")).isDisplayed();
			Assert.assertTrue(con);
			
		}
		
		
		@AfterTest
		public void tearDown() {
			driver.quit();
		} 

}
