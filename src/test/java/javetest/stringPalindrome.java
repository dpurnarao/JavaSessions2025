package javetest;

public class stringPalindrome {

	public static void main(String[] args) {
		String str = "Krishna";
		
		String reversered ="";
		System.out.println("length of the string ...   " + str.length());
		
		for(int i=str.length()-1;i>=0;i--) {
			System.out.println(" i =  " + i);
			System.out.println("Value of reversered    " + reversered);
			
			System.out.println(reversered += str.charAt(i));
			
		}
		
		if(str.equals(reversered)) {
			System.out.println(str + "    is Palindrome");
		}
		else {
			System.out.println(str + " is not Palindrom");
		}

	}

}
