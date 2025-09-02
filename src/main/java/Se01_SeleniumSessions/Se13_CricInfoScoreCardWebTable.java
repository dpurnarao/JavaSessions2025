package Se01_SeleniumSessions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Se13_CricInfoScoreCardWebTable {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		driver.get("https://www.espncricinfo.com/series/the-hundred-men-s-competition-2024-1417778/manchester-originals-men-vs-oval-invincibles-men-18th-match-1417807/full-scorecard");
		
		//driver.findElement(By.xpath("//div/button[text()='I Accept']")).click();
		
		//String wkTakerName = driver.findElement(By.xpath("//span[text()='Dawid Malan']/ancestor::td/following-sibling::td/span")).getText();
		
		//System.out.println(wkTakerName);
   
		String wtName = getWicketTakerName("Dawid Malan");
		//System.out.println(wtName);
		
		//System.out.println(getWicketTakerName("Jordan Cox"));
		
		//span[text()='c Madsen b Sikandar Raza']/ancestor::td/following-sibling::td[contains(@class,'ds-text-right')]
	/*	List<WebElement> scoreList =
		driver.findElements(By.xpath("//span[text()='c Madsen b Sikandar Raza']/ancestor::td/following-sibling::td[contains(@class,'ds-text-right')]"));
		
		for ( WebElement e : scoreList) {
			String text = e.getText();
			//System.out.println(text);
		} */
		
		//System.out.println(getPlayerScoreCard("Dawid Malan"));
		
		//span[text()='Fazalhaq Farooqi']//ancestor::td/following-sibling::td
	/*	List<WebElement> bowlerScoreList = driver.findElements(By.xpath("//span[text()='Fazalhaq Farooqi']//ancestor::td/following-sibling::td"));
		
		
		for(WebElement e: bowlerScoreList) {
			String score = e.getText();
			System.out.println(score);
		} */
		
		
		System.out.println("Fazalhaq Farooqi : " + getBowlerScore("Fazalhaq Farooqi"));
		System.out.println("Usama Mir : " + getBowlerScore("Usama Mir"));

	}
	
	public static String getWicketTakerName(String playerName ) {
		
		return driver.findElement(By.xpath("//span[text()='"+playerName+"']/ancestor::td/following-sibling::td/span")).getText();
		
	}
	
	public static List<String> getPlayerScoreCard(String playerName) {
		List<WebElement> scoreList =	
driver.findElements(By.xpath("//span[text()='"+playerName+"']/ancestor::td/following-sibling::td[contains(@class,'ds-text-right')]"));
		
		List<String> scoreCardList = new ArrayList<String>();
		
		for ( WebElement e : scoreList) {
			String text = e.getText();
			//System.out.println(text);
			scoreCardList.add(text);
	     }
		return scoreCardList;
	
	}	
	
	public static List<String> getBowlerScore(String playerName) {
		
		List<WebElement> bowlerScoreList = 
				driver.findElements(By.xpath("//span[text()='"+playerName+"']//ancestor::td/following-sibling::td"));
		
		List<String> BowScoreCardList = new ArrayList<String>();
		
		for( WebElement e: bowlerScoreList ) {
			
			String text = e.getText();
			BowScoreCardList.add(text);
			
		 }
		return BowScoreCardList;
		
	}
	

}
