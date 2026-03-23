package KeyboardAndMouseEvents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MouseClickDemoQA {

	WebDriver driver;

	@BeforeMethod
	public void beforeMethod() throws InterruptedException {
		driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(120));
		driver.get("https://demoqa.com/menu#");
	}

	
	@Test
	public void testGetRating() throws InterruptedException {

		WebElement menuItem2 = driver.findElement(By.xpath("//*[@id=\"nav\"]/li[2]/a"));
		
		// to scroll down so that menu item "sub sub list" should be visible
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		//jse.executeScript("window.scrollBy(0, 600)");
		
		jse.executeScript("arguments[0].scrollIntoView()",menuItem2);
		wait(2000);
		
		menuItem2 = driver.findElement(By.xpath("//*[@id=\"nav\"]/li[2]/a"));
		WebElement subsubList = driver.findElement(By.xpath("//*[@id=\"nav\"]/li[2]/ul/li[3]/a"));
		WebElement subsubItem2 = driver.findElement(By.xpath("//*[@id=\"nav\"]/li[2]/ul/li[3]/ul/li[2]/a"));
		
		Actions acts = new Actions(driver);
		
		acts.moveToElement(menuItem2)
			.pause(Duration.ofSeconds(2))
			.moveToElement(subsubList)
			.pause(Duration.ofSeconds(2))
			.moveToElement(subsubItem2)
			.pause(Duration.ofSeconds(2))
			.click()
			.build()
			.perform();
		
		
		
	}

	@AfterMethod
	public void afterMethod() throws InterruptedException {
		wait(5000);
		//driver.close();
	}
	
	public void wait(int msec) {
		try {
			Thread.sleep(msec);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
