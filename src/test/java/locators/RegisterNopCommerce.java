package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegisterNopCommerce {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demo.nopcommerce.com/register?returnUrl=%2F");
		Thread.sleep(1000);
		driver.findElement(By.id("gender-male")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("FirstName")).sendKeys("Senthil");
		Thread.sleep(1000);
		driver.findElement(By.id("LastName")).sendKeys("Natarajan");
		Thread.sleep(1000);
		driver.findElement(By.name("Email")).sendKeys("senthil.natarajan1979@gmail.com");
		Thread.sleep(1000);
		driver.findElement(By.id("Password")).sendKeys("Asdf@1234");
		Thread.sleep(1000);
		driver.findElement(By.id("ConfirmPassword")).sendKeys("Asdf@1234");
		Thread.sleep(1000);
		driver.findElement(By.id("register-button")).click();
		
		Thread.sleep(5000);
	}

}
