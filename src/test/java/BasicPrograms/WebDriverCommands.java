package BasicPrograms;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class WebDriverCommands {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver",
				"D:\\RBA Infotech\\4. Course Contents\\" + "Testing Full Stack\\JAR Files\\drivers\\chromedriver.exe");

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver(options); // edge browser is opened


		
		// get() method to launch website
		driver.get(null);
		
		// findElement() to locate the first element
		driver.findElement(null);
		
		//findElements to locate the list of web elements
		driver.findElements(null);
		
		// close() to close current window
		driver.close();
		
		// quit() to close all the windowns
		driver.quit();
		
		//getTitle() to get the title of the window
		driver.getTitle();
		
		// getCurrentUrl to return the website url
		driver.getCurrentUrl();
		
		// to return unique string of partent window and parent and child window
		driver.getWindowHandle();
		driver.getWindowHandles();
	
		// to naviage to another website
		driver.navigate();
		
		//to switch to other window
		driver.switchTo();
		
		
	}
	

}
