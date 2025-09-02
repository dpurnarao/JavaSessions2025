package UITests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.Se27_BaseTest;

public class Se27_05_GoogleTest extends Se27_BaseTest {
	// as the GoogleTest extending BaseTest setUp() and tearDown() methods are inherited from BaseTest
	//static WebDriver driver;
	
	@Test(priority=1)
	public void pageTitleTest() {
		//driver.get("https://www.google.com"); WebDriver reference is from BaseTest andd AUT url is invoked from testng.xml file
		String actualTitle = driver.getTitle();
		System.out.println(actualTitle);
		Assert.assertEquals(actualTitle, "Google");
		
	}
	@Test(priority=2)
	public void pageURLTest() {
		String actualURL = driver.getTitle();
		System.out.println(actualURL);
		Assert.assertTrue(actualURL.contains("Google"));
	}

}
