package KeyboardAndMouseEvents;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseDragAndDrop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		
		//Open toosqa.com
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/droppable/"); 
		
		WebElement from = driver.findElement(By.id("draggable"));
		 
		WebElement to = driver.findElement(By.id("droppable"));	 
		
//		JavascriptExecutor jse = (JavascriptExecutor)driver;
//		// to scroll down by particular pixel
//		jse.executeScript("window.scrollBy(0,600)");  // (200,0)
//		

		System.out.println("Text before drag and drop: " + driver.findElement(By.xpath("//*[@id=\"droppable\"]")).getText());
		Thread.sleep(4000);		
		
		// Perform drag and drop
		Actions acts = new Actions(driver);
		acts.dragAndDrop(from, to).build().perform();

		System.out.println("Text after drag and drop: " + driver.findElement(By.xpath("//*[@id=\"droppable\"]")).getText());
	
	}

	
	static void wait(int msec) {
		try {
			Thread.sleep(msec);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
