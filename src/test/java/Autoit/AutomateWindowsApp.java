package Autoit;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AutomateWindowsApp {
	
	@Test
	public void testWindowApp() throws IOException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practice.expandtesting.com/upload?utm_source=chatgpt.com");
		
		driver.findElement(By.id("fileInput")).click();
		
		Runtime.getRuntime().exec("D:\\Downloads\\autoit-v3-setup\\Autoit Script\\FileUploadScript.exe");
			
	}
	

}
