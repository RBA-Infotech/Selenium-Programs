package FileUploadDownload;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadRBA {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		String usrDir = System.getProperty("user.dir");

		System.setProperty("webdriver.chrome.driver", usrDir + "\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		
		driver.get("https://rbainfotech.com/trainer-opportunity/");
		driver.findElement(By.name("Profile")).click();
		Runtime.getRuntime().exec(usrDir + "\\src\\AutoIT\\FileUpload.exe");	
		
		
	}

}
