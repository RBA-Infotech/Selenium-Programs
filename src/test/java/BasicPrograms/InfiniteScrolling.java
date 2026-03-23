package BasicPrograms;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;

public class InfiniteScrolling {
	WebDriver driver;

	@Test
	public void testScrollUptoInfinite() throws InterruptedException {
		Thread.sleep(3000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(5000);
		long last_height = (long)js.executeScript("return document.body.scrollHeight");
		while(true)
		{
		    js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		    Thread.sleep(3000);
		   long  new_height =(long) js.executeScript("return document.body.scrollHeight");
		    if(new_height == last_height)
		    {
		        break;
	    }
		}

	}

	@BeforeMethod
	public void beforeMethod() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.reddit.com/?rdt=49347");
		driver.manage().window().maximize();

	}

	@AfterMethod
	public void afterMethod() throws InterruptedException {
		Thread.sleep(3000);
		driver.close();
	}

}
