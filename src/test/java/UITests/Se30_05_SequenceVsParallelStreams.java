package UITests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se30_05_SequenceVsParallelStreams {

	public static void main(String[] args) {
		// Sequence streams Vs Parallel streams
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		
		List<WebElement> linksList = driver.findElements(By.tagName("a"));
		
		//1.Sequence Stream
		long startTime = System.currentTimeMillis();
		
	/*	 linksList.stream().forEach(e -> System.out.println(e.getText()));
		 
		 long endTime = System.currentTimeMillis();
		 
		 System.out.println("Time taken :  " + endTime  + "   -   " +  startTime +  "   =   "  + (endTime - startTime) ); //25822 */
		 
		 //parallel stream
		 linksList.parallelStream().forEach(e -> System.out.println(e.getText()));
		 long endTime = System.currentTimeMillis();
		 
		 System.out.println("Time taken :  " + endTime  + "   -   " +  startTime +  "   =   "  + (endTime - startTime) );
		 
		
		

	}

}
