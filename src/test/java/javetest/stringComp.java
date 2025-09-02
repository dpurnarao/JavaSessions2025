package javetest;

public class stringComp {
	
	/*
	 * 1.True
       2.False == operation will check the reference of the variable , a will be in the string pool, c will be in heap memory while we are creating using new keyword
       3.True equal() will validate the value of variable
	 */

	public static void main(String[] args) {
		
			 String a = "Automation";
			 String b = "Auto" + "mation";
			 String c = new String("Automation");

			 System.out.println(a == b); // ?
			 System.out.println(a == c); // ?
			 System.out.println(a.equals(c)); // ?
			 System.out.println(a.equals(b));
			 
			 System.out.println("a : "+ a);
			 
			 System.out.println("b : "+ b);
			 
			 System.out.println("c:  " + c);
			 
			 
			 String s1 = "naveen";
			 String s2 = s1.replace('n', 'N');
			 
			 System.out.println(s2);
			 String s3 = "NaveeN";
			 System.out.println(s2 == s3);
			 
			 }
			

	}


