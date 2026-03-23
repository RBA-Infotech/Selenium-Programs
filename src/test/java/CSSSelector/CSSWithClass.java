package CSSSelector;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSWithClass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		// sen1 / Test@1234
		//WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.mycontactform.com/");
		driver.manage().window().maximize();
		//To pause the program for mentioned msec
		
		Thread.sleep(2000);
	
		driver.findElement(By.cssSelector(".txt_log")).sendKeys("sen1");	
		Thread.sleep(2000);
		driver.findElement(By.cssSelector(".txt_log")).clear();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector(".txt_log")).sendKeys("Nata");
		
		}

}
