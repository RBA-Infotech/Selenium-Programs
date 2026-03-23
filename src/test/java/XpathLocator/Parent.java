package XpathLocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Parent {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver;
		
		// https://opensource-demo.orangehrmlive.com
		
		System.setProperty("webdriver.chrome.driver","D:\\RBA Infotech\\3. Course Contents\\Selenium\\JAR Files\\drivers\\chromedriver.exe");
		driver = new ChromeDriver();

		driver.get("https://webapps.tekstac.com/Shopify/");
		driver.manage().window().maximize();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//option[@value=\"mas\"]//parent::select/option[2]")).click();
		
	}

}
