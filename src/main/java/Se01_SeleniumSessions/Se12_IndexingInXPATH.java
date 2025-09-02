package Se01_SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se12_IndexingInXPATH {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
		/*Indexing in XPATH ----> capture group OR collection group then apply the index
		 * (//a[text()='Forgotten Password'])[1] ---> within brackets are called captured group OR collection group
		 * (//input[@class='form-control'])[1] ---> locates index 1th  element from the 6 elements index
		 * //input[@class='form-control'])[position()=1] ...> it is also same as above...locate first position in the index
		 * (//input[@class='form-control'])[last()] ---> last() : last function points to the last element in the index
		 * (//input[@class='form-control'])[position()=last()] ....>it is same as above)
		 * (//input[@class='form-control'])[last()-4] ---> points to the 4th element from the last index
		 * //input[@class='form-control'])[last()-1] ---> points to the 2nd element from the last index
		 * ((//div[@class='navFooterVerticalRow navAccessibility']/div[@class='navFooterLinkCol navAccessibility'])[last()]//a)[last()]
		 * 
		 * 
		 */
		
		    driver = new ChromeDriver();
			
			//driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
			//driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		    
		    driver.get("https://www.amazon.in/ref=cs_404_link");
		    
			//Capture group OR Collection group
			// driver.findElement(By.xpath("(//a[text()='Forgotten Password'])[1]")).click(); indexing is  [1]
			
		  // driver.findElement(By.xpath("(//input[@class='form-control'])[1]")).sendKeys("Krishna");
		   
		  // driver.findElement(By.xpath("(//input[@class='form-control'])[last()]")).sendKeys("Krishna");
			//driver.findElement(By.xpath("(//input[@class='form-control'])[last()]")).sendKeys("Krishna");
			
			//driver.findElement(By.xpath("(//input[@class='form-control'])[last()-1]")).sendKeys("Krishna");
			
		    //amazon Help link from the footers list
			WebElement help = driver.findElement(By.xpath("((//div[@class='navFooterVerticalRow navAccessibility']/div[@class='navFooterLinkCol navAccessibility'])[last()]//a)[last()]"));
		System.out.println(help.getText());
			help.click();
			
			//XPATH for Amazon footer link: Amazon App download
			//((//div[@class='navFooterVerticalRow navAccessibility']/div[@class='navFooterLinkCol navAccessibility'])[last()]//a)[last()-1]  
			//((//div[@class='navFooterVerticalRow navAccessibility']/div[@class='navFooterLinkCol navAccessibility'])[last()]//a)[last()-3]
			
			//XPATH for Amazon careers link on footers
			//((//div[@class='navFooterVerticalRow navAccessibility']/div[@class='navFooterLinkCol navAccessibility'])[1]//a)[2]
			
			//XPATH for Newsletter : https://naveenautomationlabs.com/opencart/index.php?route=account/register
			//(//div[@class='list-group']/a)[last()]
			//(//div[@class='list-group']/a)[1]  .....> xpath for login
			
			
	}

}
