package myTests;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Se26_01_TestNGFeatures {
	//TestNG does not needed main method.. it runs based on annotations @Test
	//which one executed first... Alphabetical order
	/*
	BeforeSuite ... connect with data base
	BeforeTest- createUser
	BeforeClass - openBrowser
	     BeforeMethod - loginToApp
	     Cart test
	     AfterMethod -- Logout
	     
	      BeforeMethod - loginToApp
	      Paymentt test
	      AfterMethod -- Logout
	      
	      BeforeMethod - loginToApp
	      Search test
	      AfterMethod -- Logout
	      
	AfterClass --- CloseBrowser
	AfterTest --- deleterUser
	AfterSuite ....disconnect with DB
	
	 */
	
	@BeforeSuite //1
	public void connectWithDB() {
		
		System.out.println("BeforeSuite ... connect with data base");
		
	}
	@BeforeSuite //1
	public void connectWithAPI() {
		
		System.out.println("BeforeSuite ... connect with API");
		
	}
	
	@BeforeTest //2
	public void createUser() {
		System.out.println("BeforeTest- createUser");
	}
	
	@BeforeClass //3
	public void openBrowser() {
		System.out.println("BeforeClass - openBrowser");
		
	}
	@BeforeMethod // 4 //7 //10 (BeforeMethod will run prior to running a @Test
	public void loginToApp() {
		System.out.println("BeforeMethod - loginToApp");
	}
	@BeforeMethod // 4 //7 //10 (BeforeMethod will run prior to running a @Test
	public void clearCache() {
		System.out.println("BeforeMethod - Clear cache");
	}
	
	@Test //10
	public void searchTest() {
		System.out.println("Search test");
	}
	@Test  //5
	public void cartTest() {
		System.out.println("Cart test");
	}
	@Test //8
	public void paymentTest() {
		System.out.println("Paymentt test");
	}
	
	@AfterMethod //6 //9 //12
	public void logOut() {
		System.out.println("AfterMethod -- Logout");
	}
	@AfterClass //13
	public void closeBrowser() {
		System.out.println("AfterClass --- CloseBrowser");
	}
	@AfterTest //14
	public void deleteUser() {
		System.out.println("AfterTest --- deleterUser");
	}
	@AfterSuite//15
	public void disconnectWithDB() {
		System.out.println("AfterSuite ....disconnect with DB");
	}

}
