package UITests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class FW_07_HeadLessBrowser {

	public static void main(String[] args) {
					
		/*headless mode: speed is faster
		 * testing is done behind the scene
		 * it wont interrupt my other task
		 * problems:
		 * this is not real time scenario(simulation, end user never user headless)
		 * for complex DOM, lot of navigations script might get failed
		 * 
		 * when to use headless:
		 * linux OS: no GUI: CI/CD/ jenkins
		 */
		ChromeOptions co = new ChromeOptions();
		//co.addArguments("--headless");
		co.addArguments("--incognito"); //incognito mode browser
		
		WebDriver driver = new ChromeDriver(co);
		
		FirefoxOptions fo = new FirefoxOptions();
		fo.addArguments("--headless");
		WebDriver driver1 = new FirefoxDriver(fo);
		// safari does not support headless mode
		
		
		driver.get("https://www.google.com");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		driver.quit();
		

	}

}
