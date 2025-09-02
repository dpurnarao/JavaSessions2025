package Se01_SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se14_CustomCssSelector {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
		driver =new ChromeDriver();
		
		
		// CSS: Cascaded Style Sheet
		// CSSSelector is a locator
		
		By.cssSelector("#input-email");
		By.cssSelector("input#input-email"); // similar as above
		By.cssSelector("#id"); // css selector for the id attribute
		By.cssSelector("tag#id");
		By.cssSelector("input#input-email");
		
		//CSS selector for class attribute ....> tag.classname | starts with .
		By.cssSelector(".classname"); // ----> css selector for classname property
		//tag.classname
		By.cssSelector("input.form-control"); /// css selector with calass name and tag name
		// .c1.c2.c3.c4.c5 and so on .cn ...> if there are multiple classes
		
		By.cssSelector(".form-control.private-form__control.login-email"); // multiple class names CSS selector
		By.cssSelector("input.form-control.private-form__control.login-email"); // multiple class names CSS selector
		By.cssSelector("input.login-email");
		
		//id and class attributes combination ... syntax #id.class
		By.cssSelector("#username.login-email"); // this can also be like below
		By.cssSelector(".login-email#username");
		
		By.cssSelector("input.form-control#username.private-form_control.login-email"); // [tag class id class class] combinations
		
		// CSS selector for any othr attributes(other than class and id)
		By.cssSelector("tagname[attribute='value']"); //formula
		By.cssSelector("input[name='email']"); // css selector for name attribute
		
		// input[name='email']") // CSS
		// //input[@name='email']") // XPATH
		
		By.cssSelector("input[name='email']#input-email"); // combination for tag name and id attributes
		By.cssSelector("input#input-email[name='email']");
		
		By.cssSelector("input#input-email[name='email'].form-control"); //// combination for tag name id & class name attributes
		
		//multiple attribute AND OR 
		//tagname[attribute1='value'][attribute2='value'][attribute3='value']
		By.cssSelector("input[name='email'[placeholder='E-Mail Address'][type='text']");
		By.cssSelector("input[name='email'[placeholder='E-Mail Address'][type='text']#input-email");
		
		//text in CSS : NO support for the text in CSS selector
		
		//contains in CSS
		//  tag[attribute *= 'value']
		By.cssSelector("input[placeholder *= 'E-Mail']"); // placeholder contains text E-Mail
		By.cssSelector("input[placeholder *= 'Address']"); // placeholder contains text Address
		
		//starts-with:  in CSS --- tag[attribute ^= 'value']
		By.cssSelector("input[placeholder ^= 'E-Mail']");
		
		//ends-with in CSS : tag[attribute $= 'value']
		By.cssSelector("input[placeholder $= 'Address']");
		
		// traverse Parent to child : 
		// parenttag childtag : direct + indirct child elements
		//  form#hs-login input#username
		
		//parenttag > childtag : direct child elements
		//form#hs-login > div 
		//form#hs-login div
		//select#Form_getForm_Country > option
		By.cssSelector("select#Form_getForm_Country > option");
		
			
		//child to parent : NA - backwards traversing is not allowed with CSS ----- limitation with CSS
		
		//sibling in css: only following-sibling is allowed
		// as backward traversing is not allowed in CSS preceding-sibling traversing is not possible
		
		//following-sibling [ + ]
		// label[for='input-email'] + input   ....> + is immediate sibling
		
		// select#Form_getForm_Country > option[value='Afghanistan'] ~ option ====> here the ~ is to get all the following siblings
		
	/*	driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		//CSS for the footer headings
		List<WebElement> footerList = driver.findElements(By.cssSelector("footer div h5"));
		
		for(WebElement e : footerList ) {
			
			String text = e.getText();
			
			System.out.println(text);
		} */
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		//CSS for footer links
		List<WebElement> footerLinks = driver.findElements(By.cssSelector("footer a"));
		
		for(WebElement e: footerLinks) {
			
			String text = e.getText();
			System.out.println(text);
		}
		
		
	/*	driver.get("https://www.orangehrm.com/en/30-day-free-trial");
		//CSS for country list drop down
		List<WebElement> countryList = driver.findElements(By.cssSelector("select#Form_getForm_Country > option"));
		
		for(WebElement e: countryList ) {
			
			String text = e.getText();
			
			System.out.println(text);
		} */
		
		

	}

}
