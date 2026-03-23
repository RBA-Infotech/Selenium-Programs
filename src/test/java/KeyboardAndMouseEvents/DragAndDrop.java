package KeyboardAndMouseEvents;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://webapps.tekstac.com/TicketBooking/HotelBooking.html");
		
		Actions actions = new Actions(driver);
		
		WebElement source = driver.findElement(By.id("myRange"));
	
		Thread.sleep(4000);
		
		actions.dragAndDropBy(source, -170, 0).build().perform();
		
		
	}

}
