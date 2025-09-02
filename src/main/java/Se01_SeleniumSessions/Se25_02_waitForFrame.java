package Se01_SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se25_02_waitForFrame {
	static WebDriver driver;

	public static void main(String[] args) {

      driver = new ChromeDriver();
      
      driver.get("http://www.londonfreelance.org/courses/frames/index.html");
      
      //By title = By.xpath("//h2[text()='Title bar ']");
     By frameLocator = By.name("main");
     //By frameTitle = By.tagName("h2");
     
    // driver.switchTo().frame(driver.findElement(frameLocator));
      
      ElementUtil elUtil = new ElementUtil(driver);
      elUtil.waitForFrameUsingLocatorAndSwitchToIt(frameLocator, 5);//switches to the frame
      
      String header = driver.findElement(By.tagName("h2")).getText();
      System.out.println(header);

	}

}
