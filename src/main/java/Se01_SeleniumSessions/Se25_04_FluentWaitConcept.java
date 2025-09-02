package Se01_SeleniumSessions;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Se25_04_FluentWaitConcept {
	
	static WebDriver driver;
	
	

	public static void main(String[] args) {
		
		// FluentWait: An implementation of the Wait interface that may have its timeout and polling interval configured on the fly

		 driver = new ChromeDriver();
		 
		 driver.get("https://www.orangehrm.com/30-day-free-trial");
		 By firstName = By.id("Form_getForm_Namemm");
		
		 // wait with fluent wait feature
	/*	 Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
				 .withTimeout(Duration.ofSeconds(10))
				 .pollingEvery(Duration.ofSeconds(2))
				 .ignoring(NoSuchElementException.class)
				 .withMessage("***** Element is not found *******" + firstName);
		 
		 wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).sendKeys("Naveen"); */
		 
		 //Exception in thread "main" org.openqa.selenium.TimeoutException: Expected condition failed:
		 //WebDriverWait with fluent wait
		 WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		 wait.pollingEvery(Duration.ofSeconds(2))
		     .ignoring(NoSuchElementException.class)
		     .ignoring(StaleElementReferenceException.class)
		     .ignoring(ElementNotInteractableException.class)
		     .withMessage("******Element is not found*****" + firstName);
		 wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).sendKeys("Naveen");
				 
		 
		 
	}

}
