package CSSSelector;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

/*
 * Resource - https://devqa.io/selenium-css-selectors/
 * 
 */

public class CSSWithID {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver;
		// To launch application in Chrome browser
		
		WebDriverManager.chromedriver().setup();
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		driver = new ChromeDriver(options); //options		

		// To maximize the window
		driver.manage().window().maximize();
		
		//To Launch the URL
		driver.get("https://www.yatra.com/flights");

		// clicking on Depart From field
		driver.findElement(By.cssSelector("#BE_flight_origin_city")).click();
		
		//driver.findElement(By.cssSelector("#BE_flight_origin_city")).click();
		
		Thread.sleep(4000);
		
		driver.findElement(By.cssSelector("#BE_flight_origin_city")).sendKeys("che");
		

	}

}
