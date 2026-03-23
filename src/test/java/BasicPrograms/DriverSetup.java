package BasicPrograms;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverSetup {

	
	public static WebDriver getWebDriver() {
		
		System.setProperty("webdriver.chrome.driver", "D:\\RBA Infotech\\"
				+ "3. Course Contents\\Testing Full Stack\\JAR Files\\drivers\\chromedriver.exe");

				ChromeOptions options = new ChromeOptions();
				options.addArguments("--disable-notifications");
				
				WebDriver driver = new ChromeDriver(options);
				driver.manage().window().maximize();
				
				return driver;
	}
}
