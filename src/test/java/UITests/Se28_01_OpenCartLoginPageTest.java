package UITests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.Se27_BaseTest;

public class Se28_01_OpenCartLoginPageTest extends Se27_BaseTest {
	
	//driver is coming from BaseTest. BaseTest gets the url from testng.xml
	/*
	 * Data driven approach: fetch the test data from data provides: testng dataprovider, Excel, csv, json etc..
	 * parameterization of test cases. (There is no data-driven approach)
	 */
	
/*	@Test
	public void searchTest() {
		
		driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys("macbook");
		//driver.findElement(By.cssSelector("input[name='search']")).sendKeys("macbook");
		//driver.findElement(By.cssSelector("div#search button")).click();
		driver.findElement(By.xpath("//button[@type='button' and contains(@class,'btn-default')]")).click();
		
		driver.findElement(By.linkText("MacBook Pro")).click();
		String header = driver.findElement(By.tagName("h1")).getText();
		System.out.println(header);
		
		Assert.assertEquals(header, "MacBook Pro");
		
		//button[@type='button' and contains(@class,'btn-default')]
		
	} */ // that above hardcoded method can be improved with data-driven approach like below
	
	@DataProvider  //Marks a method as supplying data for a test method.
	public Object[][] getSearchData(){
		
		return new Object [][] {
			{"macbook", "MacBook Pro"},
			{"imac", "iMac"},
			{"samsung", "Samsung Galaxy Tab 10.1"},
			{"samsung", "Samsung SyncMaster 941BW"}
		};
		
	}
	
	@Test(dataProvider = "getSearchData") //The name of the data provider 
       public void searchTest(String searchKey, String productName) {
		driver.findElement(By.xpath("//input[@placeholder='Search']")).clear();
		
		driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys(searchKey);			
		
		driver.findElement(By.xpath("//button[@type='button' and contains(@class,'btn-default')]")).click();
		
		driver.findElement(By.linkText(productName)).click();
		String header = driver.findElement(By.tagName("h1")).getText();
		System.out.println(header);
		
		Assert.assertEquals(header, productName);		
		
		
	}

	
}
