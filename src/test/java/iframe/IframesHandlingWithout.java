package iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class IframesHandlingWithout {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		// Maximizing the Window
		driver.manage().window().maximize();
		
		driver.get("https://docs.oracle.com/javase/7/docs/api/");
		
		System.out.println(driver.findElement(By.xpath("/html/body/div[3]/h1")).getText());
		
		Thread.sleep(4000);
		
		driver.close();
	}

}
