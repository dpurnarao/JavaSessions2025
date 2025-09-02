package Se01_SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se21_03_NestedFrameHandle {

	public static void main(String[] args) throws InterruptedException {
		// handling nested iframes
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https:/selectorshub.com/iframe-scenario");
		
		Thread.sleep(1500);
		
		
		//webdriver control switches from frame 1 -> frame 2 ->frame 3
		//driver.switchTo().frame("pact1").switchTo().frame("pact2").switchTo().frame("pact3").findElement(By.id("glaf")).sendKeys("selenium");
		
		// frame 1 -> frame 2 -> frame 3 then to frame 1 and edit value
		driver.switchTo().frame("pact1").
		          switchTo().frame("pact2") 
		                .switchTo().frame("pact3")
		                    .switchTo().parentFrame()
		                        .findElement(By.id("inp_val"))
		                             .sendKeys("value in frame 1");
		
		int iFrameCount = driver.findElements(By.tagName("iframe")).size();
		
		System.out.println("IframeCount =  " +iFrameCount);
		
		driver.switchTo().frame("pact1"); // frame 1
		driver.findElement(By.id("inp_val")).sendKeys("Testing");
		
		driver.switchTo().frame("pact2"); //frame 2
		driver.findElement(By.id("jex")).sendKeys("Automation");
		
		driver.switchTo().frame("pact3"); //frame 3
		driver.findElement(By.id("glaf")).sendKeys("Good package");
		
		driver.switchTo().parentFrame(); // switching from frame 3 to frame 2
		driver.findElement(By.id("jex")).sendKeys("   ** Selenium");
		
		driver.switchTo().parentFrame();// switching from frame 2 to frame 1
		driver.findElement(By.id("inp_val")).sendKeys("  ** with passion  ");
		
		// switching from frame to the main web page(coming out of the iFrame)
		driver.switchTo().defaultContent();
		//driver.switchTo().parentFrame(); //can be swithed from Frame 1 to webpabe
		String header = driver.findElement(By.tagName("h3")).getText();
		System.out.println(header);
		
		/*
		 * Webdriver switching sequence from  webpage to frame
		 * webpage --> frame 1 -> frame 2 --> frame 3
		 * 
		 * can not swtch the web driver from frame 2 to the webpage(main page)
		 */

	}

}
