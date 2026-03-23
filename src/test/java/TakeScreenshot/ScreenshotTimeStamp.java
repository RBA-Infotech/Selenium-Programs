package TakeScreenshot;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenshotTimeStamp {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub

//		String currDir = System.getProperty("user.dir");
//		System.setProperty("webdriver.chrome.driver", currDir + "\\Drivers\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.cleartrip.com/");

		

//		long millsec;
//		millsec = System.currentTimeMillis();
//		//String fileName="screenshot_" + String.valueOf(millsec);
		
		Date date = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy_HH_mm_ss"); //yyyy-MM-dd
		String dateTime = sdf.format(date);  // 31-10-2022_12_37_25
		String fileName = "screenshot_" + dateTime + ".png";  // screenshot_31-10-2022_12_37_25
		
		 String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date())
				 
		TakesScreenshot scrShot = (TakesScreenshot) driver;
		File srcFile = scrShot.getScreenshotAs(OutputType.FILE);
		File destFile = new File(".\\screenshots\\" + fileName);
		FileUtils.copyFile(srcFile, destFile);

		
		//Thread.sleep(4000);
		//driver.close();
	}

}
