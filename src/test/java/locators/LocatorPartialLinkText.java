package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorPartialLinkText {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver;
		
		String userDir = System.getProperty("user.dir");
		
		System.setProperty("webdriver.chrome.driver",userDir + "\\Drivers\\chromedriver.exe");driver = new ChromeDriver();
		
		driver.get("http://thedemosite.co.uk/");
		driver.manage().window().maximize();

		//driver.findElement(By.linkText("The Database")).click();
		driver.findElement(By.partialLinkText("atabase")).click();
	
	}

}
