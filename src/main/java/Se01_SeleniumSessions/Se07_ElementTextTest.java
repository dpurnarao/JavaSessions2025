package Se01_SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se07_ElementTextTest {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();

		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		By header = By.tagName("h2");
		By para = By.xpath("//*[@id=\"content\"]/div/div[1]/div/p[2]");
		By forgotPwdLink = By.linkText("Forgotten Password");
		By footerHeader = By.tagName("h5");
		
		ElementUtil eleUtil = new ElementUtil(driver);
		
		String m1 = eleUtil.doGetElementText(header);
		String m2 = eleUtil.doGetElementText(para);
		String m3 = eleUtil.doGetElementText(forgotPwdLink);
		String m4 = eleUtil.doGetElementText(footerHeader);
		
		System.out.println(m1);
		System.out.println(m2);
		System.out.println(m3);
		System.out.println(m4);
		
	}

}
