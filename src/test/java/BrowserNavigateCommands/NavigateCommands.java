package BrowserNavigateCommands;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class NavigateCommands {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		
		driver.navigate().to("https://www.amazon.in/");
		Thread.sleep(3000);

		driver.navigate().back(); // facebook
		Thread.sleep(3000);

		driver.navigate().forward(); // amazon
		Thread.sleep(3000);

		driver.navigate().refresh();
		Thread.sleep(3000);

	}

}
