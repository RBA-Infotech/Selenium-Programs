package KeyboardAndMouseEvents;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class MouseHover {
  @Test
  public void testMouseHover() throws InterruptedException {
	  
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://www.ebay.com/");
	  
	  WebElement electonicMenu = driver.findElement(By.linkText("Electronics"));
	  
	  Actions acts = new Actions(driver);
	  acts.moveToElement(electonicMenu).perform();
	  Thread.sleep(3000);
	  
	  driver.findElement(By.linkText("Smartphones and accessories")).click();
  }
}
