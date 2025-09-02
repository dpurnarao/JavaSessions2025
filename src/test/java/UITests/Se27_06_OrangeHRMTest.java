package UITests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.Se27_BaseTest;

public class Se27_06_OrangeHRMTest extends Se27_BaseTest {
	//As the orangeHRMTest extending BaseTest; WebDriver, setUp & tearDown methods are inherited from BaseClass which is a parent class

	@Test(priority=1)
	public void pageTitleTest() {
		
		//WebDriver reference is from BaseTest andd AUT url is invoked from testng.xml file
		//driver.get("https://www.orangehrm.com/30-day-free-trial");
		String actualTitle = driver.getTitle();
		System.out.println(actualTitle);
		Assert.assertEquals(actualTitle, "30-Day Advanced Free Trial | HR Software | HRMS | OrangeHRM");
	}
	@Test(priority=2)
	public void pageURLTest() {
		String actualURL = driver.getCurrentUrl();
		System.out.println(actualURL);
		Assert.assertTrue(actualURL.contains("30-day-free-trial"));
	}
	
}
