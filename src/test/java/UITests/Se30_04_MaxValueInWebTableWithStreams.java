package UITests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se30_04_MaxValueInWebTableWithStreams {

	public static void main(String[] args) {
		// finding max share price in a webtable using streams
		//streams are orderbased collections
		//streams performance is very slow on big data sets
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.guru99.com/test/web-table-element.php");
		
		List<WebElement> currentPriceList =  driver.findElements(By.xpath("//div[@id='leftcontainer']//table/tbody/tr/td[4]"));
		
		double maxStockPrice = currentPriceList.stream().map(e -> Double.parseDouble(e.getText()))
		   .max(Double :: compareTo).get();
		
		System.out.println("Highest stock price is ...." + maxStockPrice);

	}

}
