package AlertWindow;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;


public class SimpleAlert {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/alerts");
		driver.manage().window().maximize();

		// to scroll down to bottom of the page
//		JavascriptExecutor jse = (JavascriptExecutor) driver;
//		jse.executeScript("window.scrollBy(0,600)");
//		Thread.sleep(3000);
		
		driver.findElement(By.id("alertButton")).click();

		Thread.sleep(3000);

		Alert a1 = driver.switchTo().alert();
		System.out.println("The message in Alert window is : " + a1.getText());
		a1.accept();
		
	
	}

}
