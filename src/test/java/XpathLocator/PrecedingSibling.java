package XpathLocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrecedingSibling {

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

		//Following Sibling
		//*[@id="u_a_e"]//following-sibling::div   // 9 elements
		
		//Preceding Sibling
		//div[@id="u_a_e"]//preceding-sibling::div  
	}

}
