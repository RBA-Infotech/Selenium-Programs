package FileUploadDownload;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;





public class FileUpload_Robot {

	public static void main(String[] args) throws InterruptedException {

		//WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");

		String usrDir = System.getProperty("user.dir");
		System.setProperty("webdriver.chrome.driver", usrDir + "\\Drivers\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver(options);
		//driver.get("https://demoqa.com/upload-download");
		driver.get("https://www.w3schools.com/howto/howto_html_file_upload_button.asp");
		driver.manage().window().maximize();

		WebElement button = driver.findElement(By.xpath("//input[@id='myFile']"));  
		
		Actions act = new Actions(driver);
		act.moveToElement(button).click().perform();
				
		Robot robot=null;
		try {
			 robot = new Robot();
		} catch (AWTException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		robot.delay(3000);
		
		// copy file to clipboard
		StringSelection ss = new StringSelection("C:\\sample.txt");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
		
		// perform ctrl + v operation
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyRelease(KeyEvent.VK_V);
		
		robot.keyPress(KeyEvent.VK_ENTER);
		
		
		//Thread.sleep(10000)
	
	
	}

}
