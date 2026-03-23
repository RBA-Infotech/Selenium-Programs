package TakeScreenshot;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.openqa.selenium.Point;
import javax.imageio.ImageIO;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenshotWithElementHighlighter {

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
		
		TakesScreenshot scrShot = (TakesScreenshot) driver;
		File srcFile = scrShot.getScreenshotAs(OutputType.FILE);
		File destFile = new File( "./screenshots/" + fileName +".png");
		FileUtils.copyFile(srcFile, destFile);

		// below code is to highlight screenshot
		String highlightScreenShot = "screenshots/Highlighted_" + fileName +".png";
		System.out.println("******* screenshot name: " + highlightScreenShot);
		getElementPosition(destFile, highlightScreenShot);
		
		
		Thread.sleep(4000);
		driver.quit();
	}
	
	static void getElementPosition(File destFile, String highlightScreenShot) {
		
		//WebElement findDoctor = driver.findElement(By.linkText("Find Doctors"));
		WebElement homeLogo = driver.findElement(By.xpath("//a[@class='Header_logo__YLshq']"));
		Point location = homeLogo.getLocation();
        int x = location.getX();
        int y = location.getY();

        // Get the element's size (width, height)
        Dimension size = homeLogo.getSize();
        int width = size.getWidth() + 100;
        int height = size.getHeight() + 100;

        System.out.println("Element's Position: x=" + x + ", y=" + y);
        System.out.println("Element's Size: width=" + width + ", height=" + height);
        
        try {
			highlightElementAndSaveScreenshot(driver, destFile, highlightScreenShot, x, y, width, height);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	private static void highlightElementAndSaveScreenshot(WebDriver driver, File screenshot, String highlightScreenShot, int x, int y, int width, int height) throws IOException {
        BufferedImage img = ImageIO.read(screenshot);
        Graphics2D g2d = img.createGraphics();
        g2d.setColor(Color.RED);
        g2d.setStroke(new BasicStroke(3));

        // Draw a rectangle around the element
        g2d.drawRect(x, y, width, height);
        g2d.dispose();

        // Save the screenshot with the highlight
        File output = new File(highlightScreenShot);
        ImageIO.write(img, "png", output);
    }

}




