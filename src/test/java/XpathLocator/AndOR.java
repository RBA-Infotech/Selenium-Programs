package XpathLocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class AndOR {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver;
		
		System.setProperty("webdriver.chrome.driver","D:\\RBA Infotech\\3. Course Contents\\Testing Full Stack\\JAR Files\\drivers\\chromedriver.exe");
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		driver = new ChromeDriver(options);

		driver.get("https://www.easemytrip.com/flights.html");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@placeholder=\"From\" and @id=\"FromSector_show\"]")).click();
		
		
		driver.findElement(By.xpath("//input[@placeholder=\"From\" and @id=\"FromSector_show\"]")).sendKeys("c");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder=\"From\" and @id=\"FromSector_show\"]")).sendKeys("h");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder=\"From\" and @id=\"FromSector_show\"]")).sendKeys("e");
		Thread.sleep(2000);
		
	}

}
