package BasicPrograms;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SystemSetProperty {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver;
		
		String usrDir = System.getProperty("user.dir");
		

		System.setProperty("webdriver.chrome.driver", usrDir + "\\Drivers\\chromedriver.exe");

		driver = new ChromeDriver();
		// driver = new FirefoxDriver();

		driver.manage().window().maximize();
//		driver.manage().timeouts().pageLoadTimeout(100, TimeUnit.SECONDS);
//		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		driver.get("https://www.flipkart.com/");

		// to click on Login button
		// driver.findElement(By.xpath("//*[@id=\"container\"]/div/div[1]/div[1]/div[2]/div[3]/div/div/div/a")).click();
		// *[@id="container"]/div/div[1]/div[1]/div[2]/div[3]/div/div/div/a

		driver.findElement(By.xpath("/html/body/div[2]/div/div/div/div/div[2]/div/form/div[1]/input"))
				.sendKeys("9094018902");
		driver.findElement(By.xpath("/html/body/div[2]/div/div/div/div/div[2]/div/form/div[2]/input"))
				.sendKeys("Adsf@1324");
		// _2IX_2- _3mctLh VJZDxU
		driver.findElement(By.xpath("/html/body/div[2]/div/div/div/div/div[2]/div/form/div[4]/button")).click();

		Thread.sleep(4000);
		
		System.out.println(driver.findElement(By.xpath("//*[@id=\"container\"]/div/div[1]/div[1]/div[2]/div[1]/div/a[2]")).getText());

		
	}

}
