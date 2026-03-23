package Calender;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class YatraCalender {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver","D:\\RBA Infotech\\3. Course Contents\\Selenium\\JAR Files\\drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.goibibo.com/");
		
		// Maximing the Window
		driver.manage().window().maximize();
		
		//To pause the program for mentioned msec
		Thread.sleep(2000);
	
		// to click into the Depature field
		driver.findElement(By.id("gosuggest_inputSrc")).click();
		
		//enter the che into the field
		driver.findElement(By.id("gosuggest_inputSrc")).sendKeys("che");
		Thread.sleep(2000);
		driver.findElement(By.id("gosuggest_inputSrc")).sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(1000);
		driver.findElement(By.id("gosuggest_inputSrc")).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
	
		//enter the mub into the Des field
		driver.findElement(By.id("gosuggest_inputDest")).sendKeys("mum");
		Thread.sleep(2000);
		driver.findElement(By.id("gosuggest_inputDest")).sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(1000);
		driver.findElement(By.id("gosuggest_inputDest")).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
			
		//To select date 16
		driver.findElement(By.id("fare_20201116")).click();
		
		Thread.sleep(1000);
		driver.findElement(By.id("returnCalendar")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("fare_20201117")).click();
				
		//driver.close();
		
	}

}
