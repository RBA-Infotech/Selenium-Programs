package JavaScript;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ScrollDownNike {
  @Test
  public void testScrollDown() throws InterruptedException {
	  
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://www.nike.com/in/w/mens-shoes-nik1zy7ok");
	  
	  
	  WebElement product24 = driver.findElement(By.xpath("//div[@data-product-position='24']"));
	  JavascriptExecutor jse = (JavascriptExecutor)driver;
	  jse.executeScript("arguments[0].scrollIntoView()", product24);
	  
	  Thread.sleep(3000);
	  
	 driver.findElement(By.xpath("//div[@data-product-position='26']")).click();
	 
	  
  }
}














