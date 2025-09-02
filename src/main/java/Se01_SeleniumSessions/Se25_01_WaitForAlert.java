package Se01_SeleniumSessions;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Se25_01_WaitForAlert {
	
	static WebDriver driver;

	public static void main(String[] args) {

    driver = new ChromeDriver();
    
    driver.get("https://the-internet.herokuapp.com/javascript_alerts");
    
    driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
    
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    
  //Alert alert = driver.switchTo().alert(); alertIsPresent() performs this action
    Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        
    System.out.println(alert.getText());
    alert.accept();
   
	}
	
	public static Alert waitForAlertAndSwitchToAlert(int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		return wait.until(ExpectedConditions.alertIsPresent()); // returns Alert
		
	}
	
	public static String getAlertText(int timeOut) {
		return waitForAlertAndSwitchToAlert(timeOut).getText();
	}
	
	public static void acceptAlert(int timeOut) {
		waitForAlertAndSwitchToAlert(timeOut).accept();
	}
	
	public static void dismissAlert(int timeOut) {
		waitForAlertAndSwitchToAlert(timeOut).dismiss();
	}
	
	public static void enterValueOnAlert(int timeOut, String value) {
		waitForAlertAndSwitchToAlert(timeOut).sendKeys(value);
	}
	
	// wait for frame
	public void waitForFrameUsingLocatorAndSwitchToIt(By frameLocator, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameLocator));
	}

}
