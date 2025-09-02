package Se01_SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se15_CSSselectorIndex {
	static WebDriver driver;

	public static void main(String[] args) {
		
		driver =new ChromeDriver();
		//index in CSS
		// select#Form_getForm_Country option --- 233 elements (country list)
		//  https://www.orangehrm.com/en/30-day-free-trial
		// select#Form_getForm_Country option:nth-of-type(n) ---- all elements
		// select#Form_getForm_Country option:nth-of-type(2) --- 2nd index
		// select#Form_getForm_Country option:first-child
		// select#Form_getForm_Country option:last-child
		// select#Form_getForm_Country option:nth-child(10)
		// select#Form_getForm_Country option:nth-last-child(2) --- 2nd from last in the list 549673551
		
		// select#Form_getForm_Country option:nth-child(odd) --- all odd
		// select#Form_getForm_Country option:nth-child(even) --- all even
		// select#Form_getForm_Country option:nth-child(n+4)
		// select#Form_getForm_Country option:nth-child(5n) === every 5th index
		
		/*
		 * Mod in xpath
		 * 10 % 2 == 0 ---- even
		 * 9 % 2 == 1 --- odd
		 *   //select[@id='Form_getForm_Country']/option/[position() mod 2 = 0] --- even
		 *   //select[@id='Form_getForm_Country']/option/[position() mod 2 = 1] --- odd 
		 */
		
		
		//driver.findElement(By.cssSelector("select#Form_getForm_Country option:nth-of-type(230)"));
		/*
		 * comma in CSSselector
		 * 
		 *   input#username ,input#password ,input#remember ,button#loginBtn ---> 4 element locators in a single CSSselector
		 */
	//driver.get("https://app.hubspot.com/login/legacy?loginRedirectUrl=https%3A%2F%2Fapp.hubspot.com%2Fsignup-hubspot%2Fcrm%3Fhubs_signup-cta%3Dlogin-signup-cta%26hubs_signup-url%3Dapp.hubspot.com%252Flogin%26uuid%3Dff7a7c4e-37e9-4e2c-bdf7-1e3357e03635%26step%3Dlanding_page");
	
	driver.get("https://www.amazon.co.uk/");
		int loginImplCount = driver.findElements(By.cssSelector("input#username ,input#password ,input#remember ,button#loginBtn")).size();
	System.out.println(loginImplCount);
	
	if(loginImplCount == 4) {
		System.out.println("login form elements are present  .. ");
	}
	else {
		System.out.println("Fail");
	}
// not functin in CSS
	// exclude search element
// input.form-control:not(input[name='search'])	} 
	
	// input.form-control:not(input[name='search']):not(#input-password) .... inclue password element as well
	// div.navFooterVerticalRow.navAccessibility > div:not(div.navFooterColSpacerInner) ...> css removes the spaces in amzon footers
	
	//  //div[text()='Get to Know Us']/following-sibling::ul//a  ---> // xpath for amazon foooter ...links under footer
	List<WebElement> footerLinks = driver.findElements(By.xpath("//div[text()='Get to Know Us']/following-sibling::ul//a"));
	
	System.out.println(footerLinks.size());
	
	for( WebElement e: footerLinks) {
		String text = e.getText();
		System.out.println(text);
	}

}
}