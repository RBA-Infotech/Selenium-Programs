package WebSites;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class YatraFlightBook {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver;
		// To launch application in Chrome browser
		System.setProperty("webdriver.chrome.driver", "D:\\RBA Infotech\\3. Course Contents\\Selenium\\JAR Files\\drivers\\chromedriver.exe");
		
		// code to disable notification
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		driver = new ChromeDriver(options);

				driver = new ChromeDriver();		
		// To maximize the window
		driver.manage().window().maximize();
		
		//To Launch the URL
		driver.get("https://www.yatra.com/");
		
		
		
		driver = new ChromeDriver(options);//	options
		driver.findElement(By.className("required_field cityPadRight ac_input origin_ac")).click();
		driver.findElement(By.className("required_field cityPadRight ac_input origin_ac")).sendKeys("che");
		driver.findElement(By.className("required_field cityPadRight ac_input origin_ac")).sendKeys(Keys.ENTER);
	
		driver.findElement(By.xpath("//*[@id=\"BE_flight_arrival_city\"]")).sendKeys("del");
		driver.findElement(By.xpath("//*[@id=\"BE_flight_arrival_city\"]")).sendKeys(Keys.ENTER);
		
		driver.findElement(By.xpath("//*[@id=\"30/03/2021\"]")).click();
		
		driver.findElement(By.xpath("/html/body/div[2]/div/section/div[1]/div/div[1]/section/div/div/div/div[1]/div[3]/div[2]/input")).click();
	
	}

}
