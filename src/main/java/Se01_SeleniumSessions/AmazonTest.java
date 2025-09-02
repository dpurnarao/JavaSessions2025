package Se01_SeleniumSessions;

public class AmazonTest {

	public static void main(String[] args) {
		
		Se03_BrowserUtil brUtil = new Se03_BrowserUtil();
		
		brUtil.initDriver("chrome");
		
		brUtil.launchURL("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		String title = brUtil.getPageTitle();
		
		if(title.contains("Account")) {
			
			System.out.println("Title is correct : " + brUtil.getPageTitle());
			
		}
		else {
			System.out.println("Title is not correct");
		}
		
		
		System.out.println(brUtil.getPageUrl());
		
		brUtil.quitBrowser();
		

	}

}
