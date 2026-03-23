package KeyboardAndMouseEvents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseEvent_DemoQA_Without {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		WebDriver driver;
		System.setProperty("webdriver.chrome.driver", "Drivers\\chromedriver.exe");
		driver = new ChromeDriver();
		// Open toosqa.com
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/menu#");
		
		// to scroll down so that menu item "sub sub list" should be visible
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		jse.executeScript("window.scrollBy(0, 100)");
		wait(2000);
		
		WebElement menuItem2 = driver.findElement(By.xpath("//*[@id=\"nav\"]/li[2]/a"));
		WebElement subsubList = driver.findElement(By.xpath("//*[@id=\"nav\"]/li[2]/ul/li[3]/a"));
		WebElement subsubItem2 = driver.findElement(By.xpath("//*[@id=\"nav\"]/li[2]/ul/li[3]/ul/li[2]/a"));
		
		menuItem2.click();
		wait(2000);
		subsubList.click();
		wait(2000);
		subsubItem2.click();
		
	}
	
	public static void wait(int msec) {
		try {
			Thread.sleep(msec);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
