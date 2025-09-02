package Se01_SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se19_03_FileUploadPopUp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.elkrecruitment.com/job/junior-civil-engineer-6/apply?source=glassdoor.co.uk");
		
		WebElement fileChoose = driver.findElement(By.name("job_application[cv]"));
		
		//type = file property should be mandatory
		
		fileChoose.sendKeys("C:/Users/dpurn/Downloads/ResumeTest.docx");

	}

}
