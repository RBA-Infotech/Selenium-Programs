package TakeScreenshot;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.imageio.ImageIO;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenshotWithHighlighter {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub

		String currDir = System.getProperty("user.dir");
		System.setProperty("webdriver.chrome.driver", currDir + "\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.cleartrip.com/");

		

//		long millsec;
//		millsec = System.currentTimeMillis();
//		//String fileName="screenshot_" + String.valueOf(millsec);
		
		Date date = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy_HH_mm_ss"); //yyyy-MM-dd
		String dateTime = sdf.format(date);  // 31-10-2022_12_37_25
		String fileName = "ClearTrip_" + dateTime;  // screenshot_31-10-2022_12_37_25
		
		TakesScreenshot scrShot = (TakesScreenshot) driver;
		File srcFile = scrShot.getScreenshotAs(OutputType.FILE);
		File destFile = new File( "./screenshots/" + fileName +".png");
		FileUtils.copyFile(srcFile, destFile);

		// below code is to highlight screenshot
		String highlightScreenShot = "screenshots/Highlighted_" + fileName +".png";
		highlightElementAndSaveScreenshot(driver, destFile, highlightScreenShot);
		
		Thread.sleep(4000);
		driver.quit();
	}
	
	private static void highlightElementAndSaveScreenshot(WebDriver driver, File screenshot, String highlightScreenShot) throws IOException {
        BufferedImage img = ImageIO.read(screenshot);
        Graphics2D g2d = img.createGraphics();
        g2d.setColor(Color.RED);
        g2d.setStroke(new BasicStroke(3));

        // Example coordinates and dimensions for highlighting (can be dynamically determined)
        int x = 100; // Element's x position
        int y = 200; // Element's y position
        int width = 300; // Element's width
        int height = 100; // Element's height

        // Draw a rectangle around the element
        g2d.drawRect(x, y, width, height);
        g2d.dispose();

        // Save the screenshot with the highlight
        File output = new File(highlightScreenShot);
        ImageIO.write(img, "png", output);
    }

}
