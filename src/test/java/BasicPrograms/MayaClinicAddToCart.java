package BasicPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class MayaClinicAddToCart {

	@Test
	public void addToCart() throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://mcpress.mayoclinic.org/product/beyond-breast-cancer/");
		
		Thread.sleep(4000);
		
		driver.findElement(By.id("add-to-cart")).click();
		
		
	}
	
		
}
