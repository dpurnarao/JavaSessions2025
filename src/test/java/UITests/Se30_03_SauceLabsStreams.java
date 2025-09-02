package UITests;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se30_03_SauceLabsStreams {
	// collect list and find minimum and maximum price from the list

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.saucedemo.com/inventory.html");
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		
		List<WebElement> prices = driver.findElements(By.cssSelector("div.inventory_item_price"));
		
		prices.stream().forEach(e -> System.out.println(e.getText()));
		
		System.out.println("***********************************");
		
		//Collect and find the maximum and minimum price from the price list
		//transformation
		List<Double> prices_descending_sorted = prices.stream()
				      .map(e -> Double.parseDouble(e.getText().substring(1)))
		                  .sorted(Comparator.reverseOrder())
                             .collect(Collectors.toList());
		System.out.println(prices_descending_sorted);
		
		double max_price = prices_descending_sorted.get(0);
		System.out.println("Max price from the list ...." + max_price);
		
		double minimum_price = prices_descending_sorted.get(prices_descending_sorted.size()-1);
		System.out.println("Min price from the list ...." + minimum_price);
		
		//first price and the last price in the list
		
		double firstPrice = prices.stream().map(e -> Double.parseDouble(e.getText()
				                .substring(1)))
				                   .findFirst()
				                      .get();
		System.out.println("First price in the list---" + firstPrice);
		
		double lastPrice = prices.stream().map(e -> Double.parseDouble(e.getText()
                                    .substring(1)))
		                              .reduce((first, second) ->second).get();
		System.out.println("Last price in the list ----" + lastPrice);
		
		//another way getting max and min price from the list
		double maxprice = prices.stream().map(e -> Double.parseDouble(e.getText().substring(1))).max(Double :: compareTo).get();
	    System.out.println("maxpPrice .................." + maxprice);
	    
	    double minprice = prices.stream().map(e ->Double.parseDouble(e.getText().substring(1)))
	                     .min(Double :: compareTo).get();
	    System.out.println("minprice ......" + minprice);
		
		

	}
	

}
