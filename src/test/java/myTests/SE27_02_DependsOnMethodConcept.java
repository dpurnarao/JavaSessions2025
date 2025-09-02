package myTests;

import org.testng.annotations.Test;

// AAA: Arrange Act Assert
public class SE27_02_DependsOnMethodConcept {
	
	@Test
	public void loginTest() {
		System.out.println("Login test...");
		int i = 9/0;
	}
	
	@Test(dependsOnMethods="loginTest")
	public void homePageTest() {
		System.out.println("Home page test...");
	}
	
	@Test(dependsOnMethods = "homePageTest")
	public void searchTest() {
		System.out.println("Search Test ...");
	}

}
