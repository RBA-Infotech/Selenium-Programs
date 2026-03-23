package KeyboardAndMouseEvents;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class KeyboardActivitiesWithout {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(options);

		driver.manage().window().maximize();
		driver.get("https://demoqa.com/text-box");

		Thread.sleep(3000);

		driver.findElement(By.xpath("//*[@id='currentAddress']")).sendKeys("11th Street");
		// to select all text in the current address
		driver.findElement(By.xpath("//*[@id='currentAddress']")).sendKeys(Keys.CONTROL);
		driver.findElement(By.xpath("//*[@id='currentAddress']")).sendKeys("a");

		// to copy the all text
		driver.findElement(By.xpath("//*[@id='currentAddress']")).sendKeys(Keys.CONTROL);
		driver.findElement(By.xpath("//*[@id='currentAddress']")).sendKeys("c");

		driver.findElement(By.xpath("//*[@id='permanentAddress']")).sendKeys(Keys.CONTROL);
		driver.findElement(By.xpath("//*[@id='permanentAddress']")).sendKeys("v");

	}

}
