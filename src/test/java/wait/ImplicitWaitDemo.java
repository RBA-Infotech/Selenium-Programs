package wait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitWaitDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.advantageonlineshopping.com/");
		
		//Thread.sleep(10000);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		// with Implicit Wait and Without Implicit Wait
		System.out.println("The retrieved Text is: " + driver.findElement(By.id("speakersTxt")).getText());
		
	//	driver.quit();
		
	}

}
