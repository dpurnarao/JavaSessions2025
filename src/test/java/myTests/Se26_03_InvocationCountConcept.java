package myTests;

import org.testng.annotations.Test;

public class Se26_03_InvocationCountConcept {
	//invocationCount runs a test x times. suppose the following test cases runs 10 time
	
	
	@Test(invocationCount=10, priority=1)
	public void paymentTest() {
		System.out.println("Payment test --- invocation count");
	}
	
	@Test(invocationCount=5, priority=2)
	public void cartTest() {
		System.out.println("Cart test --- invocationCount");
	}

}
