package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class Se27_BaseTest {
	
protected WebDriver driver;	
	
	//WebDriver driver;// It is a DEFAULT accessmodifer. And its scope is within the package 
	
	//PROTECTED modifier variables can be accessed from outside of the package.
	//PROTECTED Variables can be accessed within the package and outside of the package. it should be a class
    //PROTECTED is a version of PUBLIC restricted only to subclasses/child classes
	
	//PUBLIC variables can be accessed any package or class prone to security concerns
	
	//PRIVATE variables can be accessed with in the class
	
   //@Parameters annotation reads the url and browser from testng.xml...test->baseTest->testng.xml
    @Parameters({"url", "browser"})
	@BeforeTest  // browser is launched
	//public void setUp(@Optional("https://www.google.com") String url, @Optional("chrome") String browserName)
	public void setUp( String url, String browserName) {
    	System.out.println("Browser is ...   " + browserName);
    	
    	switch(browserName.toLowerCase().trim()) {
    	case "chrome":
    		driver = new ChromeDriver();
    		break;
    	case "firefox":
    		driver = new FirefoxDriver();
    		break;
    	case "edge":
    		driver = new EdgeDriver();
    		break;
    	case "safari":
    		driver = new SafariDriver();
    		break;
    	default:
    		System.out.println("Please supply the right browser...." + browserName);
    		throw new IllegalArgumentException("Wrong Browser..." + browserName);
    	    
    	
    	}
    	
		//driver = new ChromeDriver();
		//driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(url);
	}
	
	@AfterTest
	public void tearDown() {
		driver.quit();
	}


}
