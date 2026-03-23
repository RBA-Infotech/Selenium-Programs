package BasicPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DataList {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		
		driver.get("https://www.selenium.dev/selenium/web/web-form.html");

		Thread.sleep(3000);
		
		driver.findElement(By.xpath("/html/body/main/div/form/div/div[2]/label[2]/input")).click();
		
		Thread.sleep(2000);
		
		//driver.findElement(By.xpath("/html/body/main/div/form/div/div[2]/label[2]/input")).sendKeys(Keys.ARROW_DOWN);
		
		driver.findElement(By.xpath("//*[@id=\"my-options\"]/option[2]")).click();
		
	}

}
