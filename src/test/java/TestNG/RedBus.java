package TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.testng.Assert.*;
import org.testng.annotations.Test;

public class RedBus {
  
	@Test
  public void launchRedbusTest() {
	
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.redbus.com/"); // https://www.flipkart.com/ https://www.redbus.com/
		driver.manage().window().maximize();

		String expResult = "Book Bus Tickets Online with redBus! ";
		String actResult = driver.getTitle();
		
		assertEquals(actResult, expResult);
		
		driver.close();
  }
}
