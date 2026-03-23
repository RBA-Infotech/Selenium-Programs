package locators;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorClassName {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		/*****************************
		 * User Name: sen1
		 * Pwd: Asdf@1234
		 ******************************/
		
//		String userDir = System.getProperty("user.dir");
		
//		System.setProperty("webdriver.chrome.driver",userDir + "\\Drivers\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		// Loading the website 
		driver.get("https://www.mycontactform.com/");
		//To pause the program for mentioned msec
		
		driver.findElement(By.id("user")).sendKeys("sen1");
		Thread.sleep(2000);
		driver.findElement(By.name("pass")).sendKeys("Asdf@1234");
		Thread.sleep(2000);
		
		//to locate the elements via classname
		driver.findElement(By.className("btn_log")).click();
		
			
		
	}

}
