package myTests;

import org.testng.annotations.Test;

public class Se26_02_PriorityTest {
	
	//if the priority is not specified then its priority default zero i.e it will be executed first
	//if the two tests given the same priority then the tests are executed bases on the alphabetical order
	
	@Test(priority=1)
	public void searchTest() {
		System.out.println("Search test");
	}
	@Test(priority=3)
	public void cartTest() {
		System.out.println("Cart Test");
	}
	@Test(priority=2)
	public void paymentTest() {
		System.out.println("Payment Test");
	}
	@Test(priority=5)
	public void Atest() {
		System.out.println("A test" );
	}
	@Test(priority=4)
	public void Btest() {
		System.out.println("B test");
	}
	@Test
	public void Ctest() {
		System.out.println("C test");
	}

}
