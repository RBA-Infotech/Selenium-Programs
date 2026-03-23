package TakeScreenshot;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenshotWithElementHighlighter2 {

	static WebDriver driver;
//	static String highlightScreenShot;
//	static File destFile;
//	
	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub

		String currDir = System.getProperty("user.dir");
		System.setProperty("webdriver.chrome.driver", currDir + "\\Drivers\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.apollopharmacy.in/");

		

//		long millsec;
//		millsec = System.currentTimeMillis();
//		//String fileName="screenshot_" + String.valueOf(millsec);
		
		Date date = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy_HH_mm_ss"); //yyyy-MM-dd
		String dateTime = sdf.format(date);  // 31-10-2022_12_37_25
		String fileName = "apollopharmacy" + dateTime;  // screenshot_31-10-2022_12_37_25
		
		WebElement element = driver.findElement(By.linkText("Apollo Products"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		String originalStyle = element.getAttribute("style");
		js.executeScript("arguments[0].style.border='3px solid red'", element);
		Thread.sleep(4000);
		
		TakesScreenshot scrShot = (TakesScreenshot) driver;
		File srcFile = scrShot.getScreenshotAs(OutputType.FILE);
		File destFile = new File( "./screenshots/" + fileName +".png");
		FileUtils.copyFile(srcFile, destFile);

		// below code is to highlight screenshot
		String highlightScreenShot = "screenshots/Highlighted_" + fileName +".png";
		System.out.println("******* screenshot name: " + highlightScreenShot);
		
		Thread.sleep(4000);
		driver.quit();
	}
	
	
}




