package Se01_SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se21_01_FrameHandle {

	public static void main(String[] args) {
		// how to handle frames
		//there are two types: frame(deprecated and iframe (w3c)
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.londonfreelance.org/courses/frames/index.html");
		
		int frameCount = driver.findElements(By.tagName("frame")).size();
		System.out.println("frame count :  " + frameCount);
		
		//driver.switchTo().frame(2); //frame index 0, 1, 2
		//driver.switchTo().frame("main"); // name or id of the frame
		
		driver.switchTo().frame(driver.findElement(By.name("main"))); //frame based webelement:xpath, cssSelector, name, id etc...
		
		String header = driver.findElement(By.tagName("h2")).getText();//NoSuchElemenntException because the header element is inside the frame
		
		System.out.println(header);
		
	}

}
