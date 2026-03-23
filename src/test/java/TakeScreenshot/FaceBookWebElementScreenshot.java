package TakeScreenshot;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FaceBookWebElementScreenshot {

	public static void main(String a[]) throws InterruptedException, IOException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://en-gb.facebook.com/");

		driver.findElement(By.id("email")).sendKeys("senthil.natarajan1432@gmail.com");
		// driver.findElement(By.id("email")).clear();
		wait(2000);

		
		driver.findElement(By.name("pass")).sendKeys("senthil1432");
		wait(2000);

		driver.findElement(By.name("login")).click();
		wait(5000);
		
		//TakesScreenshot scrShot = (TakesScreenshot) driver;
		WebElement errorMessage = driver.findElement(By.xpath("//*[@id=\"email_container\"]/div[2]"));
		File srcFile = errorMessage.getScreenshotAs(OutputType.FILE);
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