package AlertWindow;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConfiramationAlert {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();		
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/alerts");
		
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		jse.executeScript("window.scrollBy(0,300)");
		
		Thread.sleep(3000);
	
		
		// to click confirmation alert button
		driver.findElement(By.id("confirmButton")).click();
		
		Thread.sleep(3000);
		
		Alert alert = driver.switchTo().alert();
		//alert.dismiss();
		alert.accept();
		System.out.println(driver.findElement(By.id("confirmResult")).getText());

	}

}
