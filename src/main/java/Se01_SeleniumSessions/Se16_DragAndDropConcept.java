package Se01_SeleniumSessions;

import java.awt.Desktop.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Se16_DragAndDropConcept {
	
	public static WebDriver driver;
	

	public static void main(String[] args) {
		// Drag and drop concept using Actions class
		
		driver = new ChromeDriver();
		
		driver.get("https://jqueryui.com/resources/demos/droppable/default.html");
		
		By sourceElement = By.id("draggable");
		By targetElement = By.id("droppable");
		
		Actions act = new Actions(driver);
		
	/*	act.clickAndHold(driver.findElement(sourceElement))
        .moveToElement(driver.findElement(targetElement))
        .release().build().perform(); */
		
	/*	org.openqa.selenium.interactions.Action dragAndDropAction = act.clickAndHold(driver.findElement(sourceElement))
		            .moveToElement(driver.findElement(targetElement))
		            .release().build(); // can be without build method. release().perform();
		dragAndDropAction.perform(); */
		
		// builder pattern
		//Actions: is a class. used to achieve the builder pattern using method chaining to perform various actions in a sequence
		//Action: is a Interface. build() will return Action(single or composite action)
		
		act.dragAndDrop(driver.findElement(sourceElement), driver.findElement(targetElement)).perform(); //another way of drag and drop action
		
		
	}

}
