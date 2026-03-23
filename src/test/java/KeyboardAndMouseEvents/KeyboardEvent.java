package KeyboardAndMouseEvents;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class KeyboardEvent {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		String currDir = System.getProperty("user.dir");
		WebDriver driver;
		System.setProperty("webdriver.chrome.driver",currDir + "\\Drivers\\chromedriver.exe");
		driver = new ChromeDriver();
		
		//Open toosqa.com
		driver.manage().window().maximize();
		driver.get("https://www.redbus.in/"); 
	
		driver.findElement(By.xpath("//*[@id=\"src\"]")).sendKeys("che");
		Thread.sleep(2000);	
		driver.findElement(By.xpath("//*[@id=\"src\"]")).sendKeys(Keys.ENTER);
		
	}

}
