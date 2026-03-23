package BasicPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class FacebookDemoWebElement {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "D:\\RBA Infotech\\"
		+ "3. Course Contents\\Testing Full Stack\\JAR Files\\drivers\\chromedriver.exe");

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		
		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");
		
		Thread.sleep(2000);
		//driver.findElement(By.id("email")).sendKeys("9094018902");
		
		
		WebElement email = driver.findElement(By.id("email"));
		email.sendKeys("9094018902");
		
		
		Thread.sleep(2000);
		//driver.findElement(By.name("pass")).sendKeys("Adsf@1324");
		
		WebElement password = driver.findElement(By.name("pass"));
		password.sendKeys("Adsf@13244653543");
		Thread.sleep(2000);
		
		driver.findElement(By.name("login")).click();
				
	}

}
