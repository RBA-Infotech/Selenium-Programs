package CSSSelector;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSSelectorDynamicID {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver",".\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
				
		driver.get("https://www.facebook.com/");
		
		// Maximing the Window
		driver.manage().window().maximize();
		
		//To pause the program for mentioned msec
		Thread.sleep(2000);
		
		//to click on Create New Account
		driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div/div/div/div[2]/div/div[1]/form/div[5]/a")).click();
									 
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input[id^='u_3_b")).sendKeys("Senthil");
										//u_6_b_KW	u_3_b_x5 u_3_b_G3
		//driver.findElement(By.xpath("//input[starts-with(@id,'u_3_b')]")).sendKeys("Natarajan");
		
	}

}
