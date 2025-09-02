package UITests;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se30_01_FlipkartStreams {
	

	public static void main(String[] args) {
		// Java streams
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		
		List<WebElement> linksList = driver.findElements(By.tagName("a"));
		
		System.out.println("Total links : " + linksList.size());
		
		// find number of links and display the links using for loop
	/*	for(int i=0; i<linksList.size();i++) {
			
			String listText = linksList.get(i).getText();
			System.out.println("Link text  " + i + " :   " +  listText);
		} 
		
		
		// another way to find the webelements list
		int i =0;
		int count=0;
		for(WebElement e : linksList) {
			
			String listText = e.getText();
			
			//System.out.println(listText);
			
			if(listText.length() !=0) {
				
				System.out.println(count + " :  " + listText);
				i=1+i;
				
			}
			count ++;
	
		}
		System.out.println(" links available :   " + i);
		
         int brokenLinks = linksList.size() - i;
		
		System.out.println(" broken links : " + brokenLinks);
		
		int totalWebLinks = brokenLinks + i;
		System.out.println("Total  = broken + available links: " + totalWebLinks);
		*/
		//lambda expression to get printed the list of webElemnts
	//	linksList.stream().forEach(e ->System.out.println(e.getText()));
		
		//applying filters on a listof elements
	/*	linksList
		   .stream()
		      .filter(e -> !e.getText().isEmpty())
		           .filter(e -> e.getText().startsWith("Flipkart"))
		               .forEach(e -> System.out.println(e.getText())); */
		
       // debugging is hard
		//use with limited data. slow comparitively for loop or for each loop
		
		//adding the list to ArrayList.Constructs an empty list with an initial capacity of ten
	/*	List<String> flipkartList = new ArrayList<String>();
		
		linksList.stream()
		           .filter(e -> !e.getText().isEmpty())
		               .filter(e -> e.getText().startsWith("Flipkart"))
		                   .forEach(e -> flipkartList.add(e.getText()));
		System.out.println(flipkartList); */
		
		//using collector method		
		List<String> flipkartList = new ArrayList<String>();
		
		List<WebElement> flipkartElementList = linksList.stream()
		
        .filter(e -> !e.getText().isEmpty())
            .filter(e -> e.getText().startsWith("Flipkart"))
              .collect(Collectors.toList());
		
		flipkartElementList.forEach(e -> flipkartList.add(e.getText()));
		System.out.println(flipkartList);
		
		
	}

}
