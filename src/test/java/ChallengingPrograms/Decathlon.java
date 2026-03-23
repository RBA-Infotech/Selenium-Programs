package ChallengingPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Decathlon {

	public static void main(String[] args) throws InterruptedException {

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");

		String usrDir = System.getProperty("user.dir");
		System.setProperty("webdriver.chrome.driver", usrDir + "\\Drivers\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://www.decathlon.in/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("(//span[text()='Search for  '])[1]")).click();
		driver.findElement(By.id("search")).sendKeys("boots");
		driver.findElement(By.id("search")).sendKeys(Keys.ENTER);
		
		
		
	}

}
