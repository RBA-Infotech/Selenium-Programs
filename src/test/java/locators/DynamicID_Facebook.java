package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DynamicID_Facebook {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver(options); // edge browser is opened

		driver.manage().window().maximize();

		driver.get("https://www.facebook.com/");

		driver.findElement(By.id("email")).sendKeys("senthil.natarajan1979@gmail.com");
		wait(2000);
				
		driver.findElement(By.name("pass")).sendKeys("Asdf@12345");
		wait(2000);
		driver.findElement(By.name("login")).click();

		String actResult = driver
				.findElement(By.xpath("/html/body/div[1]/div/div[1]/div/div[3]/div/div/div/div[1]/div[1]/div/"
						+ "div[1]/div/div/div[1]/div/div/div[1]/ul/li/div/a/div[1]/div[2]/div/div/div/div/span/span"))
				.getText();

		if (actResult.equalsIgnoreCase("Senthil Natarajan")) {
			System.out.println("Login Successful");
		} else
			System.out.println("Login Failure");
		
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
