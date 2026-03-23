package TakeScreenshot;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TakeScreenshotTest {

	WebDriver driver;
	
	@BeforeMethod
	public void beforeMethod() {
		driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/"); 
		driver.manage().window().maximize();
	}

	@Test
	public void testLogin() throws InterruptedException {
	
		driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
		Thread.sleep(1000);
		driver.findElement(By.name("password")).sendKeys("secret_sauce1");
		Thread.sleep(1000);
		driver.findElement(By.id("login-button")).click();
		
		String actResult = null;
		try {
		actResult = driver.findElement(By.className("app_logo")).getText();
		
		}catch(NoSuchElementException nse) {
			captureScreenshot("Login_Failure");
		}
		Assert.assertEquals(actResult, "Swag Labs");
		
		driver.findElement(By.linkText("Busi")).click();
	}

	public void captureScreenshot(String errorMessage) {
		
		// to take time stamp
		Date date = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy_HH_mm_ss"); //yyyy-MM-dd
		String dateTime = sdf.format(date);  // 27-01-2025_16_43_54
		String fileName = errorMessage + "_" + dateTime + ".png"; 
		
		TakesScreenshot scrShot = (TakesScreenshot) driver;
		File srcFile = scrShot.getScreenshotAs(OutputType.FILE);
		File destFile = new File(".\\Screenshots\\" + fileName);  //System.currentTimeMillis()
		try {
			FileUtils.copyFile(srcFile, destFile);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	@AfterMethod
	public void afterMethod() throws InterruptedException {
		Thread.sleep(4000);
		driver.close();
	}

}
