package FileUploadDownload;

import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FileUpload_AutoIt {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		
		String usrDir = System.getProperty("user.dir");
		System.setProperty("webdriver.chrome.driver", usrDir + "\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver(options);
		
		driver.manage().window().maximize();
		
		driver.get("http://demo.guru99.com/test/autoit.html");			
	   
		driver.findElement(By.id("postjob")).click();

		
	    driver.findElement(By.id("input_5")).click();			

	    // below line execute the AutoIT script .
	     Runtime.getRuntime().exec(usrDir + "\\src\\FileUploadDownload\\FileUpload.exe");	
	     
	    
	}	

}
