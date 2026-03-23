package TakeScreenshot;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FaceBook {

	public static void main(String a[]) throws InterruptedException, IOException {

		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://en-gb.facebook.com/");

		driver.findElement(By.id("email")).sendKeys("senthil.natarajan1432@gmail.com");
		// driver.findElement(By.id("email")).clear();
		wait(2000);

		
		driver.findElement(By.name("pass")).sendKeys("senthil1432");
		wait(2000);

		driver.findElement(By.name("login")).click();
		wait(5000);
		
		TakesScreenshot scrShot = (TakesScreenshot) driver;
		File srcFile = scrShot.getScreenshotAs(OutputType.FILE);
		File destFile = new File(".\\Screenshots\\screenshot.png");  //System.currentTimeMillis()
		FileUtils.copyFile(srcFile, destFile);

//		driver.close();

	}
	
	static void wait(int msec) {
		try {
			Thread.sleep(msec);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
}