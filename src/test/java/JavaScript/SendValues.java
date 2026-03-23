package JavaScript;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SendValues {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");

		JavascriptExecutor jse = (JavascriptExecutor)driver;
		
		// enter user name
		jse.executeScript("document.getElementById('email').value = 'senthil.natarajan1979@gmail.com';");  
		wait(1000);
		jse.executeScript("document.getElementById('pass').value = 'Asdf@12345';");  
		wait(1000);
		jse.executeScript("document.getElementByName('login').click();");  
		
	}
	
	static void wait(int msec) {
		try {
			Thread.sleep(msec);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
