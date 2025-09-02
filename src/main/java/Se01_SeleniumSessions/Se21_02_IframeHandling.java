package Se01_SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se21_02_IframeHandling {

	public static void main(String[] args) throws InterruptedException {
		// iFrame handling
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.formsite.com/templates/registration-form-templates/vehicle-registration-form/");
		
		// div#imageTemplateContainer : CSS selector with the ID property. "#" for the ID property
		//div.details__form-image : CSS selector with the CLASS attribute. " . " for the CLASS attribute
		//input[name='RESULT_TextField-1'] : CSS selector for the NAME attribute
		
		Thread.sleep(1500);
		//click on the iFrame image
		driver.findElement(By.cssSelector("div#imageTemplateContainer")).click(); //CSS selector for the ID property
		Thread.sleep(1500);
		
		//identify Iframe and switch the webdriver focus/control to iFrame
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@id,'frame-one')]")));
		
		//before switching to iFrame: NoSuchElememntException will occur if the webDriver focus/control not switched to the iFrame
		driver.findElement(By.cssSelector("input#RESULT_TextField-1")).sendKeys("Naveen Automation");
		
		driver.findElement(By.id("RESULT_TextField-3")).sendKeys("Belfast");
		
		driver.findElement(By.id("RESULT_TextField-4")).sendKeys("07222025");
		
		driver.findElement(By.xpath("//select/option[text()='Texas']")).click();
		
		//switch back to main webpage from the iFrame
		driver.switchTo().defaultContent();
		
		//h3[contains(text(),'Vehicle Registration Form')] // nosuchElementException will occur if the drivernot switched to defaultweb page
		String text = driver.findElement(By.cssSelector("h3.details__form-preview-title")).getText();
		System.out.println(text);
		
		int iFrameCount = driver.findElements(By.tagName("iframe")).size();
		System.out.println("iFrame count :  " + iFrameCount);
		

	}

}
