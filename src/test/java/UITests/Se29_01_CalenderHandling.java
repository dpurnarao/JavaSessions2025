package UITests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se29_01_CalenderHandling {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		
		driver.get("http://seleniumpractise.blogspot.com/2016/08/how-to-handle-calendar-in-selenium.html");
		driver.findElement(By.id("datepicker")).click();
		
	/*	//xpath to get title of the calendar
		String actualMonthYear = driver.findElement(By.cssSelector(".ui-datepicker-title")).getText();
		System.out.println(actualMonthYear);
		//xpath for Next button
		//driver.findElement(By.xpath("//span[text()='Next']")).click();
		
		while(!actualMonthYear.equalsIgnoreCase("December 2025")){
			System.out.println("Still waiting ..." + actualMonthYear);
			driver.findElement(By.xpath("//span[text()='Next']")).click();
			actualMonthYear = driver.findElement(By.cssSelector(".ui-datepicker-title")).getText();
			
		}
		System.out.println("Still waiting ..." + actualMonthYear);
		
		//selectDate(day); */
		
		selectFutureDate("February 2026", 28);
	
	}
	
	public static void selectFutureDate(String ExpectedMonthYear, int day) {
		//logic for leap year & non leap year
		//leap year Feb contains 29 days
		//non-leap year Feb contains 28 days
		//logic for 30 days month and 31 days months(check April, June, sept, Nov)
		//ArraList.contains(April) && day>30) return
		
		
		if(ExpectedMonthYear.contains("February") && day >29) {
			System.out.println("wrond day is passed ...please pass the right day for Feb  " + day);
			return;
		}
		
		if(day>31) {
			System.out.println("Wrong day... please pass the correct day.." + day);
		     return;
		}
		if(day<=0) {
			System.out.println("Wrong day... please pass the correct day.." + day);
		     return;
			
		}
		
		String actualMonthYear = driver.findElement(By.cssSelector(".ui-datepicker-title")).getText();
		System.out.println(actualMonthYear);
		
		while(!actualMonthYear.equalsIgnoreCase(ExpectedMonthYear)){
			System.out.println("Still waiting ..." + actualMonthYear);
			driver.findElement(By.xpath("//span[text()='Next']")).click();
			actualMonthYear = driver.findElement(By.cssSelector(".ui-datepicker-title")).getText();
				
			
		}
		
		selectDate(day);
		System.out.println("Date selected is ..." + actualMonthYear + " " + day);
		
		
	}
	
	public static void selectDate(int day) {
		driver.findElement(By.xpath("//a[text()='"+day+"']")).click();
	}

}
