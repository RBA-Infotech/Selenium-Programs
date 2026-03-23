package XpathLocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ContainsText {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//*[contains(text(),'First')]
		
		System.setProperty("webdriver.chrome.driver", "D:\\RBA Infotech\\3. Course Contents\\Selenium\\JAR Files\\drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		//*[@id="u_0_2"]
		driver.findElement(By.xpath("//*[contains(text(),'Create New')]")).click();
	
	
	}

}
