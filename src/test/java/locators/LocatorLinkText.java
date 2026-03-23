package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorLinkText {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver;
		
		String userDir = System.getProperty("user.dir");
		
		System.setProperty("webdriver.chrome.driver",userDir + "\\Drivers\\chromedriver.exe");
		driver = new ChromeDriver();
		
		driver.get("https://phptravels.com/demo/");
		driver.manage().window().maximize();

		driver.findElement(By.linkText("Pricing")).click();
	}

}
