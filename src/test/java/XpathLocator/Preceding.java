package XpathLocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Preceding {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver;
		
		System.setProperty("webdriver.chrome.driver","D:\\RBA Infotech\\3. Course Contents\\Selenium\\JAR Files\\drivers\\chromedriver.exe");
		driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();

		Thread.sleep(2000);
		
		driver.findElement(By.linkText("Create New Account")).click();
		Thread.sleep(5000);

		//Ancestor Xpath
		//select[@name="birthday_year"]//ancestor::div  // 12 elements
	
		//Preceding Xpath
		//input[@name="reg_passwd__"]//preceding::div // 87 elements
	}

}
