package myTests;

import org.testng.annotations.Test;

public class Se27_01_ExpectedExceptionConcept {
	int age;
	
	@Test(expectedExceptions = {ArithmeticException.class, NullPointerException.class})
	public void paymentTest() {
		System.out.println("payment test");
		
		int i=9/0; //ArithmeticException
		
		Se27_01_ExpectedExceptionConcept obj = null; 
		obj.age = 20; //NullPointerException
		
		
		
		
	}

}
