package ReadFromPropertyFile;


import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ReadPropertyFile {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = null;
		FileInputStream fis = null;
		
		try {
		String file = ".\\src\\ReadFromPropertyFile\\Config.properties";
		fis = new FileInputStream(file);
		}catch(FileNotFoundException fnf) {
			System.out.println("Wrong file of path");
			fnf.printStackTrace();
		}
		
		Properties prop = new Properties();
		try {
		prop.load(fis);
		}catch(IOException ioe) {
			System.out.println("Input output exception");
		}
		
		if(prop.getProperty("Browser").equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();						
		}
		else if(prop.getProperty("Browser").equalsIgnoreCase("firefox")) {
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
		}
		
		driver.manage().window().maximize();
		
		System.out.println("URL: " + prop.getProperty("URL"));
		driver.get(prop.getProperty("URL"));

		
		Thread.sleep(3000);

		driver.findElement(By.xpath("//*[@id=\"autoComplete__home\"]")).sendKeys("Delhi");
		
//		driver.findElement(By.xpath("/html/body/div[2]/div/div/div/div/div[2]/div/form/div[1]/input")).sendKeys(prop.getProperty("username"));
//		
//		driver.findElement(By.xpath("/html/body/div[2]/div/div/div/div/div[2]/div/form/div[2]/input")).sendKeys(prop.getProperty("password"));
		
	}

}
