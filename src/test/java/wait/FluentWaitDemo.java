package wait;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import com.google.common.base.Function;

public class FluentWaitDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		Date date;
		SimpleDateFormat sdf;
		
		//WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		Wait<WebDriver> wait = new FluentWait<>(driver)
				.withTimeout(Duration.ofSeconds(20))
				.pollingEvery(Duration.ofSeconds(4));
		
		//		.ignoring(NoSuchElementException.class);
		
		driver.get("https://alaskatrips.poweredbygps.com/");
		// Select Origin
		driver.findElement(By.xpath("//*[@id=\"package-origin-hp-package\"]")).sendKeys("New York (NYC-All Airports)");
		Thread.sleep(1000);
		
		// select destination
		driver.findElement(By.xpath("//*[@id=\"package-destination-hp-package\"]")).sendKeys("India Gate, New Delhi, National Capital Territory of Delhi, India");
		Thread.sleep(1000);
		
		//select depart date
		driver.findElement(By.xpath("//*[@id=\"package-departing-hp-package\"]")).sendKeys("02/15/2023");
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//*[@id=\"package-returning-hp-package\"]")).sendKeys("02/20/2023");
		Thread.sleep(1000);

		driver.findElement(By.xpath("//*[@id=\"search-button-hp-package\"]")).click();
		
		//Before click search button 
		date = new Date();
		sdf = new SimpleDateFormat("dd-MM-yyyy hh:mm:ss");
		System.out.println("Before :"+sdf.format(date));
			
		// clicking back to hyperlink
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"second-nav\"]/a")));
		
		wait.until(new Function<WebDriver, WebElement>(){
			public WebElement apply(WebDriver driver) {
				return driver.findElement(By.xpath("//*[@id=\"second-nav\"]/a"));
			}
		});
		
		driver.findElement(By.xpath("//*[@id=\"second-nav\"]/a")).click();
		
		date = new Date();
		System.out.println("after :"+sdf.format(date));
		
		Thread.sleep(5000);
		driver.close();
		
	}

}
