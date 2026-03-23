package DisableNotification;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DisableNotificationAdmission {

	public static void main(String[] args) {

		// TODO Auto-generated method stub
		String usrDir = System.getProperty("user.dir");
		System.setProperty("webdriver.chrome.driver", usrDir + "\\Drivers\\chromedriver.exe");

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");

		WebDriver driver = new ChromeDriver(options); // options
		driver.manage().window().maximize();

		driver.get("https://admission.lpu.in/");

		/*******************
		 * 
		 * options.addArguments("--headless"); options.addArguments("--disable-gpu");
		 * options.addArguments("--window-size=1920,1080");
		 * options.addArguments("--incognito");
		 * options.addArguments("--disable-extensions");
		 * options.addArguments("--start-maximized");
		 * options.addArguments("--disable-popup-blocking");
		 * options.addArguments("--disable-notifications");
		 * options.addArguments("--remote-debugging-port=9222");
		 * options.addArguments("--no-sandbox");
		 * options.addArguments("--disable-infobars");
		 * 
		 ********************/

		
	}

}
